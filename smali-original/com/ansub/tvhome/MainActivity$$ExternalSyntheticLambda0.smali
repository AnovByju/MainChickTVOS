.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/ansub/tvhome/MainActivity$Icon;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:I


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;I)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda0;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda0;->f$1:I

    return-void
.end method


# virtual methods
.method public final at(I)Landroid/graphics/drawable/Drawable;
    .registers 4

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda0;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda0;->f$1:I

    invoke-virtual {v0, v1, p1}, Lcom/ansub/tvhome/MainActivity;->lambda$showWallpapers$1$com-ansub-tvhome-MainActivity(II)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method
