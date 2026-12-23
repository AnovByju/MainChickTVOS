.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/ansub/tvhome/MainActivity$Pick;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:I

.field public final synthetic f$2:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;ILjava/util/List;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;->f$1:I

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;->f$2:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final at(I)V
    .registers 5

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;->f$1:I

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda27;->f$2:Ljava/util/List;

    invoke-virtual {v0, v1, v2, p1}, Lcom/ansub/tvhome/MainActivity;->lambda$showAddMenu$40$com-ansub-tvhome-MainActivity(ILjava/util/List;I)V

    return-void
.end method
