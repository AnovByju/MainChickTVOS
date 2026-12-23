.class final Lcom/ansub/tvhome/LineIcon;
.super Landroid/graphics/drawable/Drawable;
.source "LineIcon.java"


# static fields
.field static final BLUETOOTH:[I

.field static final ETHERNET:[I

.field static final HDMI:[I

.field static final PICTURE:[I

.field static final PLAY:[I

.field static final PLUS:[I

.field static final SETTINGS:[I

.field static final SLASH:[I

.field static final SOUND:[I

.field static final WIFI:[I

.field static final WIFI_1:[I

.field static final WIFI_2:[I


# instance fields
.field private final arc:Landroid/graphics/RectF;

.field private final ops:[I

.field private final paint:Landroid/graphics/Paint;

.field private final path:Landroid/graphics/Path;


# direct methods
.method static constructor <clinit>()V
    .registers 3

    const/16 v0, 0xa

    new-array v1, v0, [I

    .line 15
    fill-array-data v1, :array_68

    sput-object v1, Lcom/ansub/tvhome/LineIcon;->PLAY:[I

    const/16 v1, 0x19

    new-array v2, v1, [I

    .line 16
    fill-array-data v2, :array_80

    sput-object v2, Lcom/ansub/tvhome/LineIcon;->HDMI:[I

    const/16 v2, 0x20

    new-array v2, v2, [I

    .line 18
    fill-array-data v2, :array_b6

    sput-object v2, Lcom/ansub/tvhome/LineIcon;->SETTINGS:[I

    const/16 v2, 0xc

    new-array v2, v2, [I

    .line 20
    fill-array-data v2, :array_fa

    sput-object v2, Lcom/ansub/tvhome/LineIcon;->PLUS:[I

    const/16 v2, 0x16

    new-array v2, v2, [I

    .line 21
    fill-array-data v2, :array_116

    sput-object v2, Lcom/ansub/tvhome/LineIcon;->WIFI:[I

    const/16 v2, 0x10

    new-array v2, v2, [I

    .line 23
    fill-array-data v2, :array_146

    sput-object v2, Lcom/ansub/tvhome/LineIcon;->WIFI_2:[I

    new-array v0, v0, [I

    .line 24
    fill-array-data v0, :array_16a

    sput-object v0, Lcom/ansub/tvhome/LineIcon;->WIFI_1:[I

    const/4 v0, 0x6

    new-array v0, v0, [I

    .line 25
    fill-array-data v0, :array_182

    sput-object v0, Lcom/ansub/tvhome/LineIcon;->SLASH:[I

    const/16 v0, 0x12

    new-array v0, v0, [I

    .line 26
    fill-array-data v0, :array_192

    sput-object v0, Lcom/ansub/tvhome/LineIcon;->BLUETOOTH:[I

    const/16 v0, 0x1f

    new-array v0, v0, [I

    .line 27
    fill-array-data v0, :array_1ba

    sput-object v0, Lcom/ansub/tvhome/LineIcon;->SOUND:[I

    const/16 v0, 0x2b

    new-array v0, v0, [I

    .line 29
    fill-array-data v0, :array_1fc

    sput-object v0, Lcom/ansub/tvhome/LineIcon;->ETHERNET:[I

    new-array v0, v1, [I

    .line 31
    fill-array-data v0, :array_256

    sput-object v0, Lcom/ansub/tvhome/LineIcon;->PICTURE:[I

    return-void

    :array_68
    .array-data 4
        0x0
        0x3c
        0x2d
        0x1
        0x3c
        0xc3
        0x1
        0xbe
        0x78
        0x2
    .end array-data

    :array_80
    .array-data 4
        0x0
        0x1e
        0x5a
        0x1
        0xd2
        0x5a
        0x1
        0xd2
        0x82
        0x1
        0xb9
        0xa0
        0x1
        0x37
        0xa0
        0x1
        0x1e
        0x82
        0x2
        0x0
        0x50
        0x78
        0x1
        0xa0
        0x78
    .end array-data

    :array_b6
    .array-data 4
        0x0
        0x28
        0x46
        0x1
        0x8c
        0x46
        0x0
        0xb4
        0x46
        0x1
        0xc8
        0x46
        0x0
        0x28
        0xaa
        0x1
        0x3c
        0xaa
        0x0
        0x64
        0xaa
        0x1
        0xc8
        0xaa
        0x3
        0xa0
        0x46
        0x14
        0x3
        0x50
        0xaa
        0x14
    .end array-data

    :array_fa
    .array-data 4
        0x0
        0x78
        0x32
        0x1
        0x78
        0xbe
        0x0
        0x32
        0x78
        0x1
        0xbe
        0x78
    .end array-data

    :array_116
    .array-data 4
        0x4
        0x78
        0xc3
        0x87
        0xe1
        0x5a
        0x4
        0x78
        0xc3
        0x5c
        0xe1
        0x5a
        0x4
        0x78
        0xc3
        0x32
        0xe1
        0x5a
        0x3
        0x78
        0xc3
        0x4
    .end array-data

    :array_146
    .array-data 4
        0x4
        0x78
        0xc3
        0x5c
        0xe1
        0x5a
        0x4
        0x78
        0xc3
        0x32
        0xe1
        0x5a
        0x3
        0x78
        0xc3
        0x4
    .end array-data

    :array_16a
    .array-data 4
        0x4
        0x78
        0xc3
        0x32
        0xe1
        0x5a
        0x3
        0x78
        0xc3
        0x4
    .end array-data

    :array_182
    .array-data 4
        0x0
        0x32
        0x2d
        0x1
        0xbe
        0xcd
    .end array-data

    :array_192
    .array-data 4
        0x0
        0x46
        0x50
        0x1
        0xaa
        0xa0
        0x1
        0x78
        0xcd
        0x1
        0x78
        0x23
        0x1
        0xaa
        0x50
        0x1
        0x46
        0xa0
    .end array-data

    :array_1ba
    .array-data 4
        0x0
        0x23
        0x5f
        0x1
        0x4b
        0x5f
        0x1
        0x78
        0x37
        0x1
        0x78
        0xb9
        0x1
        0x4b
        0x91
        0x1
        0x23
        0x91
        0x2
        0x4
        0x78
        0x78
        0x28
        -0x2d
        0x5a
        0x4
        0x78
        0x78
        0x4e
        -0x2d
        0x5a
    .end array-data

    :array_1fc
    .array-data 4
        0x0
        0x28
        0x3c
        0x1
        0xc8
        0x3c
        0x1
        0xc8
        0xa5
        0x1
        0xa0
        0xa5
        0x1
        0xa0
        0xc3
        0x1
        0x50
        0xc3
        0x1
        0x50
        0xa5
        0x1
        0x28
        0xa5
        0x2
        0x0
        0x55
        0x3c
        0x1
        0x55
        0x64
        0x0
        0x78
        0x3c
        0x1
        0x78
        0x64
        0x0
        0x9b
        0x3c
        0x1
        0x9b
        0x64
    .end array-data

    :array_256
    .array-data 4
        0x0
        0x1e
        0x32
        0x1
        0xd2
        0x32
        0x1
        0xd2
        0xa5
        0x1
        0x1e
        0xa5
        0x2
        0x0
        0x78
        0xa5
        0x1
        0x78
        0xc8
        0x0
        0x50
        0xc8
        0x1
        0xa0
        0xc8
    .end array-data
.end method

.method constructor <init>([I)V
    .registers 4

    .line 39
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 35
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/ansub/tvhome/LineIcon;->paint:Landroid/graphics/Paint;

    .line 36
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/ansub/tvhome/LineIcon;->path:Landroid/graphics/Path;

    .line 37
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/ansub/tvhome/LineIcon;->arc:Landroid/graphics/RectF;

    .line 40
    iput-object p1, p0, Lcom/ansub/tvhome/LineIcon;->ops:[I

    .line 41
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 42
    sget-object p1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 43
    sget-object p1, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    const p1, -0x14000001

    .line 44
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .registers 10

    .line 49
    iget-object v0, p0, Lcom/ansub/tvhome/LineIcon;->ops:[I

    if-nez v0, :cond_5

    return-void

    .line 50
    :cond_5
    invoke-virtual {p0}, Lcom/ansub/tvhome/LineIcon;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x43700000    # 240.0f

    div-float/2addr v0, v1

    .line 51
    iget-object v1, p0, Lcom/ansub/tvhome/LineIcon;->paint:Landroid/graphics/Paint;

    const/high16 v2, 0x41800000    # 16.0f

    mul-float v2, v2, v0

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 52
    iget-object v1, p0, Lcom/ansub/tvhome/LineIcon;->path:Landroid/graphics/Path;

    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    const/4 v1, 0x0

    .line 53
    :goto_20
    iget-object v2, p0, Lcom/ansub/tvhome/LineIcon;->ops:[I

    array-length v3, v2

    if-ge v1, v3, :cond_ba

    .line 54
    aget v3, v2, v1

    if-eqz v3, :cond_a3

    const/4 v4, 0x1

    if-eq v3, v4, :cond_8f

    const/4 v4, 0x2

    if-eq v3, v4, :cond_87

    const/4 v4, 0x3

    if-eq v3, v4, :cond_68

    add-int/lit8 v3, v1, 0x1

    .line 60
    aget v3, v2, v3

    int-to-float v3, v3

    mul-float v3, v3, v0

    add-int/lit8 v4, v1, 0x2

    aget v4, v2, v4

    int-to-float v4, v4

    mul-float v4, v4, v0

    add-int/lit8 v5, v1, 0x3

    aget v2, v2, v5

    int-to-float v2, v2

    mul-float v2, v2, v0

    .line 61
    iget-object v5, p0, Lcom/ansub/tvhome/LineIcon;->arc:Landroid/graphics/RectF;

    sub-float v6, v3, v2

    sub-float v7, v4, v2

    add-float/2addr v3, v2

    add-float/2addr v4, v2

    invoke-virtual {v5, v6, v7, v3, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 62
    iget-object v2, p0, Lcom/ansub/tvhome/LineIcon;->path:Landroid/graphics/Path;

    iget-object v3, p0, Lcom/ansub/tvhome/LineIcon;->arc:Landroid/graphics/RectF;

    iget-object v4, p0, Lcom/ansub/tvhome/LineIcon;->ops:[I

    add-int/lit8 v5, v1, 0x4

    aget v5, v4, v5

    int-to-float v5, v5

    add-int/lit8 v6, v1, 0x5

    aget v4, v4, v6

    int-to-float v4, v4

    invoke-virtual {v2, v3, v5, v4}, Landroid/graphics/Path;->addArc(Landroid/graphics/RectF;FF)V

    add-int/lit8 v1, v1, 0x6

    goto :goto_20

    .line 58
    :cond_68
    iget-object v3, p0, Lcom/ansub/tvhome/LineIcon;->path:Landroid/graphics/Path;

    add-int/lit8 v4, v1, 0x1

    aget v4, v2, v4

    int-to-float v4, v4

    mul-float v4, v4, v0

    add-int/lit8 v5, v1, 0x2

    aget v5, v2, v5

    int-to-float v5, v5

    mul-float v5, v5, v0

    add-int/lit8 v6, v1, 0x3

    aget v2, v2, v6

    int-to-float v2, v2

    mul-float v2, v2, v0

    sget-object v6, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v3, v4, v5, v2, v6}, Landroid/graphics/Path;->addCircle(FFFLandroid/graphics/Path$Direction;)V

    add-int/lit8 v1, v1, 0x4

    goto :goto_20

    .line 57
    :cond_87
    iget-object v2, p0, Lcom/ansub/tvhome/LineIcon;->path:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->close()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_20

    .line 56
    :cond_8f
    iget-object v3, p0, Lcom/ansub/tvhome/LineIcon;->path:Landroid/graphics/Path;

    add-int/lit8 v4, v1, 0x1

    aget v4, v2, v4

    int-to-float v4, v4

    mul-float v4, v4, v0

    add-int/lit8 v5, v1, 0x2

    aget v2, v2, v5

    int-to-float v2, v2

    mul-float v2, v2, v0

    invoke-virtual {v3, v4, v2}, Landroid/graphics/Path;->lineTo(FF)V

    goto :goto_b6

    .line 55
    :cond_a3
    iget-object v3, p0, Lcom/ansub/tvhome/LineIcon;->path:Landroid/graphics/Path;

    add-int/lit8 v4, v1, 0x1

    aget v4, v2, v4

    int-to-float v4, v4

    mul-float v4, v4, v0

    add-int/lit8 v5, v1, 0x2

    aget v2, v2, v5

    int-to-float v2, v2

    mul-float v2, v2, v0

    invoke-virtual {v3, v4, v2}, Landroid/graphics/Path;->moveTo(FF)V

    :goto_b6
    add-int/lit8 v1, v1, 0x3

    goto/16 :goto_20

    .line 66
    :cond_ba
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 67
    invoke-virtual {p0}, Lcom/ansub/tvhome/LineIcon;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    iget v0, v0, Landroid/graphics/Rect;->left:I

    int-to-float v0, v0

    invoke-virtual {p0}, Lcom/ansub/tvhome/LineIcon;->getBounds()Landroid/graphics/Rect;

    move-result-object v1

    iget v1, v1, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 68
    iget-object v0, p0, Lcom/ansub/tvhome/LineIcon;->path:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/ansub/tvhome/LineIcon;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 69
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    return-void
.end method

.method public getIntrinsicHeight()I
    .registers 2

    const/16 v0, 0x2c

    return v0
.end method

.method public getIntrinsicWidth()I
    .registers 2

    const/16 v0, 0x2c

    return v0
.end method

.method public getOpacity()I
    .registers 2

    const/4 v0, -0x3

    return v0
.end method

.method public setAlpha(I)V
    .registers 3

    .line 72
    iget-object v0, p0, Lcom/ansub/tvhome/LineIcon;->paint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .registers 3

    .line 73
    iget-object v0, p0, Lcom/ansub/tvhome/LineIcon;->paint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    return-void
.end method
