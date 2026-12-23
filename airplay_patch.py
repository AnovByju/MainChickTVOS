import re
def patch_airplay(out):
    def edit(name,fn):
        nonlocal out
        a=out.index(name); b=out.index('.end method',a); part=out[a:b]
        out=out[:a]+fn(part)+out[b:]
    def apps(s):
        assert s.count('    return-object v0')==1
        return s.replace('    return-object v0','    invoke-static {v0}, Lcom/ansub/tvhome/AirPlayShortcut;->include(Ljava/util/List;)V\n\n    return-object v0')
    def launch(s):
        marker='    .registers 3'
        return s.replace(marker,marker+'\n\n    invoke-static {p1}, Lcom/ansub/tvhome/AirPlayShortcut;->intent(Ljava/lang/String;)Landroid/content/Intent;\n    move-result-object v0\n    if-eqz v0, :airplay_normal\n    return-object v0\n    :airplay_normal')
    def tiles(s):
        return s.replace('    move-object v4, v0\n\n    const/4 v7, 0x0','    invoke-static {v2, v0}, Lcom/ansub/tvhome/AirPlayShortcut;->banner(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;\n    move-result-object v4\n    const/4 v7, 0x0').replace('    :goto_181\n','    :goto_181\n    invoke-static {v2, v3}, Lcom/ansub/tvhome/AirPlayShortcut;->label(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n    move-result-object v3\n    invoke-static {v2, v6}, Lcom/ansub/tvhome/AirPlayShortcut;->icon(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;\n    move-result-object v6\n')
    edit('.method private appList(',apps)
    edit('.method private static launchIntent(',launch)
    edit('.method private buildTiles()',tiles)
    return out
