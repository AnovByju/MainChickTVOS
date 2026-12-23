.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:Ljava/lang/String;

.field public final synthetic f$2:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;Ljava/lang/Runnable;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;->f$1:Ljava/lang/String;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;->f$2:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .registers 10

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;->f$1:Ljava/lang/String;

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda21;->f$2:Ljava/lang/Runnable;

    move-object v3, p1

    move v4, p2

    move-object v5, p3

    invoke-virtual/range {v0 .. v5}, Lcom/ansub/tvhome/MainActivity;->lambda$addTile$20$com-ansub-tvhome-MainActivity(Ljava/lang/String;Ljava/lang/Runnable;Landroid/view/View;ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
