.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:Ljava/lang/String;

.field public final synthetic f$2:Landroid/graphics/drawable/GradientDrawable;


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;->f$1:Ljava/lang/String;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;->f$2:Landroid/graphics/drawable/GradientDrawable;

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .registers 6

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;->f$1:Ljava/lang/String;

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda13;->f$2:Landroid/graphics/drawable/GradientDrawable;

    invoke-virtual {v0, v1, v2, p1, p2}, Lcom/ansub/tvhome/MainActivity;->lambda$addIcon$22$com-ansub-tvhome-MainActivity(Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable;Landroid/view/View;Z)V

    return-void
.end method
