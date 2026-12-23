"""Lifecycle hooks only: passive volume observer needs no key access."""
from pathlib import Path
import struct

def patch_home_button(smali):
    smali=Path(smali)
    text=smali.read_text(encoding='utf-8')
    marker='.method protected onServiceConnected()V'
    assert marker not in text
    addition="""
.method protected onServiceConnected()V
    .registers 1

    invoke-super {p0}, Landroid/accessibilityservice/AccessibilityService;->onServiceConnected()V

    invoke-static {p0}, Lcom/ansub/tvhome/VolumeHud;->start(Landroid/accessibilityservice/AccessibilityService;)V

    return-void
.end method

.method public onDestroy()V
    .registers 1

    invoke-static {p0}, Lcom/ansub/tvhome/VolumeHud;->dispose(Landroid/accessibilityservice/AccessibilityService;)V

    invoke-super {p0}, Landroid/accessibilityservice/AccessibilityService;->onDestroy()V

    return-void
.end method

.method public onUnbind(Landroid/content/Intent;)Z
    .registers 3

    invoke-static {p0}, Lcom/ansub/tvhome/VolumeHud;->dispose(Landroid/accessibilityservice/AccessibilityService;)V

    invoke-super {p0, p1}, Landroid/accessibilityservice/AccessibilityService;->onUnbind(Landroid/content/Intent;)Z

    move-result v0

    return v0
.end method
"""
    assert '.method public onDestroy()V' not in text and '.method public onUnbind(' not in text
    smali.write_text(text+'\n'+addition,encoding='utf-8')

def patch_accessibility_xml(data):
    # Passive observer needs no additional accessibility capability.
    # Preserve original event/package restrictions and original XML exactly.
    return data
