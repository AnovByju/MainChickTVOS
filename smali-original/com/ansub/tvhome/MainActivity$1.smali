.class Lcom/ansub/tvhome/MainActivity$1;
.super Landroid/content/BroadcastReceiver;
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

    .line 179
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$1;->this$0:Lcom/ansub/tvhome/MainActivity;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .registers 3

    .line 181
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity$1;->this$0:Lcom/ansub/tvhome/MainActivity;

    const/4 p2, 0x1

    invoke-static {p1, p2}, Lcom/ansub/tvhome/MainActivity;->access$002(Lcom/ansub/tvhome/MainActivity;Z)Z

    .line 182
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity$1;->this$0:Lcom/ansub/tvhome/MainActivity;

    invoke-static {p1}, Lcom/ansub/tvhome/MainActivity;->access$100(Lcom/ansub/tvhome/MainActivity;)V

    return-void
.end method
