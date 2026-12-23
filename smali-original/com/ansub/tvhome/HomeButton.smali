.class public Lcom/ansub/tvhome/HomeButton;
.super Landroid/accessibilityservice/AccessibilityService;
.source "HomeButton.java"


# static fields
.field private static final GOOGLE_TV_HOME:Landroid/content/ComponentName;

.field private static lastOpened:J


# direct methods
.method static constructor <clinit>()V
    .registers 3

    .line 21
    new-instance v0, Landroid/content/ComponentName;

    const-string v1, "com.google.android.apps.tv.launcherx"

    const-string v2, "com.google.android.apps.tv.launcherx.home.HomeActivity"

    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/ansub/tvhome/HomeButton;->GOOGLE_TV_HOME:Landroid/content/ComponentName;

    const-wide/16 v0, -0x1f4

    .line 24
    sput-wide v0, Lcom/ansub/tvhome/HomeButton;->lastOpened:J

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 20
    invoke-direct {p0}, Landroid/accessibilityservice/AccessibilityService;-><init>()V

    return-void
.end method

.method private static bootCount(Landroid/content/Context;)I
    .registers 4

    .line 77
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    const/4 v2, -0x1

    if-lt v0, v1, :cond_11

    .line 78
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    const-string v0, "boot_count"

    invoke-static {p0, v0, v2}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result v2

    :cond_11
    return v2
.end method

.method private static bootTime()J
    .registers 4

    .line 82
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    sub-long/2addr v0, v2

    return-wide v0
.end method

.method static onHomeOk(Landroid/content/Context;)V
    .registers 3

    .line 72
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "pending"

    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "failures"

    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    const-wide/16 v0, -0x1f4

    .line 73
    sput-wide v0, Lcom/ansub/tvhome/HomeButton;->lastOpened:J

    return-void
.end method

.method static onHomeResumed(Landroid/content/Context;)V
    .registers 2

    .line 67
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "google_tv_boot"

    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "google_tv_boot_count"

    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void
.end method

.method static openGoogleTv(Landroid/content/Context;)Z
    .registers 7

    .line 95
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 97
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-static {}, Lcom/ansub/tvhome/HomeButton;->bootTime()J

    move-result-wide v2

    const-string v4, "google_tv_boot"

    invoke-interface {v1, v4, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 98
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->bootCount(Landroid/content/Context;)I

    move-result v2

    const-string v3, "google_tv_boot_count"

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_24

    return v2

    .line 100
    :cond_24
    :try_start_24
    new-instance v1, Landroid/content/Intent;

    const-string v5, "android.intent.action.MAIN"

    invoke-direct {v1, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v5, "android.intent.category.HOME"

    invoke-virtual {v1, v5}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    sget-object v5, Lcom/ansub/tvhome/HomeButton;->GOOGLE_TV_HOME:Landroid/content/ComponentName;

    .line 101
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v1

    const/high16 v5, 0x10000000

    invoke-virtual {v1, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v1

    .line 100
    invoke-virtual {p0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_40
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_40} :catch_42

    const/4 p0, 0x1

    return p0

    .line 104
    :catch_42
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return v2
.end method

.method private static prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .registers 3

    const-string v0, "home_button"

    const/4 v1, 0x0

    .line 62
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method private setupDone()Z
    .registers 4

    .line 58
    invoke-virtual {p0}, Lcom/ansub/tvhome/HomeButton;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    const-string v1, "user_setup_complete"

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result v0

    if-ne v0, v2, :cond_e

    goto :goto_f

    :cond_e
    const/4 v2, 0x0

    :goto_f
    return v2
.end method

.method private stayingOnGoogleTv(Landroid/content/SharedPreferences;)Z
    .registers 11

    const-string v0, "google_tv_boot"

    .line 86
    invoke-interface {p1, v0}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_a

    return v2

    .line 87
    :cond_a
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->bootCount(Landroid/content/Context;)I

    move-result v1

    const-string v3, "google_tv_boot_count"

    const/4 v4, -0x1

    .line 88
    invoke-interface {p1, v3, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    const/4 v4, 0x1

    if-ltz v1, :cond_1e

    if-ltz v3, :cond_1e

    if-ne v1, v3, :cond_1d

    const/4 v2, 0x1

    :cond_1d
    return v2

    .line 90
    :cond_1e
    invoke-static {}, Lcom/ansub/tvhome/HomeButton;->bootTime()J

    move-result-wide v5

    const-wide/16 v7, 0x0

    invoke-interface {p1, v0, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    sub-long/2addr v5, v0

    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    move-result-wide v0

    const-wide/16 v5, 0x1388

    cmp-long p1, v0, v5

    if-gez p1, :cond_34

    const/4 v2, 0x1

    :cond_34
    return v2
.end method


# virtual methods
.method public onAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .registers 11

    .line 28
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    move-result v0

    const/16 v1, 0x20

    if-ne v0, v1, :cond_ae

    sget-object v0, Lcom/ansub/tvhome/HomeButton;->GOOGLE_TV_HOME:Landroid/content/ComponentName;

    .line 29
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_ae

    .line 30
    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getClassName()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_ae

    invoke-direct {p0}, Lcom/ansub/tvhome/HomeButton;->setupDone()Z

    move-result p1

    if-nez p1, :cond_36

    goto/16 :goto_ae

    .line 31
    :cond_36
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 32
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/HomeButton;->stayingOnGoogleTv(Landroid/content/SharedPreferences;)Z

    move-result v0

    if-eqz v0, :cond_41

    return-void

    .line 33
    :cond_41
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    .line 34
    sget-wide v2, Lcom/ansub/tvhome/HomeButton;->lastOpened:J

    sub-long v2, v0, v2

    const-wide/16 v4, 0x1f4

    cmp-long v6, v2, v4

    if-gez v6, :cond_50

    return-void

    :cond_50
    const-wide/16 v2, -0x1

    const-string v4, "pending"

    .line 37
    invoke-interface {p1, v4, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    const-wide/16 v5, 0x0

    cmp-long v7, v2, v5

    if-ltz v7, :cond_6b

    cmp-long v5, v0, v2

    if-ltz v5, :cond_6b

    sub-long v2, v0, v2

    const-wide/16 v5, 0xbb8

    cmp-long v8, v2, v5

    if-gez v8, :cond_6b

    return-void

    :cond_6b
    const/4 v2, 0x0

    const-string v3, "failures"

    .line 39
    invoke-interface {p1, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    if-ltz v7, :cond_76

    add-int/lit8 v2, v2, 0x1

    :cond_76
    const/4 v5, 0x3

    if-lt v2, v5, :cond_89

    .line 42
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1, v3, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void

    .line 46
    :cond_89
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1, v4, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1, v3, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result p1

    if-nez p1, :cond_9c

    return-void

    .line 47
    :cond_9c
    sput-wide v0, Lcom/ansub/tvhome/HomeButton;->lastOpened:J

    .line 49
    :try_start_9e
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/ansub/tvhome/MainActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v0, 0x10000000

    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/HomeButton;->startActivity(Landroid/content/Intent;)V
    :try_end_ae
    .catch Ljava/lang/Exception; {:try_start_9e .. :try_end_ae} :catch_ae

    :catch_ae
    :cond_ae
    :goto_ae
    return-void
.end method

.method public onInterrupt()V
    .registers 1

    return-void
.end method
