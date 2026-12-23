.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:Z

.field public final synthetic f$1:Landroid/app/Dialog;

.field public final synthetic f$2:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(ZLandroid/app/Dialog;Ljava/lang/Runnable;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;->f$0:Z

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;->f$1:Landroid/app/Dialog;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;->f$2:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 5

    iget-boolean v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;->f$0:Z

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;->f$1:Landroid/app/Dialog;

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda11;->f$2:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2, p1}, Lcom/ansub/tvhome/MainActivity;->lambda$ccTile$7(ZLandroid/app/Dialog;Ljava/lang/Runnable;Landroid/view/View;)V

    return-void
.end method
