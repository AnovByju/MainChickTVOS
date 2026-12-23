.class Lcom/ansub/tvhome/MainActivity$4;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MainActivity.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ansub/tvhome/MainActivity;->tween(Landroid/view/View;Landroid/graphics/drawable/GradientDrawable;ZIIII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ansub/tvhome/MainActivity;

.field final synthetic val$a:Landroid/animation/ValueAnimator;

.field final synthetic val$v:Landroid/view/View;


# direct methods
.method constructor <init>(Lcom/ansub/tvhome/MainActivity;Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .registers 4

    .line 973
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$4;->this$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$4;->val$v:Landroid/view/View;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$4;->val$a:Landroid/animation/ValueAnimator;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .registers 3

    .line 974
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity$4;->this$0:Lcom/ansub/tvhome/MainActivity;

    invoke-static {p1}, Lcom/ansub/tvhome/MainActivity;->access$300(Lcom/ansub/tvhome/MainActivity;)Ljava/util/Map;

    move-result-object p1

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$4;->val$v:Landroid/view/View;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$4;->val$a:Landroid/animation/ValueAnimator;

    if-ne p1, v0, :cond_1b

    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity$4;->this$0:Lcom/ansub/tvhome/MainActivity;

    invoke-static {p1}, Lcom/ansub/tvhome/MainActivity;->access$300(Lcom/ansub/tvhome/MainActivity;)Ljava/util/Map;

    move-result-object p1

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$4;->val$v:Landroid/view/View;

    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1b
    return-void
.end method
