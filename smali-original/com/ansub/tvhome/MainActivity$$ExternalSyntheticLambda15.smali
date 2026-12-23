.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:Ljava/lang/String;

.field public final synthetic f$2:Landroid/graphics/drawable/GradientDrawable;

.field public final synthetic f$3:Z

.field public final synthetic f$4:Landroid/widget/TextView;


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable;ZLandroid/widget/TextView;)V
    .registers 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$1:Ljava/lang/String;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$2:Landroid/graphics/drawable/GradientDrawable;

    iput-boolean p4, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$3:Z

    iput-object p5, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$4:Landroid/widget/TextView;

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .registers 10

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$1:Ljava/lang/String;

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$2:Landroid/graphics/drawable/GradientDrawable;

    iget-boolean v3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$3:Z

    iget-object v4, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda15;->f$4:Landroid/widget/TextView;

    move-object v5, p1

    move v6, p2

    invoke-virtual/range {v0 .. v6}, Lcom/ansub/tvhome/MainActivity;->lambda$addTile$15$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable;ZLandroid/widget/TextView;Landroid/view/View;Z)V

    return-void
.end method
