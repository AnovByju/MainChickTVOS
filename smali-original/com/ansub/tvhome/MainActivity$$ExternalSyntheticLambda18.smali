.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda18;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;Ljava/lang/String;)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda18;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda18;->f$1:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 3

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda18;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda18;->f$1:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/ansub/tvhome/MainActivity;->lambda$addTile$18$com-ansub-tvhome-MainActivity(Ljava/lang/String;)V

    return-void
.end method
