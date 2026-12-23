.class Lcom/ansub/tvhome/MainActivity$5;
.super Landroid/widget/BaseAdapter;
.source "MainActivity.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ansub/tvhome/MainActivity;->panel(Ljava/lang/String;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Icon;IILcom/ansub/tvhome/MainActivity$Pick;Lcom/ansub/tvhome/MainActivity$Pick;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ansub/tvhome/MainActivity;

.field final synthetic val$icon:Lcom/ansub/tvhome/MainActivity$Icon;

.field final synthetic val$icons:[Landroid/graphics/drawable/Drawable;

.field final synthetic val$labels:Ljava/util/List;

.field final synthetic val$size:I


# direct methods
.method constructor <init>(Lcom/ansub/tvhome/MainActivity;Ljava/util/List;Lcom/ansub/tvhome/MainActivity$Icon;[Landroid/graphics/drawable/Drawable;I)V
    .registers 6

    .line 1245
    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$5;->this$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$5;->val$labels:Ljava/util/List;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$5;->val$icon:Lcom/ansub/tvhome/MainActivity$Icon;

    iput-object p4, p0, Lcom/ansub/tvhome/MainActivity$5;->val$icons:[Landroid/graphics/drawable/Drawable;

    iput p5, p0, Lcom/ansub/tvhome/MainActivity$5;->val$size:I

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public getCount()I
    .registers 2

    .line 1246
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$5;->val$labels:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .registers 3

    .line 1247
    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$5;->val$labels:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getItemId(I)J
    .registers 4

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .registers 8

    if-eqz p2, :cond_5

    .line 1250
    check-cast p2, Landroid/widget/TextView;

    goto :goto_18

    :cond_5
    iget-object p2, p0, Lcom/ansub/tvhome/MainActivity$5;->this$0:Lcom/ansub/tvhome/MainActivity;

    const/16 p3, 0x1e

    invoke-static {p2, p3}, Lcom/ansub/tvhome/MainActivity;->access$400(Lcom/ansub/tvhome/MainActivity;I)I

    move-result p3

    const v0, -0x19000001

    invoke-static {}, Lcom/ansub/tvhome/MainActivity;->access$500()Landroid/graphics/Typeface;

    move-result-object v1

    invoke-static {p2, p3, v0, v1}, Lcom/ansub/tvhome/MainActivity;->access$600(Lcom/ansub/tvhome/MainActivity;IILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object p2

    .line 1251
    :goto_18
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity$5;->val$labels:Ljava/util/List;

    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/CharSequence;

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 p3, 0x1

    .line 1252
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 1253
    sget-object p3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    const/16 p3, 0x10

    .line 1254
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setGravity(I)V

    .line 1255
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity$5;->this$0:Lcom/ansub/tvhome/MainActivity;

    const/16 v0, 0x58

    invoke-static {p3, v0}, Lcom/ansub/tvhome/MainActivity;->access$400(Lcom/ansub/tvhome/MainActivity;I)I

    move-result p3

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 1256
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity$5;->this$0:Lcom/ansub/tvhome/MainActivity;

    const/16 v0, 0x18

    invoke-static {p3, v0}, Lcom/ansub/tvhome/MainActivity;->access$400(Lcom/ansub/tvhome/MainActivity;I)I

    move-result p3

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$5;->this$0:Lcom/ansub/tvhome/MainActivity;

    invoke-static {v1, v0}, Lcom/ansub/tvhome/MainActivity;->access$400(Lcom/ansub/tvhome/MainActivity;I)I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p2, p3, v2, v1, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 1257
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity$5;->val$icon:Lcom/ansub/tvhome/MainActivity$Icon;

    if-eqz p3, :cond_71

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$5;->val$icons:[Landroid/graphics/drawable/Drawable;

    aget-object v3, v1, p1

    if-nez v3, :cond_71

    .line 1258
    :try_start_58
    invoke-interface {p3, p1}, Lcom/ansub/tvhome/MainActivity$Icon;->at(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    aput-object p3, v1, p1
    :try_end_5e
    .catch Ljava/lang/Exception; {:try_start_58 .. :try_end_5e} :catch_5f

    goto :goto_68

    .line 1259
    :catch_5f
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity$5;->val$icons:[Landroid/graphics/drawable/Drawable;

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    aput-object v1, p3, p1

    .line 1260
    :goto_68
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity$5;->val$icons:[Landroid/graphics/drawable/Drawable;

    aget-object p3, p3, p1

    iget v1, p0, Lcom/ansub/tvhome/MainActivity$5;->val$size:I

    invoke-virtual {p3, v2, v2, v1, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 1262
    :cond_71
    iget-object p3, p0, Lcom/ansub/tvhome/MainActivity$5;->val$icons:[Landroid/graphics/drawable/Drawable;

    aget-object p1, p3, p1

    const/4 p3, 0x0

    invoke-virtual {p2, p1, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 1263
    iget-object p1, p0, Lcom/ansub/tvhome/MainActivity$5;->this$0:Lcom/ansub/tvhome/MainActivity;

    invoke-static {p1, v0}, Lcom/ansub/tvhome/MainActivity;->access$400(Lcom/ansub/tvhome/MainActivity;I)I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    return-object p2
.end method
