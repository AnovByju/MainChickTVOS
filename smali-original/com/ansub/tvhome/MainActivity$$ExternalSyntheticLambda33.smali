.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:Ljava/lang/String;

.field public final synthetic f$2:Landroid/widget/EditText;

.field public final synthetic f$3:Landroid/app/AlertDialog;


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;Landroid/widget/EditText;Landroid/app/AlertDialog;)V
    .registers 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;->f$1:Ljava/lang/String;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;->f$2:Landroid/widget/EditText;

    iput-object p4, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;->f$3:Landroid/app/AlertDialog;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 5

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;->f$1:Ljava/lang/String;

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;->f$2:Landroid/widget/EditText;

    iget-object v3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda33;->f$3:Landroid/app/AlertDialog;

    invoke-virtual {v0, v1, v2, v3}, Lcom/ansub/tvhome/MainActivity;->lambda$showInputNameEditor$32$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/widget/EditText;Landroid/app/AlertDialog;)V

    return-void
.end method
