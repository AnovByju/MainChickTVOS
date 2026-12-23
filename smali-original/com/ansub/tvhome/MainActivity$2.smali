.class Lcom/ansub/tvhome/MainActivity$2;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "MainActivity.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ansub/tvhome/MainActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ansub/tvhome/MainActivity;


# direct methods
.method constructor <init>(Lcom/ansub/tvhome/MainActivity;)V
    .registers 2

    .line 190
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$2;->this$0:Lcom/ansub/tvhome/MainActivity;

    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    return-void
.end method

.method static synthetic lambda$onAvailable$0(Lcom/ansub/tvhome/MainActivity;)V
    .registers 1

    .line 191
    invoke-static {p0}, Lcom/ansub/tvhome/MainActivity;->access$200(Lcom/ansub/tvhome/MainActivity;)V

    return-void
.end method

.method static synthetic lambda$onCapabilitiesChanged$2(Lcom/ansub/tvhome/MainActivity;)V
    .registers 1

    .line 195
    invoke-static {p0}, Lcom/ansub/tvhome/MainActivity;->access$200(Lcom/ansub/tvhome/MainActivity;)V

    return-void
.end method

.method static synthetic lambda$onLost$1(Lcom/ansub/tvhome/MainActivity;)V
    .registers 1

    .line 192
    invoke-static {p0}, Lcom/ansub/tvhome/MainActivity;->access$200(Lcom/ansub/tvhome/MainActivity;)V

    return-void
.end method


# virtual methods
.method public onAvailable(Landroid/net/Network;)V
    .registers 3

    .line 191
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity$2;->this$0:Lcom/ansub/tvhome/MainActivity;

    new-instance v0, Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda1;

    invoke-direct {v0, p1}, Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda1;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    invoke-virtual {p1, v0}, Lcom/ansub/tvhome/MainActivity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V
    .registers 3

    .line 195
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity$2;->this$0:Lcom/ansub/tvhome/MainActivity;

    new-instance p2, Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda0;

    invoke-direct {p2, p1}, Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda0;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    invoke-virtual {p1, p2}, Lcom/ansub/tvhome/MainActivity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onLost(Landroid/net/Network;)V
    .registers 3

    .line 192
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity$2;->this$0:Lcom/ansub/tvhome/MainActivity;

    new-instance v0, Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda2;

    invoke-direct {v0, p1}, Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda2;-><init>(Lcom/ansub/tvhome/MainActivity;)V

    invoke-virtual {p1, v0}, Lcom/ansub/tvhome/MainActivity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
