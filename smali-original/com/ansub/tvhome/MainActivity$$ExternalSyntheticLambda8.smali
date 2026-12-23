.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:Landroid/widget/TextView;

.field public final synthetic f$2:Landroid/graphics/drawable/GradientDrawable;

.field public final synthetic f$3:I


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;Landroid/widget/TextView;Landroid/graphics/drawable/GradientDrawable;I)V
    .registers 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;->f$1:Landroid/widget/TextView;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;->f$2:Landroid/graphics/drawable/GradientDrawable;

    iput p4, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;->f$3:I

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .registers 9

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;->f$1:Landroid/widget/TextView;

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;->f$2:Landroid/graphics/drawable/GradientDrawable;

    iget v3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda8;->f$3:I

    move-object v4, p1

    move v5, p2

    invoke-virtual/range {v0 .. v5}, Lcom/ansub/tvhome/MainActivity;->lambda$dropdown$27$com-ansub-tvhome-MainActivity(Landroid/widget/TextView;Landroid/graphics/drawable/GradientDrawable;ILandroid/view/View;Z)V

    return-void
.end method
