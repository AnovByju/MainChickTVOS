.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/ansub/tvhome/MainActivity$Pick;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:Ljava/lang/String;

.field public final synthetic f$2:I

.field public final synthetic f$3:Z


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;IZ)V
    .registers 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;->f$1:Ljava/lang/String;

    iput p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;->f$2:I

    iput-boolean p4, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;->f$3:Z

    return-void
.end method


# virtual methods
.method public final at(I)V
    .registers 6

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;->f$1:Ljava/lang/String;

    iget v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;->f$2:I

    iget-boolean v3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda32;->f$3:Z

    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/ansub/tvhome/MainActivity;->lambda$showEditMenu$29$com-ansub-tvhome-MainActivity(Ljava/lang/String;IZI)V

    return-void
.end method
