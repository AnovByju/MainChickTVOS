.class public Lcom/ansub/tvhome/MainActivity;
.super Landroid/app/Activity;
.source "MainActivity.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ansub/tvhome/MainActivity$Icon;,
        Lcom/ansub/tvhome/MainActivity$Pick;
    }
.end annotation


# static fields
.field private static final ADD:Ljava/lang/String; = "add"

.field private static final DOCK:[Ljava/lang/String;

.field private static final EDIT_ITEMS:[Ljava/lang/String;

.field private static final EDIT_ITEMS_SYSTEM:[Ljava/lang/String;

.field private static final ETHERNET:I = 0x4

.field private static final FAKE_INPUT_PKG:Ljava/lang/String; = "com.ansub.fakeinput"

.field private static final FOCUS_EASE:Landroid/view/animation/Interpolator;

.field private static final FOCUS_MS:I = 0xf0

.field private static final GAP:I = 0x24

.field private static final GRID_MIN_TOP:I = 0x190

.field private static final ICON_BUTTON:I = 0x48

.field private static final ICON_GAP:I = 0xc

.field private static final ICON_SIZE:I = 0x28

.field private static final ICON_TOP:I = 0x4c

.field private static final INPUT_PLAYER:Ljava/lang/String; = "com.google.android.tv.inputplayer"

.field private static final INPUT_PRESETS:[Ljava/lang/String;

.field private static final KEEP_RUNNING:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final LIVE_TV:[[Ljava/lang/String;

.field private static final MARGIN:I = 0x60

.field private static final MAX_INPUTS:I = 0x4

.field private static final NETWORK:Ljava/lang/String; = "network"

.field private static final NOT_APPS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final OFFLINE:I = 0x0

.field private static final PER_ROW:I = 0x6

.field private static final PLAY_STORE:Ljava/lang/String; = "com.android.vending"

.field private static final PREFS:Ljava/lang/String; = "config"

.field private static final PREF_CLOCK:Ljava/lang/String; = "clock"

.field private static final PREF_FAKE_INPUTS:Ljava/lang/String; = "fakeinputs"

.field private static final PREF_HIDDEN_INPUTS:Ljava/lang/String; = "hiddeninputs"

.field private static final PREF_INPUT_NAMES:Ljava/lang/String; = "inputnames"

.field private static final QUICK:Ljava/lang/String; = "quick:"

.field private static final QUICK_ICONS:[[I

.field private static final QUICK_LABELS:[Ljava/lang/String;

.field private static final QUICK_NAMES:[Ljava/lang/String;

.field private static final RADIUS:I = 0x20

.field private static final RADIUS_UP:I = 0x8

.field private static final ROW1_TOP:I = 0x25c

.field private static final ROW_STEP:I = 0xe0

.field private static final SETTINGS:Ljava/lang/String; = "settings"

.field private static final SETTINGS_ITEMS:[Ljava/lang/String;

.field private static final SPRING:Landroid/view/animation/Interpolator;

.field private static final TCL_SHOW_WINDOW:Ljava/lang/String; = "com.tcl.settings.SHOW_WINDOW"

.field private static final TV_DISPLAY_SOUND:[Ljava/lang/String;

.field private static final WALLPAPERS:[[I

.field private static final WALLPAPER_NAMES:[Ljava/lang/String;

.field private static regular:Landroid/graphics/Typeface;

.field private static semibold:Landroid/graphics/Typeface;


# instance fields
.field private backHeld:Z

.field private dirty:Z

.field private dockView:Landroid/view/View;

.field private focusedKey:Ljava/lang/String;

.field private gridTop:I

.field private final homeOk:Ljava/lang/Runnable;

.field private final lifts:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/view/View;",
            "Landroid/animation/ValueAnimator;",
            ">;"
        }
    .end annotation
.end field

.field private longPressed:Z

.field private moveHint:Landroid/widget/TextView;

.field private movingKey:Ljava/lang/String;

.field private netIcon:Landroid/widget/ImageView;

.field private netState:I

.field private final networkChanged:Landroid/net/ConnectivityManager$NetworkCallback;

.field private okDownKey:Ljava/lang/String;

.field private final packagesChanged:Landroid/content/BroadcastReceiver;

.field private pillView:Landroid/view/View;

.field private root:Landroid/widget/FrameLayout;

.field private final rowApps:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private scale:F

.field private shelfView:Landroid/view/View;

.field private shownLocale:Ljava/util/Locale;

.field private tileH:I

.field private tileW:I

.field private final tiles:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$LONMOWiuhiQw9PTDHuB3hwsVX6o(Lcom/ansub/tvhome/MainActivity;)V
    .registers 1

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->openBrightness()V

    return-void
.end method

.method public static synthetic $r8$lambda$w_vyHmiMqcr7P3Ka3NAOl0a1tos(Lcom/ansub/tvhome/MainActivity;I)V
    .registers 2

    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->showWallpaper(I)V

    return-void
.end method

.method public static synthetic $r8$lambda$ygC346WaLzJmJYq7mF0x-8ntq0k(Lcom/ansub/tvhome/MainActivity;)V
    .registers 1

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->showHiddenInputs()V

    return-void
.end method

.method static constructor <clinit>()V
    .registers 21

    const-string v0, "com.android.vending"

    const-string v1, "com.android.tv.settings"

    const-string v2, "com.android.tv"

    const-string v3, "com.google.android.tvlauncher"

    const-string v4, "com.google.android.apps.tv.launcherx"

    const-string v5, "com.google.android.leanbacklauncher"

    .line 88
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->NOT_APPS:Ljava/util/List;

    const-string v0, "Uninstall"

    const-string v1, "Move"

    const-string v2, "Replace"

    const-string v3, "Remove from home"

    .line 94
    filled-new-array {v1, v2, v3, v0}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->EDIT_ITEMS:[Ljava/lang/String;

    const-string v0, "App info"

    .line 95
    filled-new-array {v1, v2, v3, v0}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->EDIT_ITEMS_SYSTEM:[Ljava/lang/String;

    const-string v0, "sound"

    const-string v1, "picture"

    const-string v2, "bluetooth"

    .line 100
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->QUICK_NAMES:[Ljava/lang/String;

    const-string v0, "Sound"

    const-string v1, "Picture"

    const-string v2, "Bluetooth"

    .line 101
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->QUICK_LABELS:[Ljava/lang/String;

    const/4 v0, 0x3

    new-array v1, v0, [[I

    .line 102
    sget-object v2, Lcom/ansub/tvhome/LineIcon;->BLUETOOTH:[I

    const/4 v3, 0x0

    aput-object v2, v1, v3

    sget-object v2, Lcom/ansub/tvhome/LineIcon;->SOUND:[I

    const/4 v4, 0x1

    aput-object v2, v1, v4

    sget-object v2, Lcom/ansub/tvhome/LineIcon;->PICTURE:[I

    const/4 v5, 0x2

    aput-object v2, v1, v5

    sput-object v1, Lcom/ansub/tvhome/MainActivity;->QUICK_ICONS:[[I

    const-string v6, "TV"

    const-string v7, "PlayStation"

    const-string v8, "Xbox"

    const-string v9, "Switch"

    const-string v10, "Laptop"

    const-string v11, "PC"

    const-string v12, "Blu-ray"

    const-string v13, "Soundbar"

    .line 114
    filled-new-array/range {v6 .. v13}, [Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/ansub/tvhome/MainActivity;->INPUT_PRESETS:[Ljava/lang/String;

    .line 123
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    const v2, 0x3fe66666    # 1.8f

    invoke-direct {v1, v2}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    sput-object v1, Lcom/ansub/tvhome/MainActivity;->FOCUS_EASE:Landroid/view/animation/Interpolator;

    .line 124
    new-instance v1, Landroid/view/animation/OvershootInterpolator;

    const v2, 0x3f933333    # 1.15f

    invoke-direct {v1, v2}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    sput-object v1, Lcom/ansub/tvhome/MainActivity;->SPRING:Landroid/view/animation/Interpolator;

    const-string v1, "Brightness"

    const-string v2, "TV settings"

    const-string v6, "Wallpaper"

    .line 130
    filled-new-array {v6, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/ansub/tvhome/MainActivity;->SETTINGS_ITEMS:[Ljava/lang/String;

    const-string v1, "com.android.tv.settings"

    const-string v2, "com.android.tv.settings.device.displaysound.DisplaySoundActivity"

    .line 132
    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/ansub/tvhome/MainActivity;->TV_DISPLAY_SOUND:[Ljava/lang/String;

    const-string v6, "Dusk"

    const-string v7, "Midnight"

    const-string v8, "Plum"

    const-string v9, "Forest"

    const-string v10, "Graphite"

    const-string v11, "Ocean"

    const-string v12, "Ember"

    const-string v13, "Sunset"

    const-string v14, "Lagoon"

    const-string v15, "Aurora"

    const-string v16, "Coral"

    const-string v17, "Iris"

    const-string v18, "Meadow"

    const-string v19, "Gold"

    const-string v20, "Custom"

    .line 138
    filled-new-array/range {v6 .. v20}, [Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/ansub/tvhome/MainActivity;->WALLPAPER_NAMES:[Ljava/lang/String;

    const/16 v1, 0xf

    new-array v1, v1, [[I

    const v2, -0xeaeff1

    const v6, -0xf5f7f7

    const v7, -0xfafbfb

    const v8, 0x36ff8048

    const v9, 0x2eaa3c8c

    .line 140
    filled-new-array {v2, v6, v7, v8, v9}, [I

    move-result-object v10

    aput-object v10, v1, v3

    const v10, 0x554a6cff

    const v11, 0x44a050f0

    const v12, -0xf1ede0

    const v13, -0xf7f5ed

    const v14, -0xfbfaf7

    filled-new-array {v12, v13, v14, v10, v11}, [I

    move-result-object v10

    aput-object v10, v1, v4

    const v10, 0x38c050b4

    const v11, 0x2e6440d2

    const v12, -0xe8f1e7

    const v13, -0xf3f8f3

    const v14, -0xfafcfa

    filled-new-array {v12, v13, v14, v10, v11}, [I

    move-result-object v10

    aput-object v10, v1, v5

    const v10, 0x3050b478

    const v11, 0x28289682

    const v12, -0xf3eaf1

    const v13, -0xf8f3f7

    const v14, -0xfcf9fc

    filled-new-array {v12, v13, v14, v10, v11}, [I

    move-result-object v10

    aput-object v10, v1, v0

    const v0, 0x1cffffff

    const v10, 0x16a0b4c8

    const v11, -0xeae9e9

    const v12, -0xf4f3f3

    const v13, -0xfafafa

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/4 v10, 0x4

    aput-object v0, v1, v10

    const v0, 0x3426b4c8

    const v10, 0x2e2a64c0

    const v11, -0xf5eae9

    const v12, -0xf9f3f2

    const v13, -0xfcf9f9

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/4 v10, 0x5

    aput-object v0, v1, v10

    const v0, 0x40ff5a24

    const v10, 0x32c8283c

    const v11, -0xe6f2f8

    const v12, -0xf2f9fb

    const v13, -0xf9fcfd

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/4 v10, 0x6

    aput-object v0, v1, v10

    const v0, -0x5f0075b4

    const v10, -0x7f1fba86

    const v11, -0x73c5a2

    const v12, -0xa1dcb8

    const v13, -0xddefe2

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/4 v10, 0x7

    aput-object v0, v1, v10

    const v0, -0x6fcf3720

    const v10, -0x7f85b320

    const v11, -0xeba772

    const v12, -0xeac992

    const v13, -0xf5e9ce

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/16 v10, 0x8

    aput-object v0, v1, v10

    const v0, -0x6fc71f60

    const v10, -0x6f5faf10

    const v11, -0xf0bfb8

    const v12, -0xf0d1c6

    const v13, -0xf7ebe4

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/16 v10, 0x9

    aput-object v0, v1, v10

    const v0, -0x6f004f90

    const v10, 0x70e04090

    const v11, -0x3f9fb2

    const v12, -0x75cbaa

    const v13, -0xd1edd0

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/16 v10, 0xa

    aput-object v0, v1, v10

    const v0, -0x6f3f7f01

    const v10, -0x7fb58301

    const v11, -0xa5c352

    const v12, -0xc5d57c

    const v13, -0xe9edc6

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/16 v10, 0xb

    aput-object v0, v1, v10

    const v0, -0x6f571f90

    const v10, 0x6030a8a8

    const v11, -0xd191b4

    const v12, -0xe3b5c0

    const v13, -0xf5dfe2

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/16 v10, 0xc

    aput-object v0, v1, v10

    const v0, -0x6f002fa0

    const v10, 0x70ff5040

    const v11, -0x4f89dc

    const v12, -0x79bfe2

    const v13, -0xd5ebf0

    filled-new-array {v11, v12, v13, v0, v10}, [I

    move-result-object v0

    const/16 v10, 0xd

    aput-object v0, v1, v10

    const/16 v0, 0xe

    filled-new-array {v2, v6, v7, v8, v9}, [I

    move-result-object v2

    aput-object v2, v1, v0

    sput-object v1, Lcom/ansub/tvhome/MainActivity;->WALLPAPERS:[[I

    const-string v0, "in.startv.hotstar"

    const-string v1, "org.smarttube.stable"

    const-string v2, "com.google.android.youtube.tv"

    const-string v6, "com.netflix.ninja"

    const-string v7, "com.amazon.amazonvideo.livingroom"

    .line 537
    filled-new-array {v2, v6, v7, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->DOCK:[Ljava/lang/String;

    const-string v0, "com.spotify.tv.android"

    const-string v1, "com.google.android.youtube.tvmusic"

    const-string v2, "com.adguard.android"

    .line 584
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->KEEP_RUNNING:Ljava/util/List;

    new-array v0, v5, [[Ljava/lang/String;

    const-string v1, "com.android.tv"

    const-string v2, "com.android.tv.MainActivity"

    .line 1053
    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v3

    const-string v1, "com.droidlogic.android.tv"

    const-string v2, "com.android.tv.TvActivity"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v4

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->LIVE_TV:[[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    .line 74
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    .line 157
    iput v0, p0, Lcom/ansub/tvhome/MainActivity;->scale:F

    .line 163
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    .line 164
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Lcom/ansub/tvhome/MainActivity;->lifts:Ljava/util/Map;

    const/4 v0, 0x1

    .line 165
    iput-boolean v0, p0, Lcom/ansub/tvhome/MainActivity;->dirty:Z

    .line 168
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    .line 179
    new-instance v0, Lcom/ansub/tvhome/MainActivity$1;

    invoke-direct {v0, p0}, Lcom/ansub/tvhome/MainActivity$1;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    iput-object v0, p0, Lcom/ansub/tvhome/MainActivity;->packagesChanged:Landroid/content/BroadcastReceiver;

    const/4 v0, -0x1

    .line 189
    iput v0, p0, Lcom/ansub/tvhome/MainActivity;->netState:I

    .line 190
    new-instance v0, Lcom/ansub/tvhome/MainActivity$2;

    invoke-direct {v0, p0}, Lcom/ansub/tvhome/MainActivity$2;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    iput-object v0, p0, Lcom/ansub/tvhome/MainActivity;->networkChanged:Landroid/net/ConnectivityManager$NetworkCallback;

    .line 365
    new-instance v0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda28;

    invoke-direct {v0, p0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda28;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    iput-object v0, p0, Lcom/ansub/tvhome/MainActivity;->homeOk:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic access$002(Lcom/ansub/tvhome/MainActivity;Z)Z
    .registers 2

    .line 74
    iput-boolean p1, p0, Lcom/ansub/tvhome/MainActivity;->dirty:Z

    return p1
.end method

.method static synthetic access$100(Lcom/ansub/tvhome/MainActivity;)V
    .registers 1

    .line 74
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->refreshApps()V

    return-void
.end method

.method static synthetic access$200(Lcom/ansub/tvhome/MainActivity;)V
    .registers 1

    .line 74
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->refreshNetwork()V

    return-void
.end method

.method static synthetic access$300(Lcom/ansub/tvhome/MainActivity;)Ljava/util/Map;
    .registers 1

    .line 74
    iget-object p0, p0, Lcom/ansub/tvhome/MainActivity;->lifts:Ljava/util/Map;

    return-object p0
.end method

.method static synthetic access$400(Lcom/ansub/tvhome/MainActivity;I)I
    .registers 2

    .line 74
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result p0

    return p0
.end method

.method static synthetic access$500()Landroid/graphics/Typeface;
    .registers 1

    .line 74
    sget-object v0, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    return-object v0
.end method

.method static synthetic access$600(Lcom/ansub/tvhome/MainActivity;IILandroid/graphics/Typeface;)Landroid/widget/TextView;
    .registers 4

    .line 74
    invoke-direct {p0, p1, p2, p3}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object p0

    return-object p0
.end method

.method private addIcon(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;I)Landroid/widget/ImageView;
    .registers 13

    const/16 v0, 0x48

    .line 992
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v0

    const/16 v1, 0x28

    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    .line 993
    new-instance v2, Landroid/widget/FrameLayout;

    invoke-direct {v2, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 994
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v4, 0x1

    .line 995
    invoke-virtual {v3, v4}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/4 v5, 0x0

    .line 996
    invoke-virtual {v3, v5}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 997
    invoke-virtual {v2, v3}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 998
    new-instance v6, Landroid/widget/ImageView;

    invoke-direct {v6, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 999
    invoke-virtual {v6, p3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1000
    new-instance p3, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v7, 0x11

    invoke-direct {p3, v1, v1, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v2, v6, p3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1001
    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setFocusable(Z)V

    .line 1002
    invoke-virtual {v2, p1}, Landroid/widget/FrameLayout;->setTag(Ljava/lang/Object;)V

    .line 1003
    invoke-virtual {v2, p2}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1004
    new-instance p2, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;

    invoke-direct {p2, p0, p1, v3}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable;)V

    invoke-virtual {v2, p2}, Landroid/widget/FrameLayout;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 1008
    new-instance p2, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda14;

    invoke-direct {p2, p0, p1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda14;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;)V

    invoke-virtual {v2, p2}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1009
    new-instance p1, Landroid/widget/FrameLayout;

    invoke-direct {p1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 1010
    invoke-virtual {p1, v5}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 1011
    new-instance p2, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {p2, v0, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v2, p2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1012
    iget-object p2, p0, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    const/16 p3, 0x4c

    invoke-direct {p0, p3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result p3

    invoke-static {p4, p3, v0, v0}, Lcom/ansub/tvhome/MainActivity;->at(IIII)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object p3

    invoke-virtual {p2, p1, p3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1013
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v6
.end method

.method private addTile(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;[ILandroid/graphics/drawable/Drawable;IIII)V
    .registers 27

    move-object/from16 v6, p0

    move-object/from16 v7, p2

    move-object/from16 v0, p3

    move-object/from16 v1, p4

    move-object/from16 v2, p5

    move-object/from16 v3, p6

    move/from16 v8, p9

    move/from16 v9, p10

    .line 833
    new-instance v10, Landroid/widget/FrameLayout;

    invoke-direct {v10, v6}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 834
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v4}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v5, 0x20

    .line 835
    invoke-direct {v6, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v4, v5}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const/16 v5, 0x18

    const/4 v13, -0x1

    const/4 v14, 0x1

    if-eqz v1, :cond_46

    const v2, -0xe1e5e4

    .line 837
    invoke-virtual {v4, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 838
    new-instance v2, Landroid/widget/ImageView;

    invoke-direct {v2, v6}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 839
    invoke-direct {v6, v1, v8, v9}, Lcom/ansub/tvhome/MainActivity;->fit(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 840
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v3, v13, v13}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v10, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto/16 :goto_d7

    :cond_46
    const v15, 0x1affffff

    .line 843
    invoke-virtual {v4, v15}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/4 v15, 0x2

    .line 844
    invoke-direct {v6, v15}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v15

    invoke-static {v14, v15}, Ljava/lang/Math;->max(II)I

    move-result v15

    const v13, 0x2effffff

    invoke-virtual {v4, v15, v13}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 845
    new-instance v13, Landroid/widget/LinearLayout;

    invoke-direct {v13, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 846
    invoke-virtual {v13, v14}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v15, 0x11

    .line 847
    invoke-virtual {v13, v15}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 848
    new-instance v11, Landroid/widget/ImageView;

    invoke-direct {v11, v6}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    if-eqz v2, :cond_72

    const/16 v12, 0x2c

    goto :goto_74

    :cond_72
    const/16 v12, 0x40

    .line 849
    :goto_74
    invoke-direct {v6, v12}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v12

    if-eqz v2, :cond_83

    .line 850
    new-instance v3, Lcom/ansub/tvhome/LineIcon;

    invoke-direct {v3, v2}, Lcom/ansub/tvhome/LineIcon;-><init>([I)V

    invoke-virtual {v11, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_8c

    :cond_83
    if-eqz v3, :cond_8c

    .line 851
    invoke-direct {v6, v3, v12, v12}, Lcom/ansub/tvhome/MainActivity;->fit(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v11, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 852
    :cond_8c
    :goto_8c
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v2, v12, v12}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v13, v11, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 853
    invoke-direct {v6, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    const v3, -0x1f000001

    sget-object v11, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    invoke-direct {v6, v2, v3, v11}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v2

    .line 854
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 855
    invoke-virtual {v2, v14}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 856
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 857
    invoke-virtual {v2, v15}, Landroid/widget/TextView;->setGravity(I)V

    const/16 v3, 0x10

    .line 858
    invoke-direct {v6, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v11

    invoke-direct {v6, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    const/4 v12, 0x0

    invoke-virtual {v2, v11, v12, v3, v12}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 859
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v11, -0x2

    invoke-direct {v3, v11, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v11, 0xc

    .line 860
    invoke-direct {v6, v11}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v11

    iput v11, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 861
    invoke-virtual {v13, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 862
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    invoke-direct {v2, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v10, v13, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 864
    :goto_d7
    invoke-virtual {v10, v4}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 865
    invoke-virtual {v10, v14}, Landroid/widget/FrameLayout;->setClipToOutline(Z)V

    .line 866
    invoke-virtual {v10, v14}, Landroid/widget/FrameLayout;->setFocusable(Z)V

    .line 867
    invoke-virtual {v10, v7}, Landroid/widget/FrameLayout;->setTag(Ljava/lang/Object;)V

    const/4 v11, 0x0

    if-nez v1, :cond_e8

    move-object v12, v11

    goto :goto_f4

    .line 870
    :cond_e8
    invoke-direct {v6, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    sget-object v3, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    const/4 v5, -0x1

    invoke-direct {v6, v2, v5, v3}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v2

    move-object v12, v2

    :goto_f4
    if-eqz v12, :cond_100

    .line 872
    invoke-virtual {v12, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 873
    invoke-virtual {v12, v14}, Landroid/widget/TextView;->setGravity(I)V

    const/4 v0, 0x4

    .line 874
    invoke-virtual {v12, v0}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_100
    if-nez v1, :cond_103

    goto :goto_104

    :cond_103
    const/4 v14, 0x0

    .line 878
    :goto_104
    new-instance v13, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    move-object v3, v4

    move v4, v14

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable;ZLandroid/widget/TextView;)V

    invoke-virtual {v10, v13}, Landroid/widget/FrameLayout;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 894
    iget-object v0, v6, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v0, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    .line 895
    new-instance v1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda16;

    invoke-direct {v1, v6, v7}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda16;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;)V

    invoke-virtual {v10, v1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    if-eqz v0, :cond_12c

    .line 896
    new-instance v1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda17;

    invoke-direct {v1, v6, v7}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda17;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;)V

    invoke-virtual {v10, v1}, Landroid/widget/FrameLayout;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    :cond_12c
    if-eqz v0, :cond_134

    .line 899
    new-instance v11, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda18;

    invoke-direct {v11, v6, v7}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda18;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;)V

    goto :goto_157

    .line 900
    :cond_134
    invoke-static/range {p2 .. p2}, Lcom/ansub/tvhome/MainActivity;->isInput(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_140

    new-instance v11, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda19;

    invoke-direct {v11, v6, v7}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda19;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;)V

    goto :goto_157

    :cond_140
    const-string v0, "add"

    .line 901
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_157

    invoke-direct/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->hiddenInputs()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_157

    new-instance v11, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda20;

    invoke-direct {v11, v6}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda20;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    .line 902
    :cond_157
    :goto_157
    new-instance v0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;

    invoke-direct {v0, v6, v7, v11}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;Ljava/lang/Runnable;)V

    invoke-virtual {v10, v0}, Landroid/widget/FrameLayout;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 931
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, v6}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 932
    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 933
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v1, v8, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v10, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz v12, :cond_185

    .line 935
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v8, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/16 v3, 0x16

    .line 936
    invoke-direct {v6, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    add-int/2addr v3, v9

    iput v3, v1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 937
    invoke-virtual {v0, v12, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_186

    :cond_185
    const/4 v2, -0x2

    :goto_186
    move/from16 v1, p7

    move/from16 v3, p8

    .line 939
    invoke-static {v1, v3, v8, v2}, Lcom/ansub/tvhome/MainActivity;->at(IIII)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v1

    move-object/from16 v2, p1

    invoke-virtual {v2, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 940
    iget-object v0, v6, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private allInputs()Ljava/util/List;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/media/tv/TvInputInfo;",
            ">;"
        }
    .end annotation

    .line 1670
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const-string v1, "tv_input"

    .line 1671
    invoke-virtual {p0, v1}, Lcom/ansub/tvhome/MainActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/tv/TvInputManager;

    if-nez v1, :cond_10

    return-object v0

    .line 1673
    :cond_10
    invoke-virtual {v1}, Landroid/media/tv/TvInputManager;->getTvInputList()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_18
    :goto_18
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/media/tv/TvInputInfo;

    invoke-direct {p0, v2}, Lcom/ansub/tvhome/MainActivity;->countsAsInput(Landroid/media/tv/TvInputInfo;)Z

    move-result v3

    if-eqz v3, :cond_18

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_18

    .line 1674
    :cond_2e
    new-instance v1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda43;

    invoke-direct {v1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda43;-><init>()V

    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    return-object v0
.end method

.method private appList(Landroid/content/pm/PackageManager;)Ljava/util/List;
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/pm/PackageManager;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 328
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const-string v1, "config"

    const/4 v2, 0x0

    .line 329
    invoke-virtual {p0, v1, v2}, Lcom/ansub/tvhome/MainActivity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v3, "apps"

    const/4 v4, 0x0

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1c

    const-string v3, "[,\\s]+"

    .line 330
    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    goto :goto_1e

    :cond_1c
    sget-object v3, Lcom/ansub/tvhome/Apps;->LIST:[Ljava/lang/String;

    .line 331
    :goto_1e
    array-length v4, v3

    const/4 v5, 0x0

    :goto_20
    if-ge v5, v4, :cond_3c

    aget-object v6, v3, v5

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_39

    invoke-interface {v0, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_39

    invoke-static {p1, v6}, Lcom/ansub/tvhome/MainActivity;->launchIntent(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v7

    if-eqz v7, :cond_39

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_39
    add-int/lit8 v5, v5, 0x1

    goto :goto_20

    :cond_3c
    if-nez v1, :cond_9b

    .line 334
    new-instance v1, Landroid/content/Intent;

    const-string v3, "android.intent.action.MAIN"

    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v3, "android.intent.category.LEANBACK_LAUNCHER"

    invoke-virtual {v1, v3}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    .line 335
    invoke-virtual {p1, v1, v2}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_53
    :goto_53
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/pm/ResolveInfo;

    .line 336
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x6

    if-lt v3, v4, :cond_67

    goto :goto_9b

    .line 337
    :cond_67
    iget-object v3, v1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v3, v3, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 338
    iget-object v1, v1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v1, v1, Landroid/content/pm/ActivityInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget v1, v1, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 v4, v1, 0x1

    if-eqz v4, :cond_7b

    and-int/lit16 v1, v1, 0x80

    if-nez v1, :cond_7b

    const/4 v1, 0x1

    goto :goto_7c

    :cond_7b
    const/4 v1, 0x0

    :goto_7c
    if-nez v1, :cond_53

    .line 341
    invoke-interface {v0, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_53

    sget-object v1, Lcom/ansub/tvhome/MainActivity;->NOT_APPS:Ljava/util/List;

    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_53

    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_97

    goto :goto_53

    .line 342
    :cond_97
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_53

    :cond_9b
    :goto_9b
    return-object v0
.end method

.method private static at(IIII)Landroid/widget/FrameLayout$LayoutParams;
    .registers 5

    .line 1797
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v0, p2, p3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 1798
    iput p0, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 1799
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    return-object v0
.end method

.method private background([I)Landroid/graphics/drawable/Drawable;
    .registers 11

    .line 430
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    sget-object v1, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    const/4 v2, 0x0

    aget v3, p1, v2

    const/4 v4, 0x1

    aget v5, p1, v4

    const/4 v6, 0x2

    aget v7, p1, v6

    filled-new-array {v3, v5, v7}, [I

    move-result-object v3

    invoke-direct {v0, v1, v3}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    const/4 v1, 0x3

    .line 432
    aget v3, p1, v1

    const/16 v5, 0x4e2

    invoke-direct {p0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    int-to-float v5, v5

    const v7, 0x3da3d70a    # 0.08f

    const v8, -0x420a3d71    # -0.12f

    invoke-static {v3, v7, v8, v5}, Lcom/ansub/tvhome/MainActivity;->radial(IFFF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    const/4 v5, 0x4

    .line 433
    aget p1, p1, v5

    const/16 v5, 0x3e8

    invoke-direct {p0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    int-to-float v5, v5

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, 0x3f8ccccd    # 1.1f

    invoke-static {p1, v7, v8, v5}, Lcom/ansub/tvhome/MainActivity;->radial(IFFF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p1

    new-array v5, v1, [Landroid/graphics/drawable/GradientDrawable;

    aput-object v0, v5, v2

    aput-object v3, v5, v4

    aput-object p1, v5, v6

    const/4 v7, 0x0

    :goto_44
    if-ge v7, v1, :cond_4e

    .line 434
    aget-object v8, v5, v7

    invoke-virtual {v8, v4}, Landroid/graphics/drawable/GradientDrawable;->setDither(Z)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_44

    .line 435
    :cond_4e
    new-instance v5, Landroid/graphics/drawable/LayerDrawable;

    new-array v1, v1, [Landroid/graphics/drawable/Drawable;

    aput-object v0, v1, v2

    aput-object v3, v1, v4

    aput-object p1, v1, v6

    invoke-direct {v5, v1}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 436
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 438
    :try_start_6f
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p1, v0, v1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    .line 439
    invoke-virtual {v5, v2, v2, p1, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 440
    new-instance p1, Landroid/graphics/Canvas;

    invoke-direct {p1, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {v5, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 441
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1a

    if-lt p1, v0, :cond_92

    .line 442
    sget-object p1, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v1, p1, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    if-eqz p1, :cond_92

    .line 444
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    move-object v1, p1

    .line 448
    :cond_92
    new-instance p1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-direct {p1, v0, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V
    :try_end_9b
    .catchall {:try_start_6f .. :try_end_9b} :catchall_9c

    return-object p1

    :catchall_9c
    return-object v5
.end method

.method private static blend(IIF)I
    .registers 6

    const/16 v0, 0x18

    .line 981
    invoke-static {p0, p1, v0, p2}, Lcom/ansub/tvhome/MainActivity;->channel(IIIF)I

    move-result v1

    shl-int/lit8 v0, v1, 0x18

    const/16 v1, 0x10

    invoke-static {p0, p1, v1, p2}, Lcom/ansub/tvhome/MainActivity;->channel(IIIF)I

    move-result v2

    shl-int/lit8 v1, v2, 0x10

    or-int/2addr v0, v1

    const/16 v1, 0x8

    .line 982
    invoke-static {p0, p1, v1, p2}, Lcom/ansub/tvhome/MainActivity;->channel(IIIF)I

    move-result v2

    shl-int/lit8 v1, v2, 0x8

    or-int/2addr v0, v1

    const/4 v1, 0x0

    invoke-static {p0, p1, v1, p2}, Lcom/ansub/tvhome/MainActivity;->channel(IIIF)I

    move-result p0

    or-int/2addr p0, v0

    return p0
.end method

.method private buildDock()V
    .registers 17

    move-object/from16 v0, p0

    .line 543
    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    .line 544
    iget-object v2, v0, Lcom/ansub/tvhome/MainActivity;->dockView:Landroid/view/View;

    if-eqz v2, :cond_13

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_13
    const/4 v2, 0x0

    .line 545
    iput-object v2, v0, Lcom/ansub/tvhome/MainActivity;->dockView:Landroid/view/View;

    .line 546
    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    .line 547
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v4, 0x0

    .line 548
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0x11

    .line 549
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 550
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setClipChildren(Z)V

    .line 551
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v6, 0x2c

    .line 552
    invoke-direct {v0, v6}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v6, 0x26ffffff

    .line 553
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/4 v6, 0x2

    .line 554
    invoke-direct {v0, v6}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v6

    const/4 v7, 0x1

    invoke-static {v7, v6}, Ljava/lang/Math;->max(II)I

    move-result v6

    const v8, 0x33ffffff

    invoke-virtual {v5, v6, v8}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 555
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v5, 0x18

    .line 556
    invoke-direct {v0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v6

    const/16 v8, 0xe

    invoke-direct {v0, v8}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v9

    invoke-direct {v0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    invoke-direct {v0, v8}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v10

    invoke-virtual {v3, v6, v9, v5, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/16 v5, 0x4c

    .line 557
    invoke-direct {v0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    .line 558
    sget-object v6, Lcom/ansub/tvhome/MainActivity;->DOCK:[Ljava/lang/String;

    array-length v9, v6

    const/4 v10, 0x0

    :goto_74
    if-ge v4, v9, :cond_cc

    aget-object v11, v6, v4

    .line 559
    invoke-static {v2, v11}, Lcom/ansub/tvhome/MainActivity;->launchIntent(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v12

    if-nez v12, :cond_7f

    goto :goto_c8

    .line 562
    :cond_7f
    :try_start_7f
    invoke-virtual {v2, v11}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object v11
    :try_end_83
    .catch Ljava/lang/Exception; {:try_start_7f .. :try_end_83} :catch_c8

    .line 563
    new-instance v13, Landroid/widget/ImageView;

    invoke-direct {v13, v0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 564
    invoke-virtual {v13, v11}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 565
    invoke-virtual {v13, v7}, Landroid/widget/ImageView;->setFocusable(Z)V

    const/4 v11, 0x6

    .line 566
    invoke-direct {v0, v11}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v14

    invoke-direct {v0, v11}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v15

    invoke-direct {v0, v11}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v7

    invoke-direct {v0, v11}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v11

    invoke-virtual {v13, v14, v15, v7, v11}, Landroid/widget/ImageView;->setPadding(IIII)V

    .line 567
    new-instance v7, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda23;

    invoke-direct {v7, v0, v12}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda23;-><init>(Lcom/ansub/tvhome/MainActivity;Landroid/content/Intent;)V

    invoke-virtual {v13, v7}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 568
    new-instance v7, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda24;

    invoke-direct {v7, v0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda24;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    invoke-virtual {v13, v7}, Landroid/widget/ImageView;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 571
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v7, v5, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 572
    invoke-direct {v0, v8}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v11

    iput v11, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 573
    invoke-direct {v0, v8}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v11

    iput v11, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 574
    invoke-virtual {v3, v13, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    add-int/lit8 v10, v10, 0x1

    :catch_c8
    :goto_c8
    add-int/lit8 v4, v4, 0x1

    const/4 v7, 0x1

    goto :goto_74

    :cond_cc
    if-nez v10, :cond_cf

    return-void

    .line 578
    :cond_cf
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v4, 0x51

    const/4 v5, -0x2

    invoke-direct {v2, v5, v5, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    const/16 v4, 0x1c

    .line 579
    invoke-direct {v0, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    iput v4, v2, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 580
    invoke-virtual {v1, v3, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 581
    iput-object v3, v0, Lcom/ansub/tvhome/MainActivity;->dockView:Landroid/view/View;

    return-void
.end method

.method private buildPill()V
    .registers 11

    .line 589
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->pillView:Landroid/view/View;

    if-eqz v0, :cond_9

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 590
    :cond_9
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->prefs()Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "clock"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "24"

    .line 591
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "H:mm"

    const-string v3, "h:mm a"

    if-eqz v1, :cond_22

    move-object v5, v2

    goto :goto_23

    :cond_22
    move-object v5, v3

    :goto_23
    const-string v1, "12"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2d

    move-object v6, v3

    goto :goto_2e

    :cond_2d
    move-object v6, v2

    :goto_2e
    const/16 v0, 0x1e

    .line 592
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v7

    const/4 v8, -0x1

    sget-object v9, Lcom/ansub/tvhome/MainActivity;->semibold:Landroid/graphics/Typeface;

    move-object v4, p0

    .line 591
    invoke-direct/range {v4 .. v9}, Lcom/ansub/tvhome/MainActivity;->clock(Ljava/lang/String;Ljava/lang/String;IILandroid/graphics/Typeface;)Landroid/widget/TextClock;

    move-result-object v1

    .line 593
    new-instance v2, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v2}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v3, 0x24

    .line 594
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v3, 0x2affffff

    .line 595
    invoke-virtual {v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/4 v3, 0x2

    .line 596
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    const/4 v4, 0x1

    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    const v5, 0x33ffffff

    invoke-virtual {v2, v3, v5}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 597
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/16 v5, 0x11

    .line 598
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 599
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v0

    const/4 v6, 0x0

    invoke-virtual {v3, v5, v6, v0, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 600
    invoke-virtual {v3, v2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 601
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x2

    invoke-direct {v0, v5, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 602
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setFocusable(Z)V

    .line 603
    new-instance v0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda44;

    invoke-direct {v0, p0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda44;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 604
    new-instance v0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda45;

    invoke-direct {v0, v2}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda45;-><init>(Landroid/graphics/drawable/GradientDrawable;)V

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 608
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    const/16 v1, 0x60

    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    const/16 v2, 0x4c

    invoke-direct {p0, v2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    const/16 v4, 0x48

    invoke-direct {p0, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    invoke-static {v1, v2, v5, v4}, Lcom/ansub/tvhome/MainActivity;->at(IIII)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v0, v3, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 609
    iput-object v3, p0, Lcom/ansub/tvhome/MainActivity;->pillView:Landroid/view/View;

    return-void
.end method

.method private buildTiles()V
    .registers 26

    move-object/from16 v11, p0

    .line 735
    iget-object v12, v11, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    .line 736
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v0, v12}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v13

    .line 737
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    const/high16 v1, 0x60000

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setDescendantFocusability(I)V

    .line 738
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_33

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    .line 739
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    .line 740
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    goto :goto_17

    .line 742
    :cond_33
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 743
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    const/4 v14, 0x0

    .line 744
    iput-object v14, v11, Lcom/ansub/tvhome/MainActivity;->movingKey:Ljava/lang/String;

    .line 745
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->moveHint:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 747
    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v15

    const/16 v0, 0x60

    .line 748
    invoke-direct {v11, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v16

    const/16 v1, 0x24

    invoke-direct {v11, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v17

    .line 749
    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    mul-int/lit8 v2, v16, 0x2

    sub-int/2addr v1, v2

    mul-int/lit8 v3, v17, 0x5

    sub-int/2addr v1, v3

    div-int/lit8 v10, v1, 0x6

    mul-int/lit8 v1, v10, 0x9

    .line 750
    div-int/lit8 v9, v1, 0x10

    .line 751
    iput v10, v11, Lcom/ansub/tvhome/MainActivity;->tileW:I

    .line 752
    iput v9, v11, Lcom/ansub/tvhome/MainActivity;->tileH:I

    .line 754
    invoke-direct {v11, v15}, Lcom/ansub/tvhome/MainActivity;->appList(Landroid/content/pm/PackageManager;)Ljava/util/List;

    move-result-object v8

    .line 758
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v3, 0x0

    :cond_7a
    :goto_7a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v15, v4}, Lcom/ansub/tvhome/MainActivity;->launchIntent(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v4

    if-eqz v4, :cond_7a

    add-int/lit8 v3, v3, 0x1

    goto :goto_7a

    :cond_8f
    add-int/lit8 v3, v3, 0x6

    const/4 v6, 0x1

    sub-int/2addr v3, v6

    .line 759
    div-int/lit8 v3, v3, 0x6

    invoke-static {v6, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    const/16 v3, 0x190

    .line 760
    invoke-direct {v11, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    const/16 v4, 0x25c

    invoke-direct {v11, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    add-int/lit8 v5, v1, -0x1

    const/16 v14, 0xe0

    invoke-direct {v11, v14}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v18

    mul-int v5, v5, v18

    sub-int/2addr v4, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    iput v3, v11, Lcom/ansub/tvhome/MainActivity;->gridTop:I

    .line 761
    invoke-direct {v11, v14}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    mul-int v1, v1, v4

    add-int v14, v3, v1

    .line 762
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->moveHint:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout$LayoutParams;

    iget v3, v11, Lcom/ansub/tvhome/MainActivity;->gridTop:I

    const/16 v4, 0x40

    invoke-direct {v11, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    sub-int/2addr v3, v4

    iput v3, v1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 763
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    add-int v3, v14, v9

    invoke-direct {v11, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v0

    add-int/2addr v3, v0

    const/16 v0, 0x8c

    invoke-direct {v11, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v0

    add-int/2addr v3, v0

    invoke-virtual {v1, v3}, Landroid/widget/FrameLayout;->setMinimumHeight(I)V

    .line 765
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->shelfView:Landroid/view/View;

    if-eqz v0, :cond_ed

    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 766
    :cond_ed
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, v11}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v0, v11, Lcom/ansub/tvhome/MainActivity;->shelfView:Landroid/view/View;

    .line 767
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v1, 0x34

    .line 768
    invoke-direct {v11, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v1, 0x26ffffff

    .line 769
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/4 v5, 0x2

    .line 770
    invoke-direct {v11, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    invoke-static {v6, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    const v3, 0x30ffffff

    invoke-virtual {v0, v1, v3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 771
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->shelfView:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v0, 0x1c

    .line 772
    invoke-direct {v11, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v0

    .line 773
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    iget-object v3, v11, Lcom/ansub/tvhome/MainActivity;->shelfView:Landroid/view/View;

    sub-int v4, v16, v0

    iget v6, v11, Lcom/ansub/tvhome/MainActivity;->gridTop:I

    sub-int/2addr v6, v0

    .line 774
    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v19

    invoke-virtual/range {v19 .. v19}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    iget v7, v7, Landroid/util/DisplayMetrics;->widthPixels:I

    sub-int/2addr v7, v2

    mul-int/lit8 v0, v0, 0x2

    add-int/2addr v7, v0

    add-int/2addr v0, v9

    .line 773
    invoke-static {v4, v6, v7, v0}, Lcom/ansub/tvhome/MainActivity;->at(IIII)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v1, v3, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 775
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v19

    :goto_146
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1b8

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    .line 776
    invoke-static {v15, v2}, Lcom/ansub/tvhome/MainActivity;->launchIntent(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    if-nez v0, :cond_15a

    goto :goto_146

    .line 780
    :cond_15a
    :try_start_15a
    invoke-virtual {v15, v0}, Landroid/content/pm/PackageManager;->getActivityBanner(Landroid/content/Intent;)Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_15e
    .catch Ljava/lang/Exception; {:try_start_15a .. :try_end_15e} :catch_165

    if-nez v0, :cond_166

    .line 781
    :try_start_160
    invoke-virtual {v15, v2}, Landroid/content/pm/PackageManager;->getApplicationBanner(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_164
    .catch Ljava/lang/Exception; {:try_start_160 .. :try_end_164} :catch_166

    goto :goto_166

    :catch_165
    const/4 v0, 0x0

    :catch_166
    :cond_166
    :goto_166
    move-object v4, v0

    const/4 v7, 0x0

    .line 784
    :try_start_168
    invoke-virtual {v15, v2, v7}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    invoke-virtual {v15, v0}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_174
    .catch Ljava/lang/Exception; {:try_start_168 .. :try_end_174} :catch_176

    move-object v3, v0

    goto :goto_178

    :catch_176
    nop

    move-object v3, v2

    :goto_178
    if-nez v4, :cond_180

    .line 787
    :try_start_17a
    invoke-virtual {v15, v2}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_17e
    .catch Ljava/lang/Exception; {:try_start_17a .. :try_end_17e} :catch_180

    move-object v6, v0

    goto :goto_181

    :catch_180
    :cond_180
    const/4 v6, 0x0

    .line 788
    :goto_181
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 789
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 790
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    const/16 v20, 0x0

    invoke-direct {v11, v0}, Lcom/ansub/tvhome/MainActivity;->gridX(I)I

    move-result v21

    invoke-direct {v11, v0}, Lcom/ansub/tvhome/MainActivity;->gridY(I)I

    move-result v22

    move-object/from16 v0, p0

    const/16 v23, 0x2

    move-object/from16 v5, v20

    const/16 v18, 0x1

    move/from16 v7, v21

    move-object/from16 v24, v8

    move/from16 v8, v22

    move/from16 v20, v9

    move v9, v10

    move/from16 v21, v10

    move/from16 v10, v20

    invoke-direct/range {v0 .. v10}, Lcom/ansub/tvhome/MainActivity;->addTile(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;[ILandroid/graphics/drawable/Drawable;IIII)V

    move/from16 v9, v20

    move/from16 v10, v21

    move-object/from16 v8, v24

    const/4 v5, 0x2

    goto :goto_146

    :cond_1b8
    move-object/from16 v24, v8

    move/from16 v20, v9

    move/from16 v21, v10

    const/16 v18, 0x1

    const/16 v23, 0x2

    const-string v0, "com.android.vending"

    move-object/from16 v1, v24

    .line 795
    invoke-interface {v1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d4

    invoke-static {v15, v0}, Lcom/ansub/tvhome/MainActivity;->launchIntent(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_1d4

    const/4 v7, 0x1

    goto :goto_1d5

    :cond_1d4
    const/4 v7, 0x0

    .line 796
    :goto_1d5
    invoke-direct/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->hdmiInputs()Ljava/util/List;

    move-result-object v0

    rsub-int/lit8 v1, v7, 0x4

    .line 798
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-le v2, v1, :cond_1e7

    const/4 v2, 0x0

    invoke-interface {v0, v2, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    goto :goto_1e8

    :cond_1e7
    const/4 v2, 0x0

    :goto_1e8
    move-object v15, v0

    if-eqz v7, :cond_20d

    .line 800
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    const-string v3, "com.android.vending"

    const-string v4, "Play Store"

    const/4 v5, 0x0

    sget-object v6, Lcom/ansub/tvhome/LineIcon;->PLAY:[I

    const/4 v7, 0x0

    add-int v10, v21, v17

    mul-int/lit8 v10, v10, 0x0

    add-int v8, v16, v10

    move-object/from16 v0, p0

    move-object v2, v3

    move-object v3, v4

    move-object v4, v5

    move-object v5, v6

    move-object v6, v7

    move v7, v8

    move v8, v14

    move/from16 v9, v21

    move/from16 v10, v20

    invoke-direct/range {v0 .. v10}, Lcom/ansub/tvhome/MainActivity;->addTile(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;[ILandroid/graphics/drawable/Drawable;IIII)V

    const/4 v7, 0x1

    goto :goto_20e

    :cond_20d
    const/4 v7, 0x0

    .line 801
    :goto_20e
    invoke-interface {v15}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_212
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_241

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/tv/TvInputInfo;

    .line 802
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/media/tv/TvInputInfo;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v11, v0}, Lcom/ansub/tvhome/MainActivity;->inputLabel(Landroid/media/tv/TvInputInfo;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    sget-object v5, Lcom/ansub/tvhome/LineIcon;->HDMI:[I

    const/4 v6, 0x0

    add-int/lit8 v19, v7, 0x1

    add-int v10, v21, v17

    mul-int v7, v7, v10

    add-int v7, v16, v7

    move-object/from16 v0, p0

    move v8, v14

    move/from16 v9, v21

    move/from16 v10, v20

    invoke-direct/range {v0 .. v10}, Lcom/ansub/tvhome/MainActivity;->addTile(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;[ILandroid/graphics/drawable/Drawable;IIII)V

    move/from16 v7, v19

    goto :goto_212

    .line 803
    :cond_241
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    const-string v2, "settings"

    const-string v0, "Settings"

    invoke-static {v0}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    sget-object v5, Lcom/ansub/tvhome/LineIcon;->SETTINGS:[I

    const/4 v6, 0x0

    add-int/lit8 v15, v7, 0x1

    add-int v17, v21, v17

    mul-int v7, v7, v17

    add-int v7, v16, v7

    move-object/from16 v0, p0

    move v8, v14

    move/from16 v9, v21

    move/from16 v10, v20

    invoke-direct/range {v0 .. v10}, Lcom/ansub/tvhome/MainActivity;->addTile(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;[ILandroid/graphics/drawable/Drawable;IIII)V

    .line 804
    iget-object v1, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    const-string v2, "add"

    const-string v0, "Add app"

    invoke-static {v0}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    sget-object v5, Lcom/ansub/tvhome/LineIcon;->PLUS:[I

    mul-int v15, v15, v17

    add-int v7, v16, v15

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v10}, Lcom/ansub/tvhome/MainActivity;->addTile(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;[ILandroid/graphics/drawable/Drawable;IIII)V

    .line 808
    invoke-direct/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->quickList()Ljava/util/List;

    move-result-object v0

    const/16 v1, 0x48

    .line 809
    invoke-direct {v11, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    const/16 v2, 0xc

    invoke-direct {v11, v2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    .line 811
    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    sub-int v3, v3, v16

    const/16 v4, 0x28

    invoke-direct {v11, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    sub-int v4, v1, v4

    div-int/lit8 v4, v4, 0x2

    add-int/2addr v3, v4

    .line 812
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    add-int/lit8 v4, v4, 0x1

    mul-int v4, v4, v1

    sub-int/2addr v3, v4

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    mul-int v4, v4, v2

    sub-int/2addr v3, v4

    .line 813
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2b1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2eb

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 814
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "quick:"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v6, Lcom/ansub/tvhome/MainActivity;->QUICK_NAMES:[Ljava/lang/String;

    aget-object v6, v6, v4

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Lcom/ansub/tvhome/MainActivity;->QUICK_LABELS:[Ljava/lang/String;

    aget-object v6, v6, v4

    invoke-static {v6}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    new-instance v7, Lcom/ansub/tvhome/LineIcon;

    sget-object v8, Lcom/ansub/tvhome/MainActivity;->QUICK_ICONS:[[I

    aget-object v4, v8, v4

    invoke-direct {v7, v4}, Lcom/ansub/tvhome/LineIcon;-><init>([I)V

    invoke-direct {v11, v5, v6, v7, v3}, Lcom/ansub/tvhome/MainActivity;->addIcon(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;I)Landroid/widget/ImageView;

    add-int v4, v1, v2

    add-int/2addr v3, v4

    goto :goto_2b1

    :cond_2eb
    const-string v0, "Network"

    .line 817
    invoke-static {v0}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "network"

    const/4 v2, 0x0

    invoke-direct {v11, v1, v0, v2, v3}, Lcom/ansub/tvhome/MainActivity;->addIcon(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;I)Landroid/widget/ImageView;

    move-result-object v0

    iput-object v0, v11, Lcom/ansub/tvhome/MainActivity;->netIcon:Landroid/widget/ImageView;

    const/4 v0, -0x1

    .line 818
    iput v0, v11, Lcom/ansub/tvhome/MainActivity;->netState:I

    .line 819
    invoke-direct/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->refreshNetwork()V

    .line 821
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    const/high16 v1, 0x40000

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setDescendantFocusability(I)V

    .line 822
    invoke-direct/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->buildPill()V

    if-ltz v13, :cond_332

    .line 824
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v0, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_332

    .line 825
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_31f

    const-string v0, "add"

    goto :goto_331

    :cond_31f
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-static {v13, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    :goto_331
    move-object v12, v0

    .line 827
    :cond_332
    iget-object v0, v11, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v14, v2

    :cond_339
    :goto_339
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_351

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_339

    move-object v14, v1

    goto :goto_339

    :cond_351
    if-eqz v14, :cond_356

    .line 828
    invoke-virtual {v14}, Landroid/view/View;->requestFocus()Z

    :cond_356
    return-void
.end method

.method private ccLp()Landroid/widget/LinearLayout$LayoutParams;
    .registers 6

    .line 641
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v1, 0x58

    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/4 v1, 0x6

    .line 642
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    const/16 v4, 0xc

    invoke-direct {p0, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    invoke-virtual {v0, v2, v4, v1, v3}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    return-object v0
.end method

.method private ccTile(Ljava/lang/String;Ljava/lang/Runnable;Landroid/app/Dialog;Z)Landroid/widget/TextView;
    .registers 9

    .line 647
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v1, 0x18

    .line 648
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v1, 0x26ffffff

    .line 649
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/16 v1, 0x1a

    .line 650
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    const/4 v2, -0x1

    sget-object v3, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    invoke-direct {p0, v1, v2, v3}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    .line 651
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/16 p1, 0x11

    .line 652
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setGravity(I)V

    .line 653
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/4 p1, 0x1

    .line 654
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setFocusable(Z)V

    .line 655
    new-instance p1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;

    invoke-direct {p1, p4, p3, p2}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;-><init>(ZLandroid/app/Dialog;Ljava/lang/Runnable;)V

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 656
    new-instance p1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda12;

    invoke-direct {p1, v0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda12;-><init>(Landroid/graphics/drawable/GradientDrawable;)V

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    return-object v1
.end method

.method private static cecTypes(Ljava/lang/String;)Ljava/util/List;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    :try_start_0
    const-string v0, "android.os.SystemProperties"

    .line 1692
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "get"

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Ljava/lang/String;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 1693
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    aput-object p0, v1, v5

    const/4 p0, 0x0

    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 1692
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    .line 1693
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    .line 1694
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_36

    const-string v0, "\\s*,\\s*"

    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0
    :try_end_35
    .catchall {:try_start_0 .. :try_end_35} :catchall_36

    return-object p0

    .line 1696
    :catchall_36
    :cond_36
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static channel(IIIF)I
    .registers 4

    ushr-int/2addr p0, p2

    and-int/lit16 p0, p0, 0xff

    ushr-int/2addr p1, p2

    and-int/lit16 p1, p1, 0xff

    int-to-float p2, p0

    sub-int/2addr p1, p0

    int-to-float p0, p1

    mul-float p0, p0, p3

    add-float/2addr p2, p0

    .line 987
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private clock(Ljava/lang/String;Ljava/lang/String;IILandroid/graphics/Typeface;)Landroid/widget/TextClock;
    .registers 7

    .line 1779
    new-instance v0, Landroid/widget/TextClock;

    invoke-direct {v0, p0}, Landroid/widget/TextClock;-><init>(Landroid/content/Context;)V

    .line 1780
    invoke-virtual {v0, p1}, Landroid/widget/TextClock;->setFormat12Hour(Ljava/lang/CharSequence;)V

    .line 1781
    invoke-virtual {v0, p2}, Landroid/widget/TextClock;->setFormat24Hour(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    int-to-float p2, p3

    .line 1782
    invoke-virtual {v0, p1, p2}, Landroid/widget/TextClock;->setTextSize(IF)V

    .line 1783
    invoke-virtual {v0, p4}, Landroid/widget/TextClock;->setTextColor(I)V

    .line 1784
    invoke-virtual {v0, p5}, Landroid/widget/TextClock;->setTypeface(Landroid/graphics/Typeface;)V

    return-object v0
.end method

.method private countsAsInput(Landroid/media/tv/TvInputInfo;)Z
    .registers 5

    .line 1664
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->prefs()Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "fakeinputs"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "1"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b

    .line 1665
    invoke-virtual {p1}, Landroid/media/tv/TvInputInfo;->getType()I

    move-result v0

    const/16 v1, 0x3ef

    if-ne v0, v1, :cond_29

    :cond_1b
    invoke-virtual {p1}, Landroid/media/tv/TvInputInfo;->getParentId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_29

    invoke-virtual {p1, p0}, Landroid/media/tv/TvInputInfo;->isHidden(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_29

    const/4 p1, 0x1

    goto :goto_2a

    :cond_29
    const/4 p1, 0x0

    :goto_2a
    return p1
.end method

.method private customWallpaper()Landroid/graphics/drawable/Drawable;
    .registers 22

    const/4 v0, 0x0

    move-object/from16 v1, p0

    .line 456
    :try_start_3
    invoke-virtual {v1, v0}, Lcom/ansub/tvhome/MainActivity;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object v2

    if-nez v2, :cond_a

    return-object v0

    .line 458
    :cond_a
    new-instance v3, Ljava/io/File;

    const-string v4, "wallpaper.jpg"

    invoke-direct {v3, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 459
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_18

    return-object v0

    .line 460
    :cond_18
    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v4

    iget v4, v4, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 461
    new-instance v5, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v5}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    const/4 v6, 0x1

    .line 462
    iput-boolean v6, v5, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 463
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v5}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 465
    :goto_3b
    iget v7, v5, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    mul-int/lit8 v8, v6, 0x2

    div-int/2addr v7, v8

    if-lt v7, v2, :cond_49

    iget v7, v5, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    div-int/2addr v7, v8

    if-lt v7, v4, :cond_49

    move v6, v8

    goto :goto_3b

    :cond_49
    const/4 v7, 0x0

    .line 466
    iput-boolean v7, v5, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 467
    iput v6, v5, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 468
    sget-object v6, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    iput-object v6, v5, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 469
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v5}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v3

    if-nez v3, :cond_5d

    return-object v0

    .line 471
    :cond_5d
    sget-object v5, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    invoke-static {v2, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v5

    .line 472
    new-instance v12, Landroid/graphics/Canvas;

    invoke-direct {v12, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    int-to-float v9, v2

    .line 473
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    int-to-float v2, v2

    div-float v2, v9, v2

    int-to-float v10, v4

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    int-to-float v4, v4

    div-float v4, v10, v4

    invoke-static {v2, v4}, Ljava/lang/Math;->max(FF)F

    move-result v2

    .line 474
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    int-to-float v4, v4

    mul-float v4, v4, v2

    sub-float v4, v9, v4

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v4, v6

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v7

    int-to-float v7, v7

    mul-float v7, v7, v2

    sub-float v7, v10, v7

    div-float/2addr v7, v6

    invoke-virtual {v12, v4, v7}, Landroid/graphics/Canvas;->translate(FF)V

    .line 475
    invoke-virtual {v12, v2, v2}, Landroid/graphics/Canvas;->scale(FF)V

    const/4 v2, 0x0

    .line 476
    invoke-virtual {v12, v3, v2, v2, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 477
    invoke-virtual {v12, v0}, Landroid/graphics/Canvas;->setMatrix(Landroid/graphics/Matrix;)V

    .line 478
    new-instance v11, Landroid/graphics/Paint;

    invoke-direct {v11}, Landroid/graphics/Paint;-><init>()V

    .line 479
    new-instance v2, Landroid/graphics/LinearGradient;

    const/4 v14, 0x0

    const/high16 v4, 0x3f000000    # 0.5f

    mul-float v8, v10, v4

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/high16 v19, -0x23000000

    sget-object v20, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object v13, v2

    move v15, v8

    move/from16 v17, v10

    invoke-direct/range {v13 .. v20}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    invoke-virtual {v11, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    const/4 v7, 0x0

    move-object v6, v12

    .line 481
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    const/high16 v2, 0x33000000

    .line 482
    invoke-virtual {v12, v2}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 483
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 484
    new-instance v2, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-direct {v2, v3, v5}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V
    :try_end_d3
    .catchall {:try_start_3 .. :try_end_d3} :catchall_d4

    return-object v2

    :catchall_d4
    return-object v0
.end method

.method private dropdown(Landroid/view/View;[Ljava/lang/String;Lcom/ansub/tvhome/MainActivity$Pick;)V
    .registers 20

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    .line 1297
    new-instance v2, Landroid/app/Dialog;

    const v3, 0x1030228

    invoke-direct {v2, v0, v3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 1298
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v4, 0x1

    .line 1299
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0xa

    .line 1300
    invoke-direct {v0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    const/16 v6, 0x40

    invoke-direct {v0, v6}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v7

    .line 1301
    invoke-virtual {v3, v5, v5, v5, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 1302
    new-instance v8, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v8}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v9, 0x20

    .line 1303
    invoke-direct {v0, v9}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v9

    int-to-float v9, v9

    invoke-virtual {v8, v9}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v9, -0xdce2e1

    .line 1304
    invoke-virtual {v8, v9}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/4 v9, 0x2

    .line 1305
    invoke-direct {v0, v9}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v10

    invoke-static {v4, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    const v11, 0x17ffffff

    invoke-virtual {v8, v10, v11}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 1306
    invoke-virtual {v3, v8}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    .line 1308
    :goto_4e
    array-length v12, v1

    const/16 v13, 0x10

    if-ge v11, v12, :cond_d5

    const/16 v12, 0x1a

    .line 1310
    invoke-direct {v0, v12}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v12

    const v14, -0x26000001

    sget-object v15, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    invoke-direct {v0, v12, v14, v15}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v12

    .line 1311
    aget-object v14, v1, v11

    invoke-static {v14}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v12, v14}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1312
    invoke-virtual {v12, v4}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 1313
    invoke-virtual {v12, v13}, Landroid/widget/TextView;->setGravity(I)V

    const/16 v13, 0x16

    .line 1314
    invoke-direct {v0, v13}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v14

    invoke-direct {v0, v13}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v15

    invoke-virtual {v12, v14, v10, v15, v10}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 1315
    invoke-virtual {v12}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v14

    invoke-virtual {v12}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v15

    invoke-interface {v15}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v14, v15}, Landroid/text/TextPaint;->measureText(Ljava/lang/String;)F

    move-result v14

    invoke-direct {v0, v13}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v13

    mul-int/lit8 v13, v13, 0x2

    int-to-float v13, v13

    add-float/2addr v14, v13

    mul-int/lit8 v13, v5, 0x2

    int-to-float v13, v13

    add-float/2addr v14, v13

    invoke-static {v8, v14}, Ljava/lang/Math;->max(FF)F

    move-result v8

    .line 1316
    new-instance v13, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v13}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    rsub-int/lit8 v14, v5, 0x20

    .line 1317
    invoke-direct {v0, v14}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v14

    int-to-float v14, v14

    invoke-virtual {v13, v14}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 1318
    invoke-virtual {v13, v10}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 1319
    invoke-virtual {v12, v13}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 1320
    invoke-virtual {v12, v4}, Landroid/widget/TextView;->setFocusable(Z)V

    .line 1321
    new-instance v14, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;

    invoke-direct {v14, v0, v12, v13, v5}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;-><init>(Lcom/ansub/tvhome/MainActivity;Landroid/widget/TextView;Landroid/graphics/drawable/GradientDrawable;I)V

    invoke-virtual {v12, v14}, Landroid/widget/TextView;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 1325
    new-instance v13, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda9;

    move-object/from16 v14, p3

    invoke-direct {v13, v2, v14, v11}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda9;-><init>(Landroid/app/Dialog;Lcom/ansub/tvhome/MainActivity$Pick;I)V

    invoke-virtual {v12, v13}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1329
    new-instance v13, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, -0x1

    invoke-direct {v13, v15, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v12, v13}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    add-int/lit8 v11, v11, 0x1

    goto/16 :goto_4e

    .line 1331
    :cond_d5
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    new-array v3, v9, [I

    move-object/from16 v11, p1

    .line 1335
    invoke-virtual {v11, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v12, v3, v4

    .line 1336
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getHeight()I

    move-result v14

    int-to-float v14, v14

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getScaleY()F

    move-result v15

    mul-float v14, v14, v15

    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    move-result v14

    add-int/2addr v12, v14

    .line 1337
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getWidth()I

    move-result v14

    int-to-float v14, v14

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getScaleX()F

    move-result v11

    mul-float v14, v14, v11

    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    move-result v11

    const/16 v14, 0x140

    invoke-direct {v0, v14}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v14

    invoke-static {v11, v14}, Ljava/lang/Math;->max(II)I

    move-result v11

    float-to-double v14, v8

    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v14

    double-to-int v8, v14

    invoke-static {v11, v8}, Ljava/lang/Math;->max(II)I

    move-result v8

    .line 1338
    array-length v1, v1

    mul-int v1, v1, v7

    mul-int/lit8 v5, v5, 0x2

    add-int/2addr v1, v5

    .line 1339
    invoke-direct {v0, v6}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    add-int/2addr v12, v5

    add-int v5, v12, v1

    .line 1340
    invoke-virtual/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v6

    iget v6, v6, Landroid/util/DisplayMetrics;->heightPixels:I

    const/16 v7, 0x18

    invoke-direct {v0, v7}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v7

    sub-int/2addr v6, v7

    if-le v5, v6, :cond_13d

    aget v4, v3, v4

    sub-int/2addr v4, v1

    invoke-direct {v0, v13}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    sub-int v12, v4, v5

    .line 1341
    :cond_13d
    invoke-virtual {v2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v4

    .line 1342
    new-instance v5, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v5, v10}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v4, v5}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1343
    invoke-virtual {v4, v9}, Landroid/view/Window;->clearFlags(I)V

    const v5, 0x800033

    .line 1344
    invoke-virtual {v4, v5}, Landroid/view/Window;->setGravity(I)V

    .line 1345
    invoke-virtual {v4}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v5

    aget v3, v3, v10

    .line 1346
    iput v3, v5, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 1347
    iput v12, v5, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 1348
    iput v8, v5, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 1349
    iput v1, v5, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 1350
    invoke-virtual {v4, v5}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 1351
    invoke-virtual {v2}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method private fit(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/drawable/Drawable;
    .registers 9

    .line 1761
    :try_start_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p2, p3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 1762
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v2

    if-lez v1, :cond_12

    if-gtz v2, :cond_14

    :cond_12
    move v1, p2

    move v2, p3

    :cond_14
    int-to-float v3, p2

    int-to-float v1, v1

    div-float/2addr v3, v1

    int-to-float v4, p3

    int-to-float v2, v2

    div-float/2addr v4, v2

    .line 1764
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    move-result v3

    mul-float v1, v1, v3

    .line 1765
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    mul-float v2, v2, v3

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    sub-int/2addr p2, v1

    .line 1766
    div-int/lit8 v3, p2, 0x2

    sub-int/2addr p3, v2

    div-int/lit8 v4, p3, 0x2

    div-int/lit8 p2, p2, 0x2

    add-int/2addr p2, v1

    div-int/lit8 p3, p3, 0x2

    add-int/2addr p3, v2

    invoke-virtual {p1, v3, v4, p2, p3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 1767
    new-instance p2, Landroid/graphics/Canvas;

    invoke-direct {p2, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 1768
    new-instance p2, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-direct {p2, p3, v0}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V
    :try_end_4a
    .catchall {:try_start_0 .. :try_end_4a} :catchall_4b

    return-object p2

    :catchall_4b
    return-object p1
.end method

.method private freeMemory()I
    .registers 7

    const-string v0, "activity"

    .line 620
    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    .line 622
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->getInstalledApplications(I)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_15
    :goto_15
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_47

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/pm/ApplicationInfo;

    .line 623
    iget v4, v3, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 v4, v4, 0x1

    if-eqz v4, :cond_28

    goto :goto_15

    .line 624
    :cond_28
    iget-object v4, v3, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_15

    sget-object v4, Lcom/ansub/tvhome/MainActivity;->KEEP_RUNNING:Ljava/util/List;

    iget-object v5, v3, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-interface {v4, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3f

    goto :goto_15

    .line 625
    :cond_3f
    iget-object v3, v3, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v0, v3}, Landroid/app/ActivityManager;->killBackgroundProcesses(Ljava/lang/String;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_15

    :cond_47
    return v2
.end method

.method private static fromFile(Ljava/lang/String;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;
    .registers 3

    .line 1753
    :try_start_0
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-static {p0}, Landroid/graphics/Typeface;->createFromFile(Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object p1
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_f} :catch_f

    :catch_f
    :cond_f
    return-object p1
.end method

.method private static glow(II)I
    .registers 7

    ushr-int/lit8 v0, p0, 0x18

    mul-int/lit8 v0, v0, 0x3

    int-to-float v0, v0

    const/high16 v1, 0x437f0000    # 255.0f

    div-float/2addr v0, v1

    const/high16 v1, 0x3f800000    # 1.0f

    .line 521
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    .line 522
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    move-result v1

    int-to-float v1, v1

    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    move-result v2

    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    move-result v3

    sub-int/2addr v2, v3

    int-to-float v2, v2

    mul-float v2, v2, v0

    add-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    .line 523
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    move-result v2

    int-to-float v2, v2

    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    move-result v3

    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    move-result v4

    sub-int/2addr v3, v4

    int-to-float v3, v3

    mul-float v3, v3, v0

    add-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    .line 524
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    move-result v3

    int-to-float v3, v3

    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    move-result p0

    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    move-result p1

    sub-int/2addr p0, p1

    int-to-float p0, p0

    mul-float p0, p0, v0

    add-float/2addr v3, p0

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result p0

    .line 525
    invoke-static {v1, v2, p0}, Landroid/graphics/Color;->rgb(III)I

    move-result p0

    return p0
.end method

.method private go(Ljava/lang/String;Z)V
    .registers 6

    const/high16 v0, 0x10000000

    .line 632
    :try_start_2
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_e} :catch_f

    return-void

    :catch_f
    if-eqz p2, :cond_2a

    .line 634
    :try_start_11
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    sget-object p2, Lcom/ansub/tvhome/MainActivity;->TV_DISPLAY_SOUND:[Ljava/lang/String;

    const/4 v1, 0x0

    aget-object v1, p2, v1

    const/4 v2, 0x1

    aget-object p2, p2, v2

    invoke-virtual {p1, v1, p2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    .line 635
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object p1

    .line 634
    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V

    goto :goto_38

    .line 636
    :cond_2a
    new-instance p1, Landroid/content/Intent;

    const-string p2, "android.settings.SETTINGS"

    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_38
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_38} :catch_38

    :catch_38
    :goto_38
    return-void
.end method

.method private gridX(I)I
    .registers 5

    const/16 v0, 0x60

    .line 1587
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v0

    rem-int/lit8 p1, p1, 0x6

    iget v1, p0, Lcom/ansub/tvhome/MainActivity;->tileW:I

    const/16 v2, 0x24

    invoke-direct {p0, v2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    add-int/2addr v1, v2

    mul-int p1, p1, v1

    add-int/2addr v0, p1

    return v0
.end method

.method private gridY(I)I
    .registers 4

    .line 1591
    iget v0, p0, Lcom/ansub/tvhome/MainActivity;->gridTop:I

    div-int/lit8 p1, p1, 0x6

    const/16 v1, 0xe0

    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    mul-int p1, p1, v1

    add-int/2addr v0, p1

    return v0
.end method

.method private hdmiInputs()Ljava/util/List;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/media/tv/TvInputInfo;",
            ">;"
        }
    .end annotation

    .line 1655
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1656
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->hiddenInputs()Ljava/util/Set;

    move-result-object v1

    .line 1657
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->allInputs()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_11
    :goto_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/media/tv/TvInputInfo;

    invoke-virtual {v3}, Landroid/media/tv/TvInputInfo;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_11

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_11

    .line 1658
    :cond_2b
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x4

    if-le v1, v2, :cond_37

    const/4 v1, 0x0

    invoke-interface {v0, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    :cond_37
    return-object v0
.end method

.method private hiddenInputs()Ljava/util/Set;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1533
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 1534
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->prefs()Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "hiddeninputs"

    const-string v3, ""

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\n"

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    :goto_19
    if-ge v3, v2, :cond_29

    aget-object v4, v1, v3

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_26

    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_26
    add-int/lit8 v3, v3, 0x1

    goto :goto_19

    :cond_29
    return-object v0
.end method

.method private hideInput(Ljava/lang/String;)V
    .registers 3

    .line 1474
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->hiddenInputs()Ljava/util/Set;

    move-result-object v0

    .line 1475
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1476
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->saveHiddenInputs(Ljava/util/Set;)V

    const-string p1, "add"

    .line 1477
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    .line 1478
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    return-void
.end method

.method private inputById(Ljava/lang/String;)Landroid/media/tv/TvInputInfo;
    .registers 5

    .line 1700
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->allInputs()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/tv/TvInputInfo;

    invoke-virtual {v1}, Landroid/media/tv/TvInputInfo;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    return-object v1

    :cond_1f
    const/4 p1, 0x0

    return-object p1
.end method

.method private inputLabel(Landroid/media/tv/TvInputInfo;)Ljava/lang/String;
    .registers 4

    .line 1707
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->inputNames()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Landroid/media/tv/TvInputInfo;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_15

    .line 1708
    invoke-static {v0}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_19

    :cond_15
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->tvInputLabel(Landroid/media/tv/TvInputInfo;)Ljava/lang/String;

    move-result-object p1

    :goto_19
    return-object p1
.end method

.method private static inputLabelOrNull(Ljava/lang/CharSequence;)Ljava/lang/String;
    .registers 4

    const/4 v0, 0x0

    if-eqz p0, :cond_2c

    .line 1719
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-nez v1, :cond_a

    goto :goto_2c

    .line 1720
    :cond_a
    invoke-interface {p0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/ansub/tvhome/MainActivity;->withoutDeviceType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "Philips"

    .line 1722
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 1721
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2b

    .line 1722
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2c

    const-string v1, "null"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2b

    goto :goto_2c

    :cond_2b
    move-object v0, p0

    :cond_2c
    :goto_2c
    return-object v0
.end method

.method private inputNames()Ljava/util/Map;
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1507
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 1508
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->prefs()Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "inputnames"

    const-string v3, ""

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\n"

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_1a
    if-ge v4, v2, :cond_36

    aget-object v5, v1, v4

    const/16 v6, 0x3d

    .line 1509
    invoke-virtual {v5, v6}, Ljava/lang/String;->indexOf(I)I

    move-result v6

    if-lez v6, :cond_33

    .line 1510
    invoke-virtual {v5, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v7

    add-int/lit8 v6, v6, 0x1

    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_33
    add-int/lit8 v4, v4, 0x1

    goto :goto_1a

    :cond_36
    return-object v0
.end method

.method static isBox(Landroid/content/Context;)Z
    .registers 4

    const-string v0, "tv_input"

    .line 1683
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/media/tv/TvInputManager;

    const/4 v0, 0x0

    if-eqz p0, :cond_26

    .line 1684
    invoke-virtual {p0}, Landroid/media/tv/TvInputManager;->getTvInputList()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_13
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_26

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/tv/TvInputInfo;

    invoke-virtual {v1}, Landroid/media/tv/TvInputInfo;->isPassthroughInput()Z

    move-result v1

    if-eqz v1, :cond_13

    return v0

    :cond_26
    const-string p0, "ro.hdmi.device_type"

    .line 1685
    invoke-static {p0}, Lcom/ansub/tvhome/MainActivity;->cecTypes(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    const-string v1, "ro.hdmi.cec_device_types"

    invoke-static {v1}, Lcom/ansub/tvhome/MainActivity;->cecTypes(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    const-string v2, "0"

    .line 1686
    invoke-interface {p0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_54

    const-string v2, "tv"

    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_43

    goto :goto_54

    :cond_43
    const-string v2, "4"

    .line 1687
    invoke-interface {p0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_53

    const-string p0, "playback_device"

    invoke-interface {v1, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_54

    :cond_53
    const/4 v0, 0x1

    :cond_54
    :goto_54
    return v0
.end method

.method private static isInput(Ljava/lang/String;)Z
    .registers 2

    const/16 v0, 0x2f

    .line 1649
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    move-result p0

    if-lez p0, :cond_a

    const/4 p0, 0x1

    goto :goto_b

    :cond_a
    const/4 p0, 0x0

    :goto_b
    return p0
.end method

.method private labelOf(Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 1575
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const/4 v1, 0x0

    .line 1576
    :try_start_5
    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p1
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_11} :catch_11

    :catch_11
    return-object p1
.end method

.method static synthetic lambda$addTile$14(Landroid/widget/TextView;)V
    .registers 2

    const/4 v0, 0x4

    .line 890
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method

.method static synthetic lambda$allInputs$42(Landroid/media/tv/TvInputInfo;Landroid/media/tv/TvInputInfo;)I
    .registers 2

    .line 1674
    invoke-virtual {p0}, Landroid/media/tv/TvInputInfo;->getId()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1}, Landroid/media/tv/TvInputInfo;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method static synthetic lambda$buildPill$6(Landroid/graphics/drawable/GradientDrawable;Landroid/view/View;Z)V
    .registers 5

    if-eqz p2, :cond_6

    const v0, 0x55ffffff    # 3.518437E13f

    goto :goto_9

    :cond_6
    const v0, 0x2affffff

    .line 605
    :goto_9
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 606
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const p1, 0x3f8a3d71    # 1.08f

    const/high16 v0, 0x3f800000    # 1.0f

    if-eqz p2, :cond_1b

    const v1, 0x3f8a3d71    # 1.08f

    goto :goto_1d

    :cond_1b
    const/high16 v1, 0x3f800000    # 1.0f

    :goto_1d
    invoke-virtual {p0, v1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    if-eqz p2, :cond_24

    goto :goto_26

    :cond_24
    const/high16 p1, 0x3f800000    # 1.0f

    :goto_26
    invoke-virtual {p0, p1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const-wide/16 p1, 0xf0

    invoke-virtual {p0, p1, p2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void
.end method

.method static synthetic lambda$ccTile$7(ZLandroid/app/Dialog;Ljava/lang/Runnable;Landroid/view/View;)V
    .registers 4

    if-eqz p0, :cond_5

    .line 655
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    :cond_5
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method static synthetic lambda$ccTile$8(Landroid/graphics/drawable/GradientDrawable;Landroid/view/View;Z)V
    .registers 5

    if-eqz p2, :cond_6

    const v0, 0x66ffffff

    goto :goto_9

    :cond_6
    const v0, 0x26ffffff

    .line 657
    :goto_9
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 658
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const p1, 0x3f866666    # 1.05f

    const/high16 v0, 0x3f800000    # 1.0f

    if-eqz p2, :cond_1b

    const v1, 0x3f866666    # 1.05f

    goto :goto_1d

    :cond_1b
    const/high16 v1, 0x3f800000    # 1.0f

    :goto_1d
    invoke-virtual {p0, v1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    if-eqz p2, :cond_24

    goto :goto_26

    :cond_24
    const/high16 p1, 0x3f800000    # 1.0f

    :goto_26
    invoke-virtual {p0, p1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const-wide/16 p1, 0xf0

    invoke-virtual {p0, p1, p2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void
.end method

.method static synthetic lambda$dropdown$28(Landroid/app/Dialog;Lcom/ansub/tvhome/MainActivity$Pick;ILandroid/view/View;)V
    .registers 4

    .line 1326
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 1327
    invoke-interface {p1, p2}, Lcom/ansub/tvhome/MainActivity$Pick;->at(I)V

    return-void
.end method

.method static synthetic lambda$moveKey$41(Landroid/view/View;)V
    .registers 5

    .line 1629
    new-instance v0, Landroid/graphics/Rect;

    .line 1630
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    const/4 v3, 0x0

    invoke-direct {v0, v3, v3, v1, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 1629
    invoke-virtual {p0, v0}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    return-void
.end method

.method static synthetic lambda$panel$25(Landroid/app/Dialog;Lcom/ansub/tvhome/MainActivity$Pick;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .registers 7

    .line 1268
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 1269
    invoke-interface {p1, p4}, Lcom/ansub/tvhome/MainActivity$Pick;->at(I)V

    return-void
.end method

.method static synthetic lambda$panel$26(Lcom/ansub/tvhome/MainActivity$Pick;ILandroid/content/DialogInterface;)V
    .registers 3

    .line 1279
    invoke-interface {p0, p1}, Lcom/ansub/tvhome/MainActivity$Pick;->at(I)V

    return-void
.end method

.method static synthetic lambda$showAddMenu$38(I)V
    .registers 1

    return-void
.end method

.method static synthetic lambda$showInputNameEditor$33(Ljava/lang/Runnable;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .registers 4

    const/4 p1, 0x6

    if-ne p2, p1, :cond_8

    .line 1444
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    const/4 p0, 0x1

    return p0

    :cond_8
    const/4 p0, 0x0

    return p0
.end method

.method static synthetic lambda$showInputNameEditor$34(Ljava/lang/Runnable;Landroid/view/View;)V
    .registers 2

    .line 1459
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method static synthetic lambda$showInputNameEditor$35(Landroid/app/AlertDialog;Landroid/widget/EditText;Ljava/lang/String;)V
    .registers 3

    .line 1467
    invoke-virtual {p0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result p0

    if-eqz p0, :cond_1d

    invoke-virtual {p1}, Landroid/widget/EditText;->hasFocus()Z

    move-result p0

    if-eqz p0, :cond_1d

    .line 1468
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1d

    invoke-virtual {p1}, Landroid/widget/EditText;->selectAll()V

    :cond_1d
    return-void
.end method

.method static synthetic lambda$tween$21(IILandroid/graphics/drawable/GradientDrawable;IILandroid/animation/ValueAnimator;)V
    .registers 6

    .line 969
    invoke-virtual {p5}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ljava/lang/Float;

    invoke-virtual {p5}, Ljava/lang/Float;->floatValue()F

    move-result p5

    if-eq p0, p1, :cond_13

    .line 970
    invoke-static {p0, p1, p5}, Lcom/ansub/tvhome/MainActivity;->blend(IIF)I

    move-result p0

    invoke-virtual {p2, p0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    :cond_13
    if-eq p3, p4, :cond_1e

    int-to-float p0, p3

    sub-int/2addr p4, p3

    int-to-float p1, p4

    mul-float p1, p1, p5

    add-float/2addr p0, p1

    .line 971
    invoke-virtual {p2, p0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    :cond_1e
    return-void
.end method

.method private static launchIntent(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/Intent;
    .registers 3

    .line 1741
    invoke-virtual {p0, p1}, Landroid/content/pm/PackageManager;->getLeanbackLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_7

    goto :goto_b

    .line 1742
    :cond_7
    invoke-virtual {p0, p1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    :goto_b
    return-object v0
.end method

.method private lift(Landroid/view/View;Landroid/graphics/drawable/GradientDrawable;ZIIII)V
    .registers 12

    .line 948
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 949
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const v1, 0x3f8f5c29    # 1.12f

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz p3, :cond_16

    const v3, 0x3f8f5c29    # 1.12f

    goto :goto_18

    :cond_16
    const/high16 v3, 0x3f800000    # 1.0f

    :goto_18
    invoke-virtual {v0, v3}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    if-eqz p3, :cond_1f

    goto :goto_21

    :cond_1f
    const/high16 v1, 0x3f800000    # 1.0f

    :goto_21
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    if-eqz p3, :cond_2f

    const/16 v1, 0x28

    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    int-to-float v1, v1

    goto :goto_30

    :cond_2f
    const/4 v1, 0x0

    :goto_30
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->translationZ(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0x12c

    .line 950
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    sget-object v1, Lcom/ansub/tvhome/MainActivity;->SPRING:Landroid/view/animation/Interpolator;

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->withLayer()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 951
    invoke-direct/range {p0 .. p7}, Lcom/ansub/tvhome/MainActivity;->tween(Landroid/view/View;Landroid/graphics/drawable/GradientDrawable;ZIIII)V

    return-void
.end method

.method private static loadFonts()V
    .registers 3

    .line 1747
    sget-object v0, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    if-eqz v0, :cond_5

    return-void

    :cond_5
    const-string v0, "sans-serif"

    const/4 v1, 0x0

    .line 1748
    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    const-string v2, "/system/fonts/MILanPro_Normal.ttf"

    invoke-static {v2, v0}, Lcom/ansub/tvhome/MainActivity;->fromFile(Ljava/lang/String;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    const-string v0, "sans-serif-medium"

    .line 1749
    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    const-string v1, "/system/fonts/MILanPro_SemiBold.ttf"

    invoke-static {v1, v0}, Lcom/ansub/tvhome/MainActivity;->fromFile(Ljava/lang/String;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/MainActivity;->semibold:Landroid/graphics/Typeface;

    return-void
.end method

.method private memLine()Ljava/lang/String;
    .registers 6

    const-string v0, "activity"

    .line 613
    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    .line 614
    new-instance v1, Landroid/app/ActivityManager$MemoryInfo;

    invoke-direct {v1}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 615
    invoke-virtual {v0, v1}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 616
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Memory: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v2, v1, Landroid/app/ActivityManager$MemoryInfo;->availMem:J

    const/16 v4, 0x14

    shr-long/2addr v2, v4

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " MB free of "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, v1, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    shr-long/2addr v1, v4

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " MB"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private moveKey(Ljava/lang/String;IZZ)Z
    .registers 9

    const/16 v0, 0x15

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne p2, v0, :cond_8

    const/4 v0, -0x1

    goto :goto_1b

    :cond_8
    const/16 v0, 0x16

    if-ne p2, v0, :cond_e

    const/4 v0, 0x1

    goto :goto_1b

    :cond_e
    const/16 v0, 0x13

    if-ne p2, v0, :cond_14

    const/4 v0, -0x6

    goto :goto_1b

    :cond_14
    const/16 v0, 0x14

    if-ne p2, v0, :cond_1a

    const/4 v0, 0x6

    goto :goto_1b

    :cond_1a
    const/4 v0, 0x0

    :goto_1b
    if-eqz v0, :cond_7c

    .line 1616
    iget-object p2, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p2, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result p2

    add-int/2addr v0, p2

    if-eqz p4, :cond_7b

    if-ltz v0, :cond_7b

    .line 1617
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p3

    if-ge v0, p3, :cond_7b

    .line 1619
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p3, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    invoke-interface {p3, v0, p4}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 1620
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result p3

    :goto_3f
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p4

    if-gt p3, p4, :cond_6f

    .line 1621
    iget-object p4, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    invoke-direct {p0, p4}, Lcom/ansub/tvhome/MainActivity;->tile(Ljava/lang/String;)Landroid/view/View;

    move-result-object p4

    invoke-virtual {p4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p4

    check-cast p4, Landroid/view/View;

    .line 1622
    invoke-virtual {p4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 1623
    invoke-direct {p0, p3}, Lcom/ansub/tvhome/MainActivity;->gridX(I)I

    move-result v3

    iput v3, v1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 1624
    invoke-direct {p0, p3}, Lcom/ansub/tvhome/MainActivity;->gridY(I)I

    move-result v3

    iput v3, v1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 1625
    invoke-virtual {p4, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    add-int/lit8 p3, p3, 0x1

    goto :goto_3f

    .line 1628
    :cond_6f
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->tile(Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    .line 1629
    new-instance p2, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda30;

    invoke-direct {p2, p1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda30;-><init>(Landroid/view/View;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_7b
    return v2

    :cond_7c
    if-nez p3, :cond_87

    const/4 p3, 0x4

    if-eq p2, p3, :cond_87

    const/16 p3, 0x52

    if-ne p2, p3, :cond_86

    goto :goto_87

    :cond_86
    return v2

    :cond_87
    :goto_87
    if-nez p4, :cond_a4

    const/4 p2, 0x0

    .line 1636
    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity;->movingKey:Ljava/lang/String;

    .line 1637
    iput-boolean v1, p0, Lcom/ansub/tvhome/MainActivity;->longPressed:Z

    .line 1638
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->tile(Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout;

    invoke-virtual {p1, p2}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 1639
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity;->moveHint:Landroid/widget/TextView;

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 1640
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->saveRow()V

    .line 1641
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->refreshApps()V

    :cond_a4
    return v2
.end method

.method private networkState()I
    .registers 8

    const-string v0, "connectivity"

    .line 1098
    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/net/ConnectivityManager;

    const/4 v1, 0x0

    if-nez v0, :cond_c

    return v1

    .line 1102
    :cond_c
    :try_start_c
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x17

    const/4 v4, 0x4

    const/high16 v5, -0x80000000

    const/4 v6, 0x1

    if-lt v2, v3, :cond_33

    .line 1103
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v0

    if-nez v0, :cond_21

    return v1

    .line 1105
    :cond_21
    invoke-virtual {v0, v6}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v2

    if-nez v2, :cond_28

    return v4

    .line 1106
    :cond_28
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_47

    invoke-virtual {v0}, Landroid/net/NetworkCapabilities;->getSignalStrength()I

    move-result v0

    goto :goto_49

    .line 1108
    :cond_33
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object v0

    if-eqz v0, :cond_6e

    .line 1109
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result v2

    if-nez v2, :cond_40

    goto :goto_6e

    .line 1110
    :cond_40
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->getType()I

    move-result v0

    if-eq v0, v6, :cond_47

    return v4

    :cond_47
    const/high16 v0, -0x80000000

    :goto_49
    if-ne v0, v5, :cond_67

    .line 1113
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "wifi"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/wifi/WifiManager;

    if-eqz v2, :cond_67

    .line 1114
    invoke-virtual {v2}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v3

    if-eqz v3, :cond_67

    invoke-virtual {v2}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v0

    :cond_67
    const/4 v2, 0x3

    .line 1116
    invoke-static {v0, v2}, Landroid/net/wifi/WifiManager;->calculateSignalLevel(II)I

    move-result v0
    :try_end_6c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_6c} :catch_6e

    add-int/2addr v0, v6

    return v0

    :catch_6e
    :cond_6e
    :goto_6e
    return v1
.end method

.method private open(Ljava/lang/String;)V
    .registers 4

    const-string v0, "add"

    .line 1019
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    const/4 p1, -0x1

    .line 1020
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->showAddMenu(I)V

    return-void

    :cond_d
    const-string v0, "settings"

    .line 1022
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_41

    .line 1025
    new-instance p1, Ljava/util/ArrayList;

    sget-object v1, Lcom/ansub/tvhome/MainActivity;->SETTINGS_ITEMS:[Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 1026
    invoke-static {p0}, Lcom/ansub/tvhome/MainActivity;->isBox(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_2b

    const-string v1, "Brightness"

    invoke-interface {p1, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    :cond_2b
    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/String;

    .line 1027
    invoke-interface {p1, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    .line 1028
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->tile(Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    new-instance v1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda3;

    invoke-direct {v1, p0, p1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda3;-><init>(Lcom/ansub/tvhome/MainActivity;[Ljava/lang/String;)V

    invoke-direct {p0, v0, p1, v1}, Lcom/ansub/tvhome/MainActivity;->dropdown(Landroid/view/View;[Ljava/lang/String;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void

    .line 1034
    :cond_41
    invoke-static {p1}, Lcom/ansub/tvhome/MainActivity;->isInput(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4b

    .line 1035
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->openInput(Ljava/lang/String;)V

    return-void

    :cond_4b
    const-string v0, "network"

    .line 1037
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_57

    .line 1038
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->openNetworkSettings()V

    return-void

    :cond_57
    const-string v0, "quick:"

    .line 1040
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_68

    const/4 v0, 0x6

    .line 1041
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->openQuick(Ljava/lang/String;)Z

    return-void

    .line 1044
    :cond_68
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ansub/tvhome/MainActivity;->launchIntent(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    if-nez p1, :cond_73

    return-void

    :cond_73
    const/high16 v0, 0x10000000

    .line 1047
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 1048
    :try_start_78
    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_7b
    .catch Ljava/lang/Exception; {:try_start_78 .. :try_end_7b} :catch_7b

    :catch_7b
    return-void
.end method

.method private openBrightness()V
    .registers 5

    const-string v0, "picture"

    .line 1194
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->openQuick(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_9

    return-void

    .line 1195
    :cond_9
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    sget-object v1, Lcom/ansub/tvhome/MainActivity;->TV_DISPLAY_SOUND:[Ljava/lang/String;

    const/4 v2, 0x0

    aget-object v2, v1, v2

    const/4 v3, 0x1

    aget-object v1, v1, v3

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    .line 1196
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    move-result-object v1

    if-eqz v1, :cond_2e

    const/high16 v1, 0x10000000

    .line 1198
    :try_start_26
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_2d
    .catch Ljava/lang/Exception; {:try_start_26 .. :try_end_2d} :catch_2e

    return-void

    .line 1202
    :catch_2e
    :cond_2e
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->openTvSettings()V

    return-void
.end method

.method private openInput(Ljava/lang/String;)V
    .registers 11

    .line 1063
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-static {p1}, Landroid/media/tv/TvContract;->buildChannelUriForPassthroughInput(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 1064
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 1065
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    const/high16 v2, 0x10000

    invoke-virtual {v1, v0, v2}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object v1

    if-eqz v1, :cond_3c

    .line 1066
    iget-object v2, v1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    if-eqz v2, :cond_3c

    iget-object v2, v1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v2, v2, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    const-string v3, "com.google.android.tv.inputplayer"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3c

    .line 1067
    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    iget-object v1, v1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v1, v1, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1068
    :cond_3c
    sget-object v1, Lcom/ansub/tvhome/MainActivity;->LIVE_TV:[[Ljava/lang/String;

    array-length v2, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_41
    if-ge v4, v2, :cond_63

    aget-object v5, v1, v4

    .line 1069
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    aget-object v7, v5, v3

    const/4 v8, 0x1

    aget-object v5, v5, v8

    invoke-virtual {v6, v7, v5}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v5

    .line 1070
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    move-result-object v6

    if-eqz v6, :cond_60

    invoke-interface {p1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_60
    add-int/lit8 v4, v4, 0x1

    goto :goto_41

    .line 1072
    :cond_63
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1073
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_6a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_81

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Intent;

    const/high16 v1, 0x10000000

    .line 1074
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 1076
    :try_start_7b
    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_7e
    .catch Ljava/lang/Exception; {:try_start_7b .. :try_end_7e} :catch_7f

    return-void

    :catch_7f
    nop

    goto :goto_6a

    :cond_81
    return-void
.end method

.method private openNetworkSettings()V
    .registers 5

    const-string v0, "android.settings.WIRELESS_SETTINGS"

    const-string v1, "android.settings.SETTINGS"

    const-string v2, "android.settings.WIFI_SETTINGS"

    .line 1143
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    :goto_b
    const/4 v2, 0x3

    if-ge v1, v2, :cond_22

    aget-object v2, v0, v1

    .line 1146
    :try_start_10
    new-instance v3, Landroid/content/Intent;

    invoke-direct {v3, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v2, 0x10000000

    invoke-virtual {v3, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_1e
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_1e} :catch_1f

    return-void

    :catch_1f
    add-int/lit8 v1, v1, 0x1

    goto :goto_b

    :cond_22
    return-void
.end method

.method private openQuick(Ljava/lang/String;)Z
    .registers 5

    .line 1180
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->quickIntents(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Intent;

    :try_start_14
    const-string v1, "com.tcl.settings.SHOW_WINDOW"

    .line 1182
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_24

    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_2d

    :cond_24
    const/high16 v1, 0x10000000

    .line 1183
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_2d
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_2d} :catch_2f

    :goto_2d
    const/4 p1, 0x1

    return p1

    :catch_2f
    nop

    goto :goto_8

    :cond_31
    const/4 p1, 0x0

    return p1
.end method

.method private openTvSettings()V
    .registers 3

    .line 1206
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_10} :catch_10

    :catch_10
    return-void
.end method

.method private panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Icon;IILcom/ansub/tvhome/MainActivity$Pick;Lcom/ansub/tvhome/MainActivity$Pick;)V
    .registers 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/ansub/tvhome/MainActivity$Icon;",
            "II",
            "Lcom/ansub/tvhome/MainActivity$Pick;",
            "Lcom/ansub/tvhome/MainActivity$Pick;",
            ")V"
        }
    .end annotation

    move-object v6, p0

    move/from16 v7, p5

    move-object/from16 v8, p6

    .line 1223
    new-instance v9, Landroid/app/Dialog;

    const v0, 0x1030228

    invoke-direct {v9, p0, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 1224
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    .line 1225
    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0x30

    .line 1226
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    const/16 v3, 0x5c

    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    invoke-virtual {v10, v2, v3, v4, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/16 v1, 0x28

    .line 1228
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    sget-object v2, Lcom/ansub/tvhome/MainActivity;->semibold:Landroid/graphics/Typeface;

    const/4 v11, -0x1

    invoke-direct {p0, v1, v11, v2}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    move-object/from16 v2, p1

    .line 1229
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1230
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 1231
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    const/16 v0, 0x18

    .line 1232
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v0

    const/4 v12, 0x0

    invoke-virtual {v1, v2, v12, v0, v12}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 1233
    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1235
    new-instance v13, Landroid/widget/ListView;

    invoke-direct {v13, p0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 1236
    invoke-virtual {v13, v0}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 1237
    invoke-virtual {v13, v12}, Landroid/widget/ListView;->setVerticalScrollBarEnabled(Z)V

    const/4 v0, 0x2

    .line 1238
    invoke-virtual {v13, v0}, Landroid/widget/ListView;->setOverScrollMode(I)V

    .line 1239
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v1, 0x20

    .line 1240
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v1, 0x38ffffff

    .line 1241
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 1242
    invoke-virtual {v13, v0}, Landroid/widget/ListView;->setSelector(Landroid/graphics/drawable/Drawable;)V

    .line 1244
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v0

    new-array v4, v0, [Landroid/graphics/drawable/Drawable;

    .line 1245
    new-instance v14, Lcom/ansub/tvhome/MainActivity$5;

    move-object v0, v14

    move-object v1, p0

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move/from16 v5, p4

    invoke-direct/range {v0 .. v5}, Lcom/ansub/tvhome/MainActivity$5;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Icon;[Landroid/graphics/drawable/Drawable;I)V

    invoke-virtual {v13, v14}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 1267
    new-instance v0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda6;

    move-object/from16 v1, p7

    invoke-direct {v0, v9, v1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda6;-><init>(Landroid/app/Dialog;Lcom/ansub/tvhome/MainActivity$Pick;)V

    invoke-virtual {v13, v0}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    if-eqz v8, :cond_b5

    .line 1272
    invoke-virtual {v13, v7}, Landroid/widget/ListView;->setSelection(I)V

    .line 1273
    new-instance v0, Lcom/ansub/tvhome/MainActivity$6;

    invoke-direct {v0, p0, v8}, Lcom/ansub/tvhome/MainActivity$6;-><init>(Lcom/ansub/tvhome/MainActivity;Lcom/ansub/tvhome/MainActivity$Pick;)V

    invoke-virtual {v13, v0}, Landroid/widget/ListView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 1279
    new-instance v0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda7;

    invoke-direct {v0, v8, v7}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda7;-><init>(Lcom/ansub/tvhome/MainActivity$Pick;I)V

    invoke-virtual {v9, v0}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    .line 1281
    :cond_b5
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v11, v12, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/16 v1, 0x24

    .line 1282
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1283
    invoke-virtual {v10, v13, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1285
    invoke-virtual {v9, v10}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 1286
    invoke-virtual {v9}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 1287
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v8, :cond_d6

    const v2, -0xe9eeed

    goto :goto_d9

    :cond_d6
    const v2, -0x8e9eeed

    :goto_d9
    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    const/16 v1, 0x280

    .line 1288
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    invoke-virtual {v0, v1, v11}, Landroid/view/Window;->setLayout(II)V

    const v1, 0x800005

    .line 1289
    invoke-virtual {v0, v1}, Landroid/view/Window;->setGravity(I)V

    if-eqz v8, :cond_f2

    const/4 v1, 0x0

    goto :goto_f4

    :cond_f2
    const/high16 v1, 0x3f000000    # 0.5f

    .line 1290
    :goto_f4
    invoke-virtual {v0, v1}, Landroid/view/Window;->setDimAmount(F)V

    .line 1291
    invoke-virtual {v9}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method private panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Pick;)V
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/ansub/tvhome/MainActivity$Pick;",
            ")V"
        }
    .end annotation

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, -0x1

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v7, p3

    .line 1214
    invoke-direct/range {v0 .. v7}, Lcom/ansub/tvhome/MainActivity;->panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Icon;IILcom/ansub/tvhome/MainActivity$Pick;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void
.end method

.method private prefs()Landroid/content/SharedPreferences;
    .registers 3

    const-string v0, "config"

    const/4 v1, 0x0

    .line 1502
    invoke-virtual {p0, v0, v1}, Lcom/ansub/tvhome/MainActivity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method

.method private px(I)I
    .registers 3

    int-to-float p1, p1

    .line 1775
    iget v0, p0, Lcom/ansub/tvhome/MainActivity;->scale:F

    mul-float p1, p1, v0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1
.end method

.method private quickIntents(Ljava/lang/String;)Ljava/util/List;
    .registers 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation

    .line 1154
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const-string v1, "sound"

    .line 1155
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const-string v3, "picture"

    if-eqz v2, :cond_12

    const-string v2, "SoundPreset"

    goto :goto_1b

    :cond_12
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1a

    move-object v2, v3

    goto :goto_1b

    :cond_1a
    const/4 v2, 0x0

    :goto_1b
    const-string v4, "com.tcl.settings.SHOW_WINDOW"

    const/4 v5, 0x2

    const/4 v6, 0x0

    if-eqz v2, :cond_45

    const-string v7, "com.tcl.settings"

    const-string v8, "com.android.tv.settings"

    .line 1158
    filled-new-array {v7, v8}, [Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    :goto_2a
    if-ge v8, v5, :cond_45

    aget-object v9, v7, v8

    .line 1159
    new-instance v10, Landroid/content/Intent;

    invoke-direct {v10, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v11, "com.tcl.settings.ShowWindowService"

    invoke-virtual {v10, v9, v11}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v9

    const-string v10, "Type"

    .line 1160
    invoke-virtual {v9, v10, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v9

    .line 1159
    invoke-interface {v0, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_2a

    .line 1161
    :cond_45
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v2

    const/4 v7, -0x1

    sparse-switch v2, :sswitch_data_d0

    :goto_50
    const/4 v5, -0x1

    goto :goto_6c

    :sswitch_52
    const-string v1, "bluetooth"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6c

    goto :goto_50

    :sswitch_5b
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_62

    goto :goto_50

    :cond_62
    const/4 v5, 0x1

    goto :goto_6c

    :sswitch_64
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6b

    goto :goto_50

    :cond_6b
    const/4 v5, 0x0

    :cond_6c
    :goto_6c
    packed-switch v5, :pswitch_data_de

    goto :goto_9a

    .line 1163
    :pswitch_70
    new-instance p1, Landroid/content/Intent;

    const-string v1, "android.settings.BLUETOOTH_SETTINGS"

    invoke-direct {p1, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1164
    new-instance p1, Landroid/content/Intent;

    const-string v1, "com.google.android.intent.action.CONNECT_INPUT"

    invoke-direct {p1, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_9a

    .line 1166
    :pswitch_85
    new-instance p1, Landroid/content/Intent;

    const-string v1, "android.settings.SOUND_SETTINGS"

    invoke-direct {p1, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_9a

    .line 1167
    :pswitch_90
    new-instance p1, Landroid/content/Intent;

    const-string v1, "android.settings.DISPLAY_SETTINGS"

    invoke-direct {p1, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1169
    :goto_9a
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    .line 1170
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1171
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a7
    :goto_a7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_ce

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Intent;

    .line 1172
    invoke-virtual {v2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c4

    .line 1173
    invoke-virtual {p1, v2, v6}, Landroid/content/pm/PackageManager;->resolveService(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object v3

    if-eqz v3, :cond_a7

    goto :goto_ca

    :cond_c4
    invoke-virtual {v2, p1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    move-result-object v3

    if-eqz v3, :cond_a7

    :goto_ca
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_a7

    :cond_ce
    return-object v1

    nop

    :sswitch_data_d0
    .sparse-switch
        -0x226fa302 -> :sswitch_64
        0x688c90f -> :sswitch_5b
        0x755ac2ae -> :sswitch_52
    .end sparse-switch

    :pswitch_data_de
    .packed-switch 0x0
        :pswitch_90
        :pswitch_85
        :pswitch_70
    .end packed-switch
.end method

.method private quickList()Ljava/util/List;
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1085
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const-string v1, "config"

    const/4 v2, 0x0

    .line 1086
    invoke-virtual {p0, v1, v2}, Lcom/ansub/tvhome/MainActivity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v3, "quick"

    const/4 v4, 0x0

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_16

    return-object v0

    :cond_16
    const-string v3, "[,\\s]+"

    .line 1088
    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v3, v1

    :goto_1d
    if-ge v2, v3, :cond_54

    aget-object v4, v1, v2

    .line 1089
    sget-object v5, Lcom/ansub/tvhome/MainActivity;->QUICK_NAMES:[Ljava/lang/String;

    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v4, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v6, v4}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v4

    if-ltz v4, :cond_51

    .line 1090
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v0, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_51

    aget-object v5, v5, v4

    invoke-direct {p0, v5}, Lcom/ansub/tvhome/MainActivity;->quickIntents(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_4a

    goto :goto_51

    .line 1091
    :cond_4a
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_51
    :goto_51
    add-int/lit8 v2, v2, 0x1

    goto :goto_1d

    :cond_54
    return-object v0
.end method

.method private static radial(IFFF)Landroid/graphics/drawable/GradientDrawable;
    .registers 6

    .line 529
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x1

    .line 530
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setGradientType(I)V

    const v1, 0xffffff

    and-int/2addr v1, p0

    .line 531
    filled-new-array {p0, v1}, [I

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setColors([I)V

    .line 532
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    .line 533
    invoke-virtual {v0, p3}, Landroid/graphics/drawable/GradientDrawable;->setGradientRadius(F)V

    return-object v0
.end method

.method private refreshApps()V
    .registers 2

    .line 386
    iget-boolean v0, p0, Lcom/ansub/tvhome/MainActivity;->dirty:Z

    if-eqz v0, :cond_15

    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->hasWindowFocus()Z

    move-result v0

    if-eqz v0, :cond_15

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->movingKey:Ljava/lang/String;

    if-eqz v0, :cond_f

    goto :goto_15

    :cond_f
    const/4 v0, 0x0

    .line 387
    iput-boolean v0, p0, Lcom/ansub/tvhome/MainActivity;->dirty:Z

    .line 388
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    :cond_15
    :goto_15
    return-void
.end method

.method private refreshNetwork()V
    .registers 10

    .line 1123
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->netIcon:Landroid/widget/ImageView;

    if-nez v0, :cond_5

    return-void

    .line 1124
    :cond_5
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->networkState()I

    move-result v0

    .line 1125
    iget v1, p0, Lcom/ansub/tvhome/MainActivity;->netState:I

    if-ne v0, v1, :cond_e

    return-void

    .line 1126
    :cond_e
    iput v0, p0, Lcom/ansub/tvhome/MainActivity;->netState:I

    const/4 v1, 0x4

    if-ne v0, v1, :cond_20

    .line 1128
    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity;->netIcon:Landroid/widget/ImageView;

    new-instance v3, Lcom/ansub/tvhome/LineIcon;

    sget-object v4, Lcom/ansub/tvhome/LineIcon;->ETHERNET:[I

    invoke-direct {v3, v4}, Lcom/ansub/tvhome/LineIcon;-><init>([I)V

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_55

    .line 1131
    :cond_20
    new-instance v2, Lcom/ansub/tvhome/LineIcon;

    sget-object v3, Lcom/ansub/tvhome/LineIcon;->WIFI:[I

    invoke-direct {v2, v3}, Lcom/ansub/tvhome/LineIcon;-><init>([I)V

    const/16 v3, 0x47

    .line 1132
    invoke-virtual {v2, v3}, Lcom/ansub/tvhome/LineIcon;->setAlpha(I)V

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-nez v0, :cond_33

    .line 1133
    sget-object v5, Lcom/ansub/tvhome/LineIcon;->SLASH:[I

    goto :goto_3f

    :cond_33
    if-ne v0, v4, :cond_38

    sget-object v5, Lcom/ansub/tvhome/LineIcon;->WIFI_1:[I

    goto :goto_3f

    :cond_38
    if-ne v0, v3, :cond_3d

    .line 1134
    sget-object v5, Lcom/ansub/tvhome/LineIcon;->WIFI_2:[I

    goto :goto_3f

    :cond_3d
    sget-object v5, Lcom/ansub/tvhome/LineIcon;->WIFI:[I

    .line 1135
    :goto_3f
    iget-object v6, p0, Lcom/ansub/tvhome/MainActivity;->netIcon:Landroid/widget/ImageView;

    new-instance v7, Landroid/graphics/drawable/LayerDrawable;

    new-array v3, v3, [Landroid/graphics/drawable/Drawable;

    const/4 v8, 0x0

    aput-object v2, v3, v8

    new-instance v2, Lcom/ansub/tvhome/LineIcon;

    invoke-direct {v2, v5}, Lcom/ansub/tvhome/LineIcon;-><init>([I)V

    aput-object v2, v3, v4

    invoke-direct {v7, v3}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v6, v7}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1137
    :goto_55
    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity;->netIcon:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-nez v0, :cond_66

    const-string v0, "Offline"

    .line 1138
    invoke-static {v0}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_6d

    :cond_66
    if-ne v0, v1, :cond_6b

    const-string v0, "Ethernet"

    goto :goto_6d

    :cond_6b
    const-string v0, "Wi-Fi"

    .line 1137
    :goto_6d
    invoke-virtual {v2, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private saveConfig(Landroid/content/Intent;)Z
    .registers 14

    const-string v0, "apps"

    const/4 v1, 0x0

    if-nez p1, :cond_7

    move-object v2, v1

    goto :goto_b

    .line 283
    :cond_7
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :goto_b
    const-string v3, "quick"

    if-nez p1, :cond_11

    move-object v4, v1

    goto :goto_15

    .line 284
    :cond_11
    invoke-virtual {p1, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :goto_15
    const-string v5, "clock"

    if-nez p1, :cond_1b

    move-object v6, v1

    goto :goto_1f

    .line 285
    :cond_1b
    invoke-virtual {p1, v5}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    :goto_1f
    const-string v7, "fakeinputs"

    if-nez p1, :cond_25

    move-object v8, v1

    goto :goto_29

    .line 286
    :cond_25
    invoke-virtual {p1, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    :goto_29
    const/4 v9, 0x0

    if-nez v2, :cond_33

    if-nez v4, :cond_33

    if-nez v6, :cond_33

    if-nez v8, :cond_33

    return v9

    :cond_33
    const-string v10, "config"

    .line 288
    invoke-virtual {p0, v10, v9}, Lcom/ansub/tvhome/MainActivity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v10

    const-string v11, "stamp"

    .line 289
    invoke-virtual {p1, v11}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_4c

    .line 290
    invoke-interface {v10, v11, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4c

    return v9

    .line 291
    :cond_4c
    invoke-interface {v10}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    if-eqz p1, :cond_55

    .line 292
    invoke-interface {v1, v11, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    :cond_55
    const-string p1, "auto"

    if-eqz v2, :cond_71

    .line 294
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 295
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_6e

    invoke-virtual {v2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_6a

    goto :goto_6e

    .line 296
    :cond_6a
    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_71

    .line 295
    :cond_6e
    :goto_6e
    invoke-interface {v1, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    :cond_71
    :goto_71
    if-eqz v4, :cond_8d

    .line 299
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 300
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_8a

    const-string v2, "none"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_86

    goto :goto_8a

    .line 301
    :cond_86
    invoke-interface {v1, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_8d

    .line 300
    :cond_8a
    :goto_8a
    invoke-interface {v1, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    :cond_8d
    :goto_8d
    if-eqz v6, :cond_a7

    .line 304
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 305
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_a4

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_a0

    goto :goto_a4

    .line 306
    :cond_a0
    invoke-interface {v1, v5, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_a7

    .line 305
    :cond_a4
    :goto_a4
    invoke-interface {v1, v5}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    :cond_a7
    :goto_a7
    if-eqz v8, :cond_ec

    .line 311
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    const-string v0, "1"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_e9

    .line 312
    invoke-interface {v1, v7, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 316
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->hiddenInputs()Ljava/util/Set;

    move-result-object p1

    .line 317
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_c0
    :goto_c0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_d8

    .line 318
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v3, "com.ansub.fakeinput/"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_c0

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_c0

    .line 319
    :cond_d8
    new-instance v0, Ljava/util/TreeSet;

    invoke-direct {v0, p1}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    const-string p1, "\n"

    invoke-static {p1, v0}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "hiddeninputs"

    invoke-interface {v1, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_ec

    .line 320
    :cond_e9
    invoke-interface {v1, v7}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 322
    :cond_ec
    :goto_ec
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    const/4 p1, 0x1

    .line 323
    iput-boolean p1, p0, Lcom/ansub/tvhome/MainActivity;->dirty:Z

    return p1
.end method

.method private saveHiddenInputs(Ljava/util/Set;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1539
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->prefs()Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v1, Ljava/util/TreeSet;

    invoke-direct {v1, p1}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    const-string p1, "\n"

    invoke-static {p1, v1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "hiddeninputs"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method private saveRow()V
    .registers 4

    const-string v0, "config"

    const/4 v1, 0x0

    .line 1582
    invoke-virtual {p0, v0, v1}, Lcom/ansub/tvhome/MainActivity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, ","

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "apps"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method private setInputName(Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    if-eqz p2, :cond_1b

    const-string v0, "\r"

    const-string v1, ""

    .line 1518
    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "\n"

    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    .line 1519
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1b

    const/4 p2, 0x0

    .line 1521
    :cond_1b
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->inputNames()Ljava/util/Map;

    move-result-object v0

    if-nez p2, :cond_25

    .line 1522
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_28

    .line 1523
    :cond_25
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1524
    :goto_28
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 1525
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_35
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_64

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 1526
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    if-lez v1, :cond_4c

    const/16 v1, 0xa

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 1527
    :cond_4c
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x3d

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_35

    .line 1529
    :cond_64
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->prefs()Landroid/content/SharedPreferences;

    move-result-object p2

    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "inputnames"

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method private showAddMenu(I)V
    .registers 14

    .line 1545
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 1546
    new-instance v1, Ljava/util/TreeMap;

    sget-object v2, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    invoke-direct {v1, v2}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    const-string v2, "android.intent.category.LEANBACK_LAUNCHER"

    const-string v3, "android.intent.category.LAUNCHER"

    .line 1547
    filled-new-array {v2, v3}, [Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_15
    const/4 v5, 0x2

    if-ge v4, v5, :cond_77

    aget-object v5, v2, v4

    .line 1548
    new-instance v6, Landroid/content/Intent;

    const-string v7, "android.intent.action.MAIN"

    invoke-direct {v6, v7}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v5

    .line 1549
    invoke-virtual {v0, v5, v3}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_2d
    :goto_2d
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_74

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/content/pm/ResolveInfo;

    .line 1550
    iget-object v6, v6, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v6, v6, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 1551
    iget-object v7, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v7, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2d

    invoke-virtual {v1, v6}, Ljava/util/TreeMap;->containsValue(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2d

    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2d

    sget-object v7, Lcom/ansub/tvhome/MainActivity;->NOT_APPS:Ljava/util/List;

    .line 1552
    invoke-interface {v7, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_66

    const-string v7, "com.android.vending"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_66

    goto :goto_2d

    .line 1553
    :cond_66
    invoke-direct {p0, v6}, Lcom/ansub/tvhome/MainActivity;->labelOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 1554
    invoke-virtual {v1, v7}, Ljava/util/TreeMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_2d

    invoke-virtual {v1, v7, v6}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2d

    :cond_74
    add-int/lit8 v4, v4, 0x1

    goto :goto_15

    .line 1557
    :cond_77
    invoke-virtual {v1}, Ljava/util/TreeMap;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_92

    const-string p1, "Every app is already here"

    .line 1558
    invoke-static {p1}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "OK"

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda25;

    invoke-direct {v1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda25;-><init>()V

    invoke-direct {p0, p1, v0, v1}, Lcom/ansub/tvhome/MainActivity;->panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void

    .line 1561
    :cond_92
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    if-gez p1, :cond_a4

    const-string v3, "Add an app"

    .line 1562
    invoke-static {v3}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_bf

    :cond_a4
    const-string v4, "Replace %s"

    .line 1563
    invoke-static {v4}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Object;

    iget-object v6, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v6, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-direct {p0, v6}, Lcom/ansub/tvhome/MainActivity;->labelOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v5, v3

    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    :goto_bf
    move-object v5, v3

    .line 1564
    new-instance v6, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-direct {v6, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v7, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;

    invoke-direct {v7, p0, v0, v2}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;-><init>(Lcom/ansub/tvhome/MainActivity;Landroid/content/pm/PackageManager;Ljava/util/List;)V

    const/16 v0, 0x30

    .line 1565
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v8

    const/4 v9, -0x1

    const/4 v10, 0x0

    new-instance v11, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;

    invoke-direct {v11, p0, p1, v2}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;-><init>(Lcom/ansub/tvhome/MainActivity;ILjava/util/List;)V

    move-object v4, p0

    .line 1564
    invoke-direct/range {v4 .. v11}, Lcom/ansub/tvhome/MainActivity;->panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Icon;IILcom/ansub/tvhome/MainActivity$Pick;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void
.end method

.method private showControlCenter()V
    .registers 12

    .line 664
    new-instance v0, Landroid/app/Dialog;

    invoke-direct {v0, p0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    .line 665
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 666
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 667
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 668
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v4, 0x28

    .line 669
    invoke-direct {p0, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v3, v4}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v4, -0xfdfddda

    .line 670
    invoke-virtual {v3, v4}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/4 v4, 0x2

    .line 671
    invoke-direct {p0, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    const v6, 0x33ffffff

    invoke-virtual {v3, v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 672
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v3, 0x1c

    .line 673
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    const/16 v6, 0x18

    invoke-direct {p0, v6}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v7

    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v8

    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    invoke-virtual {v2, v5, v7, v8, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/16 v3, 0x1e

    .line 675
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    sget-object v5, Lcom/ansub/tvhome/MainActivity;->semibold:Landroid/graphics/Typeface;

    const/4 v7, -0x1

    invoke-direct {p0, v3, v7, v5}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v3

    const-string v5, "Control center"

    .line 676
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 677
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v8, -0x2

    invoke-direct {v5, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 679
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 680
    new-instance v9, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda37;

    invoke-direct {v9, p0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda37;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    const-string v10, "Wi-Fi"

    invoke-direct {p0, v10, v9, v0, v1}, Lcom/ansub/tvhome/MainActivity;->ccTile(Ljava/lang/String;Ljava/lang/Runnable;Landroid/app/Dialog;Z)Landroid/widget/TextView;

    move-result-object v9

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->ccLp()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    invoke-virtual {v3, v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 681
    new-instance v9, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda38;

    invoke-direct {v9, p0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda38;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    const-string v10, "Bluetooth"

    invoke-direct {p0, v10, v9, v0, v1}, Lcom/ansub/tvhome/MainActivity;->ccTile(Ljava/lang/String;Ljava/lang/Runnable;Landroid/app/Dialog;Z)Landroid/widget/TextView;

    move-result-object v9

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->ccLp()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    invoke-virtual {v3, v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 682
    new-instance v9, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda39;

    invoke-direct {v9, p0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda39;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    const-string v10, "Sound"

    invoke-direct {p0, v10, v9, v0, v1}, Lcom/ansub/tvhome/MainActivity;->ccTile(Ljava/lang/String;Ljava/lang/Runnable;Landroid/app/Dialog;Z)Landroid/widget/TextView;

    move-result-object v9

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->ccLp()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    invoke-virtual {v5, v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 683
    new-instance v9, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda40;

    invoke-direct {v9, p0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda40;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    const-string v10, "Brightness"

    invoke-direct {p0, v10, v9, v0, v1}, Lcom/ansub/tvhome/MainActivity;->ccTile(Ljava/lang/String;Ljava/lang/Runnable;Landroid/app/Dialog;Z)Landroid/widget/TextView;

    move-result-object v1

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->ccLp()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v9

    invoke-virtual {v5, v1, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 684
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 685
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v5, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const-string v1, "audio"

    .line 687
    invoke-virtual {p0, v1}, Lcom/ansub/tvhome/MainActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/AudioManager;

    .line 688
    invoke-direct {p0, v6}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    sget-object v5, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    const v9, -0x4c000001

    invoke-direct {p0, v3, v9, v5}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v3

    const-string v5, "Volume"

    .line 689
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 690
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v5, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v10, 0x14

    .line 691
    invoke-direct {p0, v10}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v10

    iput v10, v5, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 692
    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 693
    new-instance v3, Landroid/widget/SeekBar;

    invoke-direct {v3, p0}, Landroid/widget/SeekBar;-><init>(Landroid/content/Context;)V

    const/4 v5, 0x3

    .line 694
    invoke-virtual {v1, v5}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v10

    invoke-virtual {v3, v10}, Landroid/widget/SeekBar;->setMax(I)V

    .line 695
    invoke-virtual {v1, v5}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v5

    invoke-virtual {v3, v5}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 696
    new-instance v5, Lcom/ansub/tvhome/MainActivity$3;

    invoke-direct {v5, p0, v1}, Lcom/ansub/tvhome/MainActivity$3;-><init>(Lcom/ansub/tvhome/MainActivity;Landroid/media/AudioManager;)V

    invoke-virtual {v3, v5}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 703
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v5, 0x3c

    invoke-direct {p0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    invoke-direct {v1, v7, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 705
    invoke-direct {p0, v6}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    sget-object v3, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    invoke-direct {p0, v1, v9, v3}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    .line 706
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->memLine()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 707
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v5, 0xc

    .line 708
    invoke-direct {p0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v6

    iput v6, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 709
    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 710
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v6, 0x58

    invoke-direct {p0, v6}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v6

    invoke-direct {v3, v7, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 711
    invoke-direct {p0, v5}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    iput v5, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 712
    new-instance v5, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda41;

    invoke-direct {v5, p0, v1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda41;-><init>(Lcom/ansub/tvhome/MainActivity;Landroid/widget/TextView;)V

    const-string v1, "Free up memory"

    const/4 v6, 0x0

    invoke-direct {p0, v1, v5, v0, v6}, Lcom/ansub/tvhome/MainActivity;->ccTile(Ljava/lang/String;Ljava/lang/Runnable;Landroid/app/Dialog;Z)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 718
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    const/16 v3, 0x2a8

    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    invoke-direct {v1, v5, v8}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 719
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    .line 720
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v2, v6}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v1, v2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 721
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    invoke-virtual {v1, v2, v8}, Landroid/view/Window;->setLayout(II)V

    const/16 v2, 0x33

    .line 722
    invoke-virtual {v1, v2}, Landroid/view/Window;->setGravity(I)V

    .line 723
    invoke-virtual {v1, v4}, Landroid/view/Window;->addFlags(I)V

    .line 724
    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v2

    const/16 v3, 0x60

    .line 725
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->x:I

    const/16 v3, 0xa0

    .line 726
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->y:I

    const v3, 0x3ecccccd    # 0.4f

    .line 727
    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    .line 728
    invoke-virtual {v1, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 729
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method private showEditMenu(Ljava/lang/String;)V
    .registers 7

    .line 1360
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v0

    if-gez v0, :cond_9

    return-void

    .line 1362
    :cond_9
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->userInstalled(Ljava/lang/String;)Z

    move-result v1

    .line 1363
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->tile(Ljava/lang/String;)Landroid/view/View;

    move-result-object v2

    if-eqz v1, :cond_16

    sget-object v3, Lcom/ansub/tvhome/MainActivity;->EDIT_ITEMS:[Ljava/lang/String;

    goto :goto_18

    :cond_16
    sget-object v3, Lcom/ansub/tvhome/MainActivity;->EDIT_ITEMS_SYSTEM:[Ljava/lang/String;

    :goto_18
    new-instance v4, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;

    invoke-direct {v4, p0, p1, v0, v1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;IZ)V

    invoke-direct {p0, v2, v3, v4}, Lcom/ansub/tvhome/MainActivity;->dropdown(Landroid/view/View;[Ljava/lang/String;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void
.end method

.method private showHiddenInputs()V
    .registers 7

    .line 1483
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1484
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1485
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->hiddenInputs()Ljava/util/Set;

    move-result-object v2

    .line 1486
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->allInputs()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/media/tv/TvInputInfo;

    .line 1487
    invoke-virtual {v4}, Landroid/media/tv/TvInputInfo;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v2, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2d

    goto :goto_16

    .line 1488
    :cond_2d
    invoke-virtual {v4}, Landroid/media/tv/TvInputInfo;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1489
    invoke-direct {p0, v4}, Lcom/ansub/tvhome/MainActivity;->inputLabel(Landroid/media/tv/TvInputInfo;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_16

    .line 1491
    :cond_3c
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_43

    return-void

    :cond_43
    const-string v2, "Show hidden inputs"

    .line 1492
    invoke-static {v2}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda22;

    invoke-direct {v3, p0, v0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda22;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/util/List;)V

    invoke-direct {p0, v2, v1, v3}, Lcom/ansub/tvhome/MainActivity;->panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void
.end method

.method private showInputMenu(Ljava/lang/String;)V
    .registers 5

    .line 1383
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->tile(Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_7

    return-void

    :cond_7
    const-string v1, "Rename"

    const-string v2, "Remove from home"

    .line 1385
    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda10;

    invoke-direct {v2, p0, p1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda10;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;)V

    invoke-direct {p0, v0, v1, v2}, Lcom/ansub/tvhome/MainActivity;->dropdown(Landroid/view/View;[Ljava/lang/String;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void
.end method

.method private showInputNameEditor(Ljava/lang/String;Ljava/lang/String;)V
    .registers 13

    .line 1416
    new-instance v0, Landroid/app/AlertDialog$Builder;

    const v1, 0x1030226

    invoke-direct {v0, p0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;I)V

    .line 1417
    new-instance v1, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 1418
    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setSingleLine(Z)V

    const/16 v3, 0x2001

    .line 1419
    invoke-virtual {v1, v3}, Landroid/widget/EditText;->setInputType(I)V

    const/4 v3, 0x6

    .line 1420
    invoke-virtual {v1, v3}, Landroid/widget/EditText;->setImeOptions(I)V

    new-array v3, v2, [Landroid/text/InputFilter;

    .line 1421
    new-instance v4, Landroid/text/InputFilter$LengthFilter;

    const/16 v5, 0x18

    invoke-direct {v4, v5}, Landroid/text/InputFilter$LengthFilter;-><init>(I)V

    const/4 v5, 0x0

    aput-object v4, v3, v5

    invoke-virtual {v1, v3}, Landroid/widget/EditText;->setFilters([Landroid/text/InputFilter;)V

    .line 1422
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->inputNames()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_3a

    move-object p2, v3

    .line 1423
    :cond_3a
    invoke-virtual {v1, p2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 1424
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    .line 1425
    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setSelectAllOnFocus(Z)V

    const/16 v3, 0x20

    .line 1426
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v1, v5, v4}, Landroid/widget/EditText;->setTextSize(IF)V

    const/4 v4, -0x1

    .line 1427
    invoke-virtual {v1, v4}, Landroid/widget/EditText;->setTextColor(I)V

    .line 1428
    new-instance v6, Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-direct {v6, v7}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const/16 v7, 0x28

    .line 1429
    invoke-direct {p0, v7}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v8

    const/16 v9, 0x10

    invoke-direct {p0, v9}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v9

    invoke-direct {p0, v7}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v7

    invoke-virtual {v6, v8, v9, v7, v5}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 1430
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x2

    invoke-direct {v5, v4, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v1, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const-string v5, "Rename"

    .line 1431
    invoke-static {v5}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 1432
    invoke-virtual {v0, v6}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const v5, 0x104000a

    const/4 v6, 0x0

    .line 1433
    invoke-virtual {v0, v5, v6}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/high16 v5, 0x1040000

    .line 1434
    invoke-virtual {v0, v5, v6}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 1435
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 1436
    new-instance v5, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;

    invoke-direct {v5, p0, p1, v1, v0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;Landroid/widget/EditText;Landroid/app/AlertDialog;)V

    .line 1442
    new-instance p1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda34;

    invoke-direct {p1, v5}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda34;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v1, p1}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 1449
    invoke-virtual {v0}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/16 v6, 0x15

    .line 1450
    invoke-virtual {p1, v6}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 1452
    new-instance v6, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v6}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 1453
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v6, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v3, -0xdce2e1

    .line 1454
    invoke-virtual {v6, v3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/4 v3, 0x2

    .line 1455
    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    const v3, 0x17ffffff

    invoke-virtual {v6, v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 1456
    invoke-virtual {p1, v6}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1457
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    const/16 v2, 0x320

    .line 1458
    invoke-direct {p0, v2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    invoke-virtual {p1, v2, v7}, Landroid/view/Window;->setLayout(II)V

    .line 1459
    invoke-virtual {v0, v4}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object p1

    new-instance v2, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda35;

    invoke-direct {v2, v5}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda35;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1460
    invoke-virtual {v1}, Landroid/widget/EditText;->requestFocus()Z

    .line 1461
    invoke-virtual {v1}, Landroid/widget/EditText;->selectAll()V

    .line 1462
    new-instance p1, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda36;

    invoke-direct {p1, p0, v1, v0, p2}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda36;-><init>(Lcom/ansub/tvhome/MainActivity;Landroid/widget/EditText;Landroid/app/AlertDialog;Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Landroid/widget/EditText;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private showInputNames(Ljava/lang/String;)V
    .registers 10

    .line 1394
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->inputById(Ljava/lang/String;)Landroid/media/tv/TvInputInfo;

    move-result-object v0

    if-nez v0, :cond_7

    return-void

    .line 1396
    :cond_7
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->tvInputLabel(Landroid/media/tv/TvInputInfo;)Ljava/lang/String;

    move-result-object v0

    .line 1397
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1398
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1399
    sget-object v2, Lcom/ansub/tvhome/MainActivity;->INPUT_PRESETS:[Ljava/lang/String;

    array-length v3, v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_18
    if-ge v5, v3, :cond_28

    aget-object v6, v2, v5

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_25

    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_25
    add-int/lit8 v5, v5, 0x1

    goto :goto_18

    .line 1401
    :cond_28
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1402
    :goto_2d
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    if-ge v4, v3, :cond_47

    if-nez v4, :cond_37

    move-object v3, v0

    goto :goto_41

    :cond_37
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :goto_41
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_2d

    :cond_47
    const-string v3, "Type a name\u2026"

    .line 1403
    invoke-static {v3}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-string v3, "Rename"

    .line 1404
    invoke-static {v3}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda4;

    invoke-direct {v4, p0, v1, p1, v0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda4;-><init>(Lcom/ansub/tvhome/MainActivity;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, v3, v2, v4}, Lcom/ansub/tvhome/MainActivity;->panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void
.end method

.method private showWallpaper(I)V
    .registers 4

    .line 497
    sget-object v0, Lcom/ansub/tvhome/MainActivity;->WALLPAPER_NAMES:[Ljava/lang/String;

    aget-object v0, v0, p1

    const-string v1, "Custom"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->customWallpaper()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_12

    :cond_11
    const/4 v0, 0x0

    .line 498
    :goto_12
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v1

    if-eqz v0, :cond_19

    goto :goto_21

    :cond_19
    sget-object v0, Lcom/ansub/tvhome/MainActivity;->WALLPAPERS:[[I

    aget-object p1, v0, p1

    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->background([I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    :goto_21
    invoke-virtual {v1, v0}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method private showWallpapers()V
    .registers 10

    const/16 v0, 0x28

    .line 504
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v5

    const-string v0, "Wallpaper"

    .line 505
    invoke-static {v0}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v0, Lcom/ansub/tvhome/MainActivity;->WALLPAPER_NAMES:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    new-instance v4, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda0;

    invoke-direct {v4, p0, v5}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda0;-><init>(Lcom/ansub/tvhome/MainActivity;I)V

    .line 513
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->wallpaper()I

    move-result v6

    new-instance v7, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda1;

    invoke-direct {v7, p0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda1;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    new-instance v8, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda2;

    invoke-direct {v8, p0}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda2;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    move-object v1, p0

    .line 505
    invoke-direct/range {v1 .. v8}, Lcom/ansub/tvhome/MainActivity;->panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Icon;IILcom/ansub/tvhome/MainActivity$Pick;Lcom/ansub/tvhome/MainActivity$Pick;)V

    return-void
.end method

.method private startMove(Ljava/lang/String;)V
    .registers 5

    .line 1601
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->tile(Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_7

    return-void

    .line 1603
    :cond_7
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->movingKey:Ljava/lang/String;

    .line 1604
    new-instance p1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {p1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v1, 0x20

    .line 1605
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const/4 v1, 0x4

    .line 1606
    invoke-direct {p0, v1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    const/4 v2, -0x1

    invoke-virtual {p1, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 1607
    move-object v1, v0

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, p1}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 1608
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity;->moveHint:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 1609
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    return-void
.end method

.method private text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;
    .registers 6

    .line 1789
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    int-to-float p1, p1

    .line 1790
    invoke-virtual {v0, v1, p1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 1791
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    if-eqz p3, :cond_12

    .line 1792
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_12
    return-object v0
.end method

.method private tile(Ljava/lang/String;)Landroid/view/View;
    .registers 5

    .line 1595
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    return-object v1

    :cond_1d
    const/4 p1, 0x0

    return-object p1
.end method

.method private tvInputLabel(Landroid/media/tv/TvInputInfo;)Ljava/lang/String;
    .registers 3

    .line 1712
    invoke-virtual {p1, p0}, Landroid/media/tv/TvInputInfo;->loadCustomLabel(Landroid/content/Context;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-static {v0}, Lcom/ansub/tvhome/MainActivity;->inputLabelOrNull(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_b

    return-object v0

    .line 1714
    :cond_b
    invoke-virtual {p1, p0}, Landroid/media/tv/TvInputInfo;->loadLabel(Landroid/content/Context;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-static {p1}, Lcom/ansub/tvhome/MainActivity;->inputLabelOrNull(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_16

    goto :goto_18

    :cond_16
    const-string p1, "HDMI"

    :goto_18
    return-object p1
.end method

.method private tween(Landroid/view/View;Landroid/graphics/drawable/GradientDrawable;ZIIII)V
    .registers 15

    if-nez p2, :cond_3

    return-void

    .line 959
    :cond_3
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->lifts:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_10

    .line 960
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_10
    if-eqz p3, :cond_14

    move v2, p4

    goto :goto_15

    :cond_14
    move v2, p5

    :goto_15
    if-eqz p3, :cond_19

    move v3, p5

    goto :goto_1a

    :cond_19
    move v3, p4

    :goto_1a
    if-eqz p3, :cond_1e

    move v5, p6

    goto :goto_1f

    :cond_1e
    move v5, p7

    :goto_1f
    if-eqz p3, :cond_23

    move v6, p7

    goto :goto_24

    :cond_23
    move v6, p6

    :goto_24
    if-ne v2, v3, :cond_29

    if-ne v5, v6, :cond_29

    return-void

    :cond_29
    const/4 p3, 0x2

    new-array p3, p3, [F

    .line 965
    fill-array-data p3, :array_58

    invoke-static {p3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p3

    const-wide/16 p4, 0xf0

    .line 966
    invoke-virtual {p3, p4, p5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 967
    sget-object p4, Lcom/ansub/tvhome/MainActivity;->FOCUS_EASE:Landroid/view/animation/Interpolator;

    invoke-virtual {p3, p4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 968
    new-instance p4, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;

    move-object v1, p4

    move-object v4, p2

    invoke-direct/range {v1 .. v6}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;-><init>(IILandroid/graphics/drawable/GradientDrawable;II)V

    invoke-virtual {p3, p4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 973
    new-instance p2, Lcom/ansub/tvhome/MainActivity$4;

    invoke-direct {p2, p0, p1, p3}, Lcom/ansub/tvhome/MainActivity$4;-><init>(Lcom/ansub/tvhome/MainActivity;Landroid/view/View;Landroid/animation/ValueAnimator;)V

    invoke-virtual {p3, p2}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 976
    iget-object p2, p0, Lcom/ansub/tvhome/MainActivity;->lifts:Ljava/util/Map;

    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 977
    invoke-virtual {p3}, Landroid/animation/ValueAnimator;->start()V

    return-void

    :array_58
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private userInstalled(Ljava/lang/String;)Z
    .registers 4

    const/4 v0, 0x0

    .line 1736
    :try_start_1
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v1, p1, v0}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget p1, p1, Landroid/content/pm/ApplicationInfo;->flags:I
    :try_end_b
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_b} :catch_10

    const/4 v1, 0x1

    and-int/2addr p1, v1

    if-nez p1, :cond_10

    const/4 v0, 0x1

    :catch_10
    :cond_10
    return v0
.end method

.method private wallpaper()I
    .registers 5

    const-string v0, "config"

    const/4 v1, 0x0

    .line 492
    invoke-virtual {p0, v0, v1}, Lcom/ansub/tvhome/MainActivity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v2, "wallpaper"

    const/4 v3, 0x0

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 493
    sget-object v2, Lcom/ansub/tvhome/MainActivity;->WALLPAPER_NAMES:[Ljava/lang/String;

    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    return v0
.end method

.method private static withoutDeviceType(Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    const-string v0, "Philips"

    .line 1729
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_b

    return-object p0

    :cond_b
    const/16 v0, 0x26

    .line 1730
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v0

    const/4 v1, 0x0

    if-ltz v0, :cond_2d

    const-string v2, "&"

    .line 1731
    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_24

    const-string v2, "&null"

    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2d

    :cond_24
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2d
    if-lez v0, :cond_45

    add-int/lit8 v2, v0, 0x1

    .line 1732
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "[A-Z][A-Z0-9_]{2,}"

    invoke-virtual {v2, v3}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_45

    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    :cond_45
    return-object p0
.end method


# virtual methods
.method synthetic lambda$addIcon$22$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable;Landroid/view/View;Z)V
    .registers 13

    .line 0
    if-eqz p4, :cond_4

    .line 1005
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    :cond_4
    const/4 v4, 0x0

    const v5, 0x38ffffff

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p3

    move-object v2, p2

    move v3, p4

    .line 1006
    invoke-direct/range {v0 .. v7}, Lcom/ansub/tvhome/MainActivity;->lift(Landroid/view/View;Landroid/graphics/drawable/GradientDrawable;ZIIII)V

    return-void
.end method

.method synthetic lambda$addIcon$23$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/view/View;)V
    .registers 3

    .line 1008
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->open(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$addTile$15$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable;ZLandroid/widget/TextView;Landroid/view/View;Z)V
    .registers 16

    .line 0
    if-eqz p6, :cond_4

    .line 879
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    :cond_4
    const p1, -0xe1e5e4

    if-eqz p3, :cond_10

    const v0, 0x1affffff

    const v5, 0x1affffff

    goto :goto_13

    :cond_10
    const v5, -0xe1e5e4

    :goto_13
    if-eqz p3, :cond_1c

    const p1, 0x47ffffff

    const v6, 0x47ffffff

    goto :goto_1f

    :cond_1c
    const v6, -0xe1e5e4

    :goto_1f
    const/16 p1, 0x20

    .line 881
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v7

    const/16 p1, 0x28

    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v8

    move-object v1, p0

    move-object v2, p5

    move-object v3, p2

    move v4, p6

    .line 880
    invoke-direct/range {v1 .. v8}, Lcom/ansub/tvhome/MainActivity;->lift(Landroid/view/View;Landroid/graphics/drawable/GradientDrawable;ZIIII)V

    if-eqz p4, :cond_79

    .line 883
    invoke-virtual {p4}, Landroid/widget/TextView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    const/4 p1, 0x0

    if-eqz p6, :cond_5f

    const/4 p2, 0x0

    .line 885
    invoke-virtual {p4, p2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 886
    invoke-virtual {p4, p1}, Landroid/widget/TextView;->setAlpha(F)V

    .line 887
    invoke-virtual {p4}, Landroid/widget/TextView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 p2, 0xf0

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    sget-object p2, Lcom/ansub/tvhome/MainActivity;->FOCUS_EASE:Landroid/view/animation/Interpolator;

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    goto :goto_79

    .line 889
    :cond_5f
    invoke-virtual {p4}, Landroid/widget/TextView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p2

    invoke-virtual {p2, p1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 p2, 0x78

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    new-instance p2, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda31;

    invoke-direct {p2, p4}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda31;-><init>(Landroid/widget/TextView;)V

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 890
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    :cond_79
    :goto_79
    return-void
.end method

.method synthetic lambda$addTile$16$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/view/View;)V
    .registers 3

    .line 895
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->open(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$addTile$17$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/view/View;)Z
    .registers 3

    .line 896
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->showEditMenu(Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method

.method synthetic lambda$addTile$18$com-ansub-tvhome-MainActivity(Ljava/lang/String;)V
    .registers 2

    .line 899
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->showEditMenu(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$addTile$19$com-ansub-tvhome-MainActivity(Ljava/lang/String;)V
    .registers 2

    .line 900
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->showInputMenu(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$addTile$20$com-ansub-tvhome-MainActivity(Ljava/lang/String;Ljava/lang/Runnable;Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .registers 10

    .line 0
    const/16 p3, 0x17

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p4, p3, :cond_11

    const/16 p3, 0x42

    if-eq p4, p3, :cond_11

    const/16 p3, 0xa0

    if-ne p4, p3, :cond_f

    goto :goto_11

    :cond_f
    const/4 p3, 0x0

    goto :goto_12

    :cond_11
    :goto_11
    const/4 p3, 0x1

    .line 905
    :goto_12
    invoke-virtual {p5}, Landroid/view/KeyEvent;->getAction()I

    move-result v2

    if-nez v2, :cond_1a

    const/4 v2, 0x1

    goto :goto_1b

    :cond_1a
    const/4 v2, 0x0

    .line 906
    :goto_1b
    iget-object v3, p0, Lcom/ansub/tvhome/MainActivity;->movingKey:Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_28

    invoke-direct {p0, p1, p4, p3, v2}, Lcom/ansub/tvhome/MainActivity;->moveKey(Ljava/lang/String;IZZ)Z

    move-result p1

    return p1

    :cond_28
    if-eqz p2, :cond_34

    const/16 v3, 0x52

    if-ne p4, v3, :cond_34

    if-nez v2, :cond_33

    .line 908
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    :cond_33
    return v1

    :cond_34
    if-nez p3, :cond_37

    return v0

    :cond_37
    if-eqz v2, :cond_68

    .line 913
    invoke-virtual {p5}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result p3

    if-nez p3, :cond_44

    .line 914
    iput-boolean v0, p0, Lcom/ansub/tvhome/MainActivity;->longPressed:Z

    .line 915
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->okDownKey:Ljava/lang/String;

    goto :goto_83

    :cond_44
    if-eqz p2, :cond_83

    .line 916
    iget-boolean p1, p0, Lcom/ansub/tvhome/MainActivity;->longPressed:Z

    if-nez p1, :cond_83

    invoke-virtual {p5}, Landroid/view/KeyEvent;->isLongPress()Z

    move-result p1

    if-nez p1, :cond_62

    .line 917
    invoke-virtual {p5}, Landroid/view/KeyEvent;->getEventTime()J

    move-result-wide p3

    invoke-virtual {p5}, Landroid/view/KeyEvent;->getDownTime()J

    move-result-wide v2

    sub-long/2addr p3, v2

    invoke-static {}, Landroid/view/ViewConfiguration;->getLongPressTimeout()I

    move-result p1

    int-to-long v2, p1

    cmp-long p1, p3, v2

    if-ltz p1, :cond_83

    .line 918
    :cond_62
    iput-boolean v1, p0, Lcom/ansub/tvhome/MainActivity;->longPressed:Z

    .line 919
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    goto :goto_83

    .line 924
    :cond_68
    iget-object p2, p0, Lcom/ansub/tvhome/MainActivity;->okDownKey:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_77

    invoke-virtual {p5}, Landroid/view/KeyEvent;->isCanceled()Z

    move-result p2

    if-nez p2, :cond_77

    const/4 v0, 0x1

    :cond_77
    const/4 p2, 0x0

    .line 925
    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity;->okDownKey:Ljava/lang/String;

    if-eqz v0, :cond_83

    .line 926
    iget-boolean p2, p0, Lcom/ansub/tvhome/MainActivity;->longPressed:Z

    if-nez p2, :cond_83

    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->open(Ljava/lang/String;)V

    :cond_83
    :goto_83
    return v1
.end method

.method synthetic lambda$buildDock$3$com-ansub-tvhome-MainActivity(Landroid/content/Intent;Landroid/view/View;)V
    .registers 3

    .line 567
    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method synthetic lambda$buildDock$4$com-ansub-tvhome-MainActivity(Landroid/view/View;Z)V
    .registers 6

    .line 568
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const v0, 0x3faccccd    # 1.35f

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz p2, :cond_f

    const v2, 0x3faccccd    # 1.35f

    goto :goto_11

    :cond_f
    const/high16 v2, 0x3f800000    # 1.0f

    :goto_11
    invoke-virtual {p1, v2}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    if-eqz p2, :cond_18

    goto :goto_1a

    :cond_18
    const/high16 v0, 0x3f800000    # 1.0f

    :goto_1a
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    if-eqz p2, :cond_29

    const/16 p2, 0xe

    .line 569
    invoke-direct {p0, p2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result p2

    neg-int p2, p2

    int-to-float p2, p2

    goto :goto_2a

    :cond_29
    const/4 p2, 0x0

    :goto_2a
    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 v0, 0xf0

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    new-instance p2, Landroid/view/animation/OvershootInterpolator;

    const v0, 0x3f933333    # 1.15f

    invoke-direct {p2, v0}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    .line 570
    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void
.end method

.method synthetic lambda$buildPill$5$com-ansub-tvhome-MainActivity(Landroid/view/View;)V
    .registers 2

    .line 603
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->showControlCenter()V

    return-void
.end method

.method synthetic lambda$dropdown$27$com-ansub-tvhome-MainActivity(Landroid/widget/TextView;Landroid/graphics/drawable/GradientDrawable;ILandroid/view/View;Z)V
    .registers 14

    .line 0
    const/4 v4, 0x0

    const v5, 0x38ffffff

    rsub-int/lit8 p3, p3, 0x20

    .line 1322
    invoke-direct {p0, p3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v6

    invoke-direct {p0, p3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v7

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p5

    invoke-direct/range {v0 .. v7}, Lcom/ansub/tvhome/MainActivity;->tween(Landroid/view/View;Landroid/graphics/drawable/GradientDrawable;ZIIII)V

    if-eqz p5, :cond_19

    const/4 p2, -0x1

    goto :goto_1c

    :cond_19
    const p2, -0x26000001

    .line 1323
    :goto_1c
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    return-void
.end method

.method synthetic lambda$new$0$com-ansub-tvhome-MainActivity()V
    .registers 1

    .line 365
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->onHomeOk(Landroid/content/Context;)V

    return-void
.end method

.method synthetic lambda$open$24$com-ansub-tvhome-MainActivity([Ljava/lang/String;I)V
    .registers 5

    .line 0
    const-string v0, "Wallpaper"

    .line 1029
    aget-object v1, p1, p2

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->showWallpapers()V

    goto :goto_1f

    :cond_e
    const-string v0, "Brightness"

    .line 1030
    aget-object p1, p1, p2

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1c

    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->openBrightness()V

    goto :goto_1f

    .line 1031
    :cond_1c
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->openTvSettings()V

    :goto_1f
    return-void
.end method

.method synthetic lambda$showAddMenu$39$com-ansub-tvhome-MainActivity(Landroid/content/pm/PackageManager;Ljava/util/List;I)Landroid/graphics/drawable/Drawable;
    .registers 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1564
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    const/16 p2, 0x30

    invoke-direct {p0, p2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result p3

    invoke-direct {p0, p2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result p2

    invoke-direct {p0, p1, p3, p2}, Lcom/ansub/tvhome/MainActivity;->fit(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method

.method synthetic lambda$showAddMenu$40$com-ansub-tvhome-MainActivity(ILjava/util/List;I)V
    .registers 6

    .line 0
    if-gez p1, :cond_e

    .line 1566
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_19

    .line 1567
    :cond_e
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0, p1, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 1568
    :goto_19
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->saveRow()V

    .line 1569
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    .line 1570
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    return-void
.end method

.method synthetic lambda$showControlCenter$10$com-ansub-tvhome-MainActivity()V
    .registers 3

    .line 0
    const-string v0, "android.settings.BLUETOOTH_SETTINGS"

    const/4 v1, 0x0

    .line 681
    invoke-direct {p0, v0, v1}, Lcom/ansub/tvhome/MainActivity;->go(Ljava/lang/String;Z)V

    return-void
.end method

.method synthetic lambda$showControlCenter$11$com-ansub-tvhome-MainActivity()V
    .registers 3

    .line 0
    const-string v0, "android.settings.SOUND_SETTINGS"

    const/4 v1, 0x1

    .line 682
    invoke-direct {p0, v0, v1}, Lcom/ansub/tvhome/MainActivity;->go(Ljava/lang/String;Z)V

    return-void
.end method

.method synthetic lambda$showControlCenter$12$com-ansub-tvhome-MainActivity(Landroid/widget/TextView;)V
    .registers 3

    .line 715
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->memLine()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method synthetic lambda$showControlCenter$13$com-ansub-tvhome-MainActivity(Landroid/widget/TextView;)V
    .registers 5

    .line 713
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->freeMemory()I

    move-result v0

    .line 714
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Closed background apps: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 715
    new-instance v0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda42;

    invoke-direct {v0, p0, p1}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda42;-><init>(Lcom/ansub/tvhome/MainActivity;Landroid/widget/TextView;)V

    const-wide/16 v1, 0x4b0

    invoke-virtual {p1, v0, v1, v2}, Landroid/widget/TextView;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method synthetic lambda$showControlCenter$9$com-ansub-tvhome-MainActivity()V
    .registers 3

    .line 0
    const-string v0, "android.settings.WIFI_SETTINGS"

    const/4 v1, 0x0

    .line 680
    invoke-direct {p0, v0, v1}, Lcom/ansub/tvhome/MainActivity;->go(Ljava/lang/String;Z)V

    return-void
.end method

.method synthetic lambda$showEditMenu$29$com-ansub-tvhome-MainActivity(Ljava/lang/String;IZI)V
    .registers 7

    .line 0
    if-nez p4, :cond_6

    .line 1364
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->startMove(Ljava/lang/String;)V

    goto :goto_60

    :cond_6
    const/4 v0, 0x1

    if-ne p4, v0, :cond_d

    .line 1365
    invoke-direct {p0, p2}, Lcom/ansub/tvhome/MainActivity;->showAddMenu(I)V

    goto :goto_60

    :cond_d
    const/4 v1, 0x3

    if-ne p4, v1, :cond_37

    .line 1367
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p4, "package:"

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    if-eqz p3, :cond_2c

    .line 1368
    :try_start_24
    new-instance p2, Landroid/content/Intent;

    const-string p3, "android.intent.action.DELETE"

    invoke-direct {p2, p3, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    goto :goto_33

    .line 1369
    :cond_2c
    new-instance p2, Landroid/content/Intent;

    const-string p3, "android.settings.APPLICATION_DETAILS_SETTINGS"

    invoke-direct {p2, p3, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 1368
    :goto_33
    invoke-virtual {p0, p2}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_36
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_36} :catch_60

    goto :goto_60

    .line 1372
    :cond_37
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 1373
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->saveRow()V

    .line 1374
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4a

    const-string p1, "add"

    goto :goto_5b

    :cond_4a
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity;->rowApps:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p3

    sub-int/2addr p3, v0

    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :goto_5b
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    .line 1375
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    :catch_60
    :goto_60
    return-void
.end method

.method synthetic lambda$showHiddenInputs$37$com-ansub-tvhome-MainActivity(Ljava/util/List;I)V
    .registers 5

    .line 1493
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->hiddenInputs()Ljava/util/Set;

    move-result-object v0

    .line 1494
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 1495
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->saveHiddenInputs(Ljava/util/Set;)V

    .line 1496
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    .line 1497
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    return-void
.end method

.method synthetic lambda$showInputMenu$30$com-ansub-tvhome-MainActivity(Ljava/lang/String;I)V
    .registers 3

    .line 0
    if-nez p2, :cond_6

    .line 1386
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->showInputNames(Ljava/lang/String;)V

    goto :goto_9

    .line 1387
    :cond_6
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->hideInput(Ljava/lang/String;)V

    :goto_9
    return-void
.end method

.method synthetic lambda$showInputNameEditor$32$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/widget/EditText;Landroid/app/AlertDialog;)V
    .registers 4

    .line 1437
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lcom/ansub/tvhome/MainActivity;->setInputName(Ljava/lang/String;Ljava/lang/String;)V

    .line 1438
    invoke-virtual {p3}, Landroid/app/AlertDialog;->dismiss()V

    .line 1439
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    .line 1440
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    return-void
.end method

.method synthetic lambda$showInputNameEditor$36$com-ansub-tvhome-MainActivity(Landroid/widget/EditText;Landroid/app/AlertDialog;Ljava/lang/String;)V
    .registers 6

    .line 0
    const-string v0, "input_method"

    .line 1463
    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    const/4 v1, 0x1

    .line 1464
    invoke-virtual {v0, p1, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 1466
    new-instance v0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda29;

    invoke-direct {v0, p2, p1, p3}, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda29;-><init>(Landroid/app/AlertDialog;Landroid/widget/EditText;Ljava/lang/String;)V

    const-wide/16 p2, 0x1f4

    invoke-virtual {p1, v0, p2, p3}, Landroid/widget/EditText;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method synthetic lambda$showInputNames$31$com-ansub-tvhome-MainActivity(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;I)V
    .registers 6

    .line 1405
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-ne p4, v0, :cond_a

    .line 1406
    invoke-direct {p0, p2, p3}, Lcom/ansub/tvhome/MainActivity;->showInputNameEditor(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_a
    if-nez p4, :cond_e

    const/4 p1, 0x0

    goto :goto_14

    .line 1409
    :cond_e
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :goto_14
    invoke-direct {p0, p2, p1}, Lcom/ansub/tvhome/MainActivity;->setInputName(Ljava/lang/String;Ljava/lang/String;)V

    .line 1410
    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity;->focusedKey:Ljava/lang/String;

    .line 1411
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    return-void
.end method

.method synthetic lambda$showWallpapers$1$com-ansub-tvhome-MainActivity(II)Landroid/graphics/drawable/Drawable;
    .registers 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 506
    sget-object v0, Lcom/ansub/tvhome/MainActivity;->WALLPAPERS:[[I

    aget-object p2, v0, p2

    .line 507
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    sget-object v1, Landroid/graphics/drawable/GradientDrawable$Orientation;->TL_BR:Landroid/graphics/drawable/GradientDrawable$Orientation;

    const/4 v2, 0x3

    aget v2, p2, v2

    const/4 v3, 0x0

    aget v4, p2, v3

    .line 508
    invoke-static {v2, v4}, Lcom/ansub/tvhome/MainActivity;->glow(II)I

    move-result v2

    const/4 v4, 0x1

    aget v5, p2, v4

    const/4 v6, 0x4

    aget v6, p2, v6

    aget p2, p2, v3

    invoke-static {v6, p2}, Lcom/ansub/tvhome/MainActivity;->glow(II)I

    move-result p2

    filled-new-array {v2, v5, p2}, [I

    move-result-object p2

    invoke-direct {v0, v1, p2}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    .line 509
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/4 p2, 0x2

    .line 510
    invoke-direct {p0, p2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result p2

    invoke-static {v4, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    const v1, 0x26ffffff

    invoke-virtual {v0, p2, v1}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 511
    invoke-virtual {v0, p1, p1}, Landroid/graphics/drawable/GradientDrawable;->setSize(II)V

    return-object v0
.end method

.method synthetic lambda$showWallpapers$2$com-ansub-tvhome-MainActivity(I)V
    .registers 5

    .line 0
    const-string v0, "config"

    const/4 v1, 0x0

    .line 514
    invoke-virtual {p0, v0, v1}, Lcom/ansub/tvhome/MainActivity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    sget-object v1, Lcom/ansub/tvhome/MainActivity;->WALLPAPER_NAMES:[Ljava/lang/String;

    aget-object v1, v1, p1

    const-string v2, "wallpaper"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 515
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->showWallpaper(I)V

    return-void
.end method

.method public onBackPressed()V
    .registers 1

    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .registers 3

    .line 394
    invoke-super {p0, p1}, Landroid/app/Activity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 395
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p1

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->shownLocale:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_12

    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->recreate()V

    :cond_12
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .registers 14

    .line 201
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 202
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->saveConfig(Landroid/content/Intent;)Z

    .line 203
    invoke-static {}, Lcom/ansub/tvhome/MainActivity;->loadFonts()V

    .line 204
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v0, v0

    const/high16 v1, 0x44f00000    # 1920.0f

    div-float/2addr v0, v1

    iput v0, p0, Lcom/ansub/tvhome/MainActivity;->scale:F

    .line 205
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->wallpaper()I

    move-result v0

    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->showWallpaper(I)V

    .line 207
    new-instance v6, Landroid/widget/ScrollView;

    invoke-direct {v6, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    .line 208
    invoke-virtual {v6, v0}, Landroid/widget/ScrollView;->setFillViewport(Z)V

    const/4 v7, 0x0

    .line 209
    invoke-virtual {v6, v7}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    const/4 v8, 0x2

    .line 210
    invoke-virtual {v6, v8}, Landroid/widget/ScrollView;->setOverScrollMode(I)V

    .line 211
    invoke-virtual {v6, v7}, Landroid/widget/ScrollView;->setClipChildren(Z)V

    .line 212
    new-instance v1, Landroid/widget/FrameLayout;

    invoke-direct {v1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    .line 213
    invoke-virtual {v1, v7}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 214
    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v9, -0x2

    invoke-direct {v2, v3, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v1, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 216
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 217
    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 218
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    iput-object v0, p0, Lcom/ansub/tvhome/MainActivity;->shownLocale:Ljava/util/Locale;

    .line 219
    invoke-static {}, Lcom/ansub/tvhome/Strings;->datePattern()Ljava/lang/String;

    move-result-object v2

    const/16 v0, 0x1e

    .line 220
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    const v4, -0x57000001

    sget-object v5, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    move-object v0, p0

    move-object v1, v2

    invoke-direct/range {v0 .. v5}, Lcom/ansub/tvhome/MainActivity;->clock(Ljava/lang/String;Ljava/lang/String;IILandroid/graphics/Typeface;)Landroid/widget/TextClock;

    move-result-object v11

    .line 222
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->prefs()Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "clock"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "24"

    .line 223
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "H:mm"

    const-string v3, "h:mm"

    if-eqz v1, :cond_8a

    move-object v1, v2

    goto :goto_8b

    :cond_8a
    move-object v1, v3

    :goto_8b
    const-string v4, "12"

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_94

    move-object v2, v3

    :cond_94
    const/16 v0, 0xb0

    .line 224
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    const/4 v4, -0x1

    sget-object v5, Lcom/ansub/tvhome/MainActivity;->semibold:Landroid/graphics/Typeface;

    move-object v0, p0

    .line 223
    invoke-direct/range {v0 .. v5}, Lcom/ansub/tvhome/MainActivity;->clock(Ljava/lang/String;Ljava/lang/String;IILandroid/graphics/Typeface;)Landroid/widget/TextClock;

    move-result-object v0

    const v1, -0x431a9fbe    # -0.028f

    .line 225
    invoke-virtual {v0, v1}, Landroid/widget/TextClock;->setLetterSpacing(F)V

    const-string v1, "tnum"

    .line 226
    invoke-virtual {v0, v1}, Landroid/widget/TextClock;->setFontFeatureSettings(Ljava/lang/String;)V

    .line 227
    invoke-virtual {v0, v7}, Landroid/widget/TextClock;->setIncludeFontPadding(Z)V

    .line 230
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v9, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v10, v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 231
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v9, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v2, -0x14

    .line 232
    invoke-direct {p0, v2}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 233
    invoke-virtual {v10, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const/16 v0, 0x18

    .line 236
    invoke-direct {p0, v0}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v1

    const v2, -0x57000001

    sget-object v3, Lcom/ansub/tvhome/MainActivity;->regular:Landroid/graphics/Typeface;

    invoke-direct {p0, v1, v2, v3}, Lcom/ansub/tvhome/MainActivity;->text(IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    iput-object v1, p0, Lcom/ansub/tvhome/MainActivity;->moveHint:Landroid/widget/TextView;

    const-string v2, "Use the arrows to move it, then press OK"

    .line 237
    invoke-static {v2}, Lcom/ansub/tvhome/Strings;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 238
    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity;->moveHint:Landroid/widget/TextView;

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 239
    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity;->root:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity;->moveHint:Landroid/widget/TextView;

    const/16 v3, 0x60

    invoke-direct {p0, v3}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v3

    const/16 v4, 0x21c

    invoke-direct {p0, v4}, Lcom/ansub/tvhome/MainActivity;->px(I)I

    move-result v4

    invoke-static {v3, v4, v9, v9}, Lcom/ansub/tvhome/MainActivity;->at(IIII)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 241
    invoke-virtual {p0, v6}, Lcom/ansub/tvhome/MainActivity;->setContentView(Landroid/view/View;)V

    .line 243
    new-instance v1, Landroid/content/IntentFilter;

    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    const-string v2, "android.intent.action.PACKAGE_ADDED"

    .line 244
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v2, "android.intent.action.PACKAGE_REMOVED"

    .line 245
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v2, "android.intent.action.PACKAGE_CHANGED"

    .line 246
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v2, "package"

    .line 247
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 248
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v2, v3, :cond_128

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity;->packagesChanged:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v2, v1, v8}, Lcom/ansub/tvhome/MainActivity;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    goto :goto_12d

    .line 249
    :cond_128
    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity;->packagesChanged:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v2, v1}, Lcom/ansub/tvhome/MainActivity;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    :goto_12d
    const-string v1, "connectivity"

    .line 251
    invoke-virtual {p0, v1}, Lcom/ansub/tvhome/MainActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/ConnectivityManager;

    if-eqz v1, :cond_14f

    .line 253
    :try_start_137
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v2, v0, :cond_141

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->networkChanged:Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v1, v0}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    goto :goto_14f

    .line 254
    :cond_141
    new-instance v0, Landroid/net/NetworkRequest$Builder;

    invoke-direct {v0}, Landroid/net/NetworkRequest$Builder;-><init>()V

    invoke-virtual {v0}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object v0

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity;->networkChanged:Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v1, v0, v2}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_14f
    .catch Ljava/lang/Exception; {:try_start_137 .. :try_end_14f} :catch_14f

    :catch_14f
    :cond_14f
    :goto_14f
    return-void
.end method

.method protected onDestroy()V
    .registers 3

    .line 260
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->packagesChanged:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    const-string v0, "connectivity"

    .line 261
    invoke-virtual {p0, v0}, Lcom/ansub/tvhome/MainActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/net/ConnectivityManager;

    if-eqz v0, :cond_14

    .line 262
    :try_start_f
    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity;->networkChanged:Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_14} :catch_14

    .line 263
    :catch_14
    :cond_14
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    return-void
.end method

.method public onKeyLongPress(ILandroid/view/KeyEvent;)Z
    .registers 4

    const/4 v0, 0x4

    if-ne p1, v0, :cond_d

    .line 405
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->openGoogleTv(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_d

    const/4 p1, 0x1

    .line 406
    iput-boolean p1, p0, Lcom/ansub/tvhome/MainActivity;->backHeld:Z

    return p1

    .line 409
    :cond_d
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onKeyLongPress(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .registers 9

    const/4 v0, 0x4

    if-ne p1, v0, :cond_31

    .line 415
    iget-boolean v0, p0, Lcom/ansub/tvhome/MainActivity;->backHeld:Z

    const/4 v1, 0x0

    .line 416
    iput-boolean v1, p0, Lcom/ansub/tvhome/MainActivity;->backHeld:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_c

    return v1

    .line 418
    :cond_c
    invoke-virtual {p2}, Landroid/view/KeyEvent;->isTracking()Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-virtual {p2}, Landroid/view/KeyEvent;->isCanceled()Z

    move-result v0

    if-nez v0, :cond_31

    .line 419
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getEventTime()J

    move-result-wide v2

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDownTime()J

    move-result-wide v4

    sub-long/2addr v2, v4

    invoke-static {}, Landroid/view/ViewConfiguration;->getLongPressTimeout()I

    move-result v0

    int-to-long v4, v0

    cmp-long v0, v2, v4

    if-ltz v0, :cond_31

    .line 420
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->openGoogleTv(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_31

    return v1

    .line 422
    :cond_31
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method protected onNewIntent(Landroid/content/Intent;)V
    .registers 3

    .line 268
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    .line 269
    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/MainActivity;->setIntent(Landroid/content/Intent;)V

    if-eqz p1, :cond_12

    const-string v0, "clock"

    .line 271
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_12

    const/4 v0, 0x1

    goto :goto_13

    :cond_12
    const/4 v0, 0x0

    .line 272
    :goto_13
    invoke-direct {p0, p1}, Lcom/ansub/tvhome/MainActivity;->saveConfig(Landroid/content/Intent;)Z

    move-result p1

    if-eqz p1, :cond_22

    if-eqz v0, :cond_1f

    .line 273
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->recreate()V

    goto :goto_22

    .line 274
    :cond_1f
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    :cond_22
    :goto_22
    return-void
.end method

.method protected onPause()V
    .registers 3

    .line 369
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 371
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity;->homeOk:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 372
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->onHomeOk(Landroid/content/Context;)V

    return-void
.end method

.method protected onResume()V
    .registers 5

    .line 350
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 352
    iget-boolean v0, p0, Lcom/ansub/tvhome/MainActivity;->dirty:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    .line 353
    iput-boolean v1, p0, Lcom/ansub/tvhome/MainActivity;->dirty:Z

    .line 354
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->buildTiles()V

    .line 356
    :cond_d
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->refreshNetwork()V

    .line 357
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getCurrentFocus()Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_29

    .line 358
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_29

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity;->tiles:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 359
    :cond_29
    invoke-static {p0}, Lcom/ansub/tvhome/HomeButton;->onHomeResumed(Landroid/content/Context;)V

    .line 362
    invoke-virtual {p0}, Lcom/ansub/tvhome/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity;->homeOk:Ljava/lang/Runnable;

    const-wide/16 v2, 0x5dc

    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .registers 2

    .line 378
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    if-eqz p1, :cond_9

    .line 379
    invoke-direct {p0}, Lcom/ansub/tvhome/MainActivity;->refreshApps()V

    goto :goto_c

    :cond_9
    const/4 p1, 0x0

    .line 380
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity;->okDownKey:Ljava/lang/String;

    :goto_c
    return-void
.end method
