"""Narrow native-handoff protection. No accessibility XML or permission changes."""
from pathlib import Path
import re

def _method(text,signature,transform):
    match=re.search(r"(?ms)^\.method "+re.escape(signature)+r"\n.*?^\.end method",text)
    assert match is not None,signature
    block=transform(match.group(0))
    assert block!=match.group(0),signature
    return text[:match.start()]+block+text[match.end():]

def _insert_after(block,old,new):
    assert block.count(old)==1,old
    return block.replace(old,old+"\n\n"+new)

def patch_main_handoff(out):
    # Successful ACTION_VIEW native passthrough; preserve fallback dispatch.
    out=_method(out,"private openInput(Ljava/lang/String;)V",lambda block:_insert_after(
        block,"    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V",
        "    invoke-static {}, Lcom/ansub/tvhome/HomeRedirectGuard;->noteExternalHandoff()V"))
    # Native receiver apps only, verified by the guard from the exact app launch intent.
    out=_method(out,"private open(Ljava/lang/String;)V",lambda block:_insert_after(
        block,"    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V",
        "    invoke-static {p1}, Lcom/ansub/tvhome/HomeRedirectGuard;->noteLaunch(Landroid/content/Intent;)V"))
    out=_method(out,"protected onResume()V",lambda block:_insert_after(
        block,"    invoke-super {p0}, Landroid/app/Activity;->onResume()V",
        "    invoke-static {}, Lcom/ansub/tvhome/HomeRedirectGuard;->homeResumed()V"))
    return out

def patch_home_redirect(path):
    path=Path(path)
    out=path.read_text(encoding="utf-8")
    old="    invoke-direct {p0}, Lcom/ansub/tvhome/HomeButton;->setupDone()Z"
    new="""    invoke-static {}, Lcom/ansub/tvhome/HomeRedirectGuard;->shouldRedirect()Z

    move-result v0

    if-nez v0, :handoff_redirect_ok

    return-void

    :handoff_redirect_ok
"""
    def transform(block):
        assert block.count(old)==1
        return block.replace(old,new+"\n"+old)
    out=_method(out,"public onAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V",transform)
    path.write_text(out,encoding="utf-8")
