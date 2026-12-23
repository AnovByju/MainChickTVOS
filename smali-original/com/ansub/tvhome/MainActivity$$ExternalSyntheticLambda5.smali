.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic f$0:I

.field public final synthetic f$1:I

.field public final synthetic f$2:Landroid/graphics/drawable/GradientDrawable;

.field public final synthetic f$3:I

.field public final synthetic f$4:I


# direct methods
.method public synthetic constructor <init>(IILandroid/graphics/drawable/GradientDrawable;II)V
    .registers 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$0:I

    iput p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$1:I

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$2:Landroid/graphics/drawable/GradientDrawable;

    iput p4, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$3:I

    iput p5, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$4:I

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .registers 8

    iget v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$0:I

    iget v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$1:I

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$2:Landroid/graphics/drawable/GradientDrawable;

    iget v3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$3:I

    iget v4, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda5;->f$4:I

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lcom/ansub/tvhome/MainActivity;->lambda$tween$21(IILandroid/graphics/drawable/GradientDrawable;IILandroid/animation/ValueAnimator;)V

    return-void
.end method
