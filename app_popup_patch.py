"""Preserve the app actions, redirect only the long-press app dropdown."""
import re

def patch_app_popup(out: str) -> str:
    pattern=r"(?ms)^\.method private showEditMenu\(Ljava/lang/String;\)V\n.*?^\.end method"
    matches=list(re.finditer(pattern,out))
    assert len(matches)==1, "Expected exactly one app edit method"
    m=matches[0]
    old="    invoke-direct {p0, v2, v3, v4}, Lcom/ansub/tvhome/MainActivity;->dropdown(Landroid/view/View;[Ljava/lang/String;Lcom/ansub/tvhome/MainActivity$Pick;)V"
    new="    invoke-static {p0, v2, v3, v4}, Lcom/ansub/tvhome/AppPopup;->show(Landroid/app/Activity;Landroid/view/View;[Ljava/lang/String;Ljava/lang/Object;)V"
    block=m.group(0)
    assert block.count(old)==1,"App edit dropdown signature changed"
    return out[:m.start()]+block.replace(old,new)+out[m.end():]
