.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda7;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity$Pick;

.field public final synthetic f$1:I


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity$Pick;I)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda7;->f$0:Lcom/ansub/tvhome/MainActivity$Pick;

    iput p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda7;->f$1:I

    return-void
.end method


# virtual methods
.method public final onCancel(Landroid/content/DialogInterface;)V
    .registers 4

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda7;->f$0:Lcom/ansub/tvhome/MainActivity$Pick;

    iget v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda7;->f$1:I

    invoke-static {v0, v1, p1}, Lcom/ansub/tvhome/MainActivity;->lambda$panel$26(Lcom/ansub/tvhome/MainActivity$Pick;ILandroid/content/DialogInterface;)V

    return-void
.end method
