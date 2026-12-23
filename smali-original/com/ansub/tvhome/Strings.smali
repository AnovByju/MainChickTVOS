.class final Lcom/ansub/tvhome/Strings;
.super Ljava/lang/Object;
.source "Strings.java"


# static fields
.field private static final EN:[Ljava/lang/String;

.field private static final LANGS:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .registers 29

    const-string v0, "Settings"

    const-string v1, "Add app"

    const-string v2, "Network"

    const-string v3, "Offline"

    const-string v4, "Sound"

    const-string v5, "Picture"

    const-string v6, "Move"

    const-string v7, "Replace"

    const-string v8, "Remove from home"

    const-string v9, "Uninstall"

    const-string v10, "App info"

    const-string v11, "Use the arrows to move it, then press OK"

    const-string v12, "Every app is already here"

    const-string v13, "Add an app"

    const-string v14, "Replace %s"

    const-string v15, "Wallpaper"

    const-string v16, "TV settings"

    const-string v17, "Brightness"

    const-string v18, "Rename"

    const-string v19, "Show hidden inputs"

    const-string v20, "TV"

    const-string v21, "Laptop"

    const-string v22, "PC"

    const-string v23, "Blu-ray"

    const-string v24, "Soundbar"

    const-string v25, "Type a name\u2026"

    .line 11
    filled-new-array/range {v0 .. v25}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ansub/tvhome/Strings;->EN:[Ljava/lang/String;

    .line 19
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lcom/ansub/tvhome/Strings;->LANGS:Ljava/util/Map;

    const-string v1, "\u0627\u0644\u0625\u0639\u062f\u0627\u062f\u0627\u062a"

    const-string v2, "\u0625\u0636\u0627\u0641\u0629 \u062a\u0637\u0628\u064a\u0642"

    const-string v3, "\u0627\u0644\u0634\u0628\u0643\u0629"

    const-string v4, "\u063a\u064a\u0631 \u0645\u062a\u0635\u0644"

    const-string v5, "\u0627\u0644\u0635\u0648\u062a"

    const-string v6, "\u0627\u0644\u0635\u0648\u0631\u0629"

    const-string v7, "\u0646\u0642\u0644"

    const-string v8, "\u0627\u0633\u062a\u0628\u062f\u0627\u0644"

    const-string v9, "\u0625\u0632\u0627\u0644\u0629 \u0645\u0646 \u0627\u0644\u0634\u0627\u0634\u0629 \u0627\u0644\u0631\u0626\u064a\u0633\u064a\u0629"

    const-string v10, "\u0625\u0644\u063a\u0627\u0621 \u0627\u0644\u062a\u062b\u0628\u064a\u062a"

    const-string v11, "\u0645\u0639\u0644\u0648\u0645\u0627\u062a \u0627\u0644\u062a\u0637\u0628\u064a\u0642"

    const-string v12, "\u0627\u0633\u062a\u062e\u062f\u0645 \u0627\u0644\u0623\u0633\u0647\u0645 \u0644\u0646\u0642\u0644\u0647\u060c \u062b\u0645 \u0627\u0636\u063a\u0637 OK"

    const-string v13, "\u0643\u0644 \u0627\u0644\u062a\u0637\u0628\u064a\u0642\u0627\u062a \u0645\u0648\u062c\u0648\u062f\u0629 \u0647\u0646\u0627"

    const-string v14, "\u0625\u0636\u0627\u0641\u0629 \u062a\u0637\u0628\u064a\u0642"

    const-string v15, "\u0627\u0633\u062a\u0628\u062f\u0627\u0644 %s"

    const-string v16, "\u0627\u0644\u062e\u0644\u0641\u064a\u0629"

    const-string v17, "\u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u062a\u0644\u0641\u0632\u064a\u0648\u0646"

    const-string v18, "\u0627\u0644\u0633\u0637\u0648\u0639"

    const-string v19, "\u0625\u0639\u0627\u062f\u0629 \u0627\u0644\u062a\u0633\u0645\u064a\u0629"

    const-string v20, "\u0625\u0638\u0647\u0627\u0631 \u0627\u0644\u0645\u062f\u062e\u0644\u0627\u062a \u0627\u0644\u0645\u062e\u0641\u064a\u0629"

    const-string v21, "\u062a\u0644\u0641\u0632\u064a\u0648\u0646"

    const-string v22, "\u062d\u0627\u0633\u0648\u0628 \u0645\u062d\u0645\u0648\u0644"

    const-string v23, "\u062d\u0627\u0633\u0648\u0628"

    const-string v24, "\u0628\u0644\u0648 \u0631\u0627\u064a"

    const-string v25, "\u0645\u0643\u0628\u0631 \u0635\u0648\u062a \u0634\u0631\u064a\u0637\u064a"

    const-string v26, "\u0627\u0643\u062a\u0628 \u0627\u0633\u0645\u064b\u0627\u2026"

    .line 21
    filled-new-array/range {v1 .. v26}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "ar"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Einstellungen"

    const-string v4, "App hinzuf\u00fcgen"

    const-string v5, "Netzwerk"

    const-string v6, "Offline"

    const-string v7, "Ton"

    const-string v8, "Bild"

    const-string v9, "Verschieben"

    const-string v10, "Ersetzen"

    const-string v11, "Vom Startbildschirm entfernen"

    const-string v12, "Deinstallieren"

    const-string v13, "App-Info"

    const-string v14, "Mit den Pfeiltasten verschieben, dann OK dr\u00fccken"

    const-string v15, "Alle Apps sind schon da"

    const-string v16, "App hinzuf\u00fcgen"

    const-string v17, "%s ersetzen"

    const-string v18, "Hintergrund"

    const-string v19, "TV-Einstellungen"

    const-string v20, "Helligkeit"

    const-string v21, "Umbenennen"

    const-string v22, "Ausgeblendete Eing\u00e4nge anzeigen"

    const-string v23, "TV"

    const-string v24, "Laptop"

    const-string v25, "PC"

    const-string v26, "Blu-ray"

    const-string v27, "Soundbar"

    const-string v28, "Namen eingeben\u2026"

    .line 27
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "de"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Ajustes"

    const-string v4, "A\u00f1adir app"

    const-string v5, "Red"

    const-string v6, "Sin conexi\u00f3n"

    const-string v7, "Sonido"

    const-string v8, "Imagen"

    const-string v9, "Mover"

    const-string v10, "Reemplazar"

    const-string v11, "Quitar del inicio"

    const-string v12, "Desinstalar"

    const-string v13, "Info. de la app"

    const-string v14, "Usa las flechas para moverla y pulsa OK"

    const-string v15, "Todas las apps ya est\u00e1n aqu\u00ed"

    const-string v16, "A\u00f1adir una app"

    const-string v17, "Reemplazar %s"

    const-string v18, "Fondo de pantalla"

    const-string v19, "Ajustes de la TV"

    const-string v20, "Brillo"

    const-string v21, "Renombrar"

    const-string v22, "Mostrar entradas ocultas"

    const-string v23, "TV"

    const-string v24, "Port\u00e1til"

    const-string v25, "PC"

    const-string v26, "Blu-ray"

    const-string v27, "Barra de sonido"

    const-string v28, "Escribe un nombre\u2026"

    .line 33
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "es"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Param\u00e8tres"

    const-string v4, "Ajouter une app"

    const-string v5, "R\u00e9seau"

    const-string v6, "Hors ligne"

    const-string v7, "Son"

    const-string v8, "Image"

    const-string v9, "D\u00e9placer"

    const-string v10, "Remplacer"

    const-string v11, "Retirer de l\'accueil"

    const-string v12, "D\u00e9sinstaller"

    const-string v13, "Infos sur l\'app"

    const-string v14, "Utilisez les fl\u00e8ches pour la d\u00e9placer, puis appuyez sur OK"

    const-string v15, "Toutes les apps sont d\u00e9j\u00e0 l\u00e0"

    const-string v16, "Ajouter une app"

    const-string v17, "Remplacer %s"

    const-string v18, "Fond d\'\u00e9cran"

    const-string v19, "Param\u00e8tres du t\u00e9l\u00e9viseur"

    const-string v20, "Luminosit\u00e9"

    const-string v21, "Renommer"

    const-string v22, "Afficher les entr\u00e9es masqu\u00e9es"

    const-string v23, "TV"

    const-string v24, "Ordinateur portable"

    const-string v25, "PC"

    const-string v26, "Blu-ray"

    const-string v27, "Barre de son"

    const-string v28, "Saisir un nom\u2026"

    .line 39
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "fr"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "\u0938\u0947\u091f\u093f\u0902\u0917\u094d\u0938"

    const-string v4, "\u0910\u092a \u091c\u094b\u0921\u093c\u0947\u0902"

    const-string v5, "\u0928\u0947\u091f\u0935\u0930\u094d\u0915"

    const-string v6, "\u0911\u092b\u093c\u0932\u093e\u0907\u0928"

    const-string v7, "\u0927\u094d\u0935\u0928\u093f"

    const-string v8, "\u091a\u093f\u0924\u094d\u0930"

    const-string v9, "\u0932\u0947 \u091c\u093e\u090f\u0901"

    const-string v10, "\u092c\u0926\u0932\u0947\u0902"

    const-string v11, "\u0939\u094b\u092e \u0938\u0947 \u0939\u091f\u093e\u090f\u0901"

    const-string v12, "\u0905\u0928\u0907\u0902\u0938\u094d\u091f\u0949\u0932 \u0915\u0930\u0947\u0902"

    const-string v13, "\u0910\u092a \u0915\u0940 \u091c\u093e\u0928\u0915\u093e\u0930\u0940"

    const-string v14, "\u0924\u0940\u0930 \u0938\u0947 \u0916\u093f\u0938\u0915\u093e\u090f\u0901, \u092b\u093f\u0930 OK \u0926\u092c\u093e\u090f\u0901"

    const-string v15, "\u0938\u092d\u0940 \u0910\u092a \u092a\u0939\u0932\u0947 \u0938\u0947 \u092f\u0939\u093e\u0901 \u0939\u0948\u0902"

    const-string v16, "\u0910\u092a \u091c\u094b\u0921\u093c\u0947\u0902"

    const-string v17, "%s \u092c\u0926\u0932\u0947\u0902"

    const-string v18, "\u0935\u0949\u0932\u092a\u0947\u092a\u0930"

    const-string v19, "\u091f\u0940\u0935\u0940 \u0938\u0947\u091f\u093f\u0902\u0917\u094d\u0938"

    const-string v20, "\u091a\u092e\u0915"

    const-string v21, "\u0928\u093e\u092e \u092c\u0926\u0932\u0947\u0902"

    const-string v22, "\u091b\u093f\u092a\u0947 \u0939\u0941\u090f \u0907\u0928\u092a\u0941\u091f \u0926\u093f\u0916\u093e\u090f\u0901"

    const-string v23, "\u091f\u0940\u0935\u0940"

    const-string v24, "\u0932\u0948\u092a\u091f\u0949\u092a"

    const-string v25, "\u092a\u0940\u0938\u0940"

    const-string v26, "\u092c\u094d\u0932\u0942-\u0930\u0947"

    const-string v27, "\u0938\u093e\u0909\u0902\u0921\u092c\u093e\u0930"

    const-string v28, "\u0928\u093e\u092e \u0932\u093f\u0916\u0947\u0902\u2026"

    .line 45
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "hi"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Setelan"

    const-string v4, "Tambah aplikasi"

    const-string v5, "Jaringan"

    const-string v6, "Offline"

    const-string v7, "Suara"

    const-string v8, "Gambar"

    const-string v9, "Pindahkan"

    const-string v10, "Ganti"

    const-string v11, "Hapus dari beranda"

    const-string v12, "Uninstal"

    const-string v13, "Info aplikasi"

    const-string v14, "Gunakan tombol panah untuk memindahkan, lalu tekan OK"

    const-string v15, "Semua aplikasi sudah ada di sini"

    const-string v16, "Tambah aplikasi"

    const-string v17, "Ganti %s"

    const-string v18, "Wallpaper"

    const-string v19, "Setelan TV"

    const-string v20, "Kecerahan"

    const-string v21, "Ubah nama"

    const-string v22, "Tampilkan input tersembunyi"

    const-string v23, "TV"

    const-string v24, "Laptop"

    const-string v25, "PC"

    const-string v26, "Blu-ray"

    const-string v27, "Soundbar"

    const-string v28, "Ketik nama\u2026"

    .line 51
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "id"

    .line 57
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "in"

    .line 58
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Impostazioni"

    const-string v4, "Aggiungi app"

    const-string v5, "Rete"

    const-string v6, "Offline"

    const-string v7, "Audio"

    const-string v8, "Immagine"

    const-string v9, "Sposta"

    const-string v10, "Sostituisci"

    const-string v11, "Rimuovi dalla home"

    const-string v12, "Disinstalla"

    const-string v13, "Info app"

    const-string v14, "Usa le frecce per spostarla, poi premi OK"

    const-string v15, "Tutte le app sono gi\u00e0 qui"

    const-string v16, "Aggiungi un\'app"

    const-string v17, "Sostituisci %s"

    const-string v18, "Sfondo"

    const-string v19, "Impostazioni TV"

    const-string v20, "Luminosit\u00e0"

    const-string v21, "Rinomina"

    const-string v22, "Mostra ingressi nascosti"

    const-string v23, "TV"

    const-string v24, "Portatile"

    const-string v25, "PC"

    const-string v26, "Blu-ray"

    const-string v27, "Soundbar"

    const-string v28, "Digita un nome\u2026"

    .line 60
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "it"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "\u8a2d\u5b9a"

    const-string v4, "\u30a2\u30d7\u30ea\u3092\u8ffd\u52a0"

    const-string v5, "\u30cd\u30c3\u30c8\u30ef\u30fc\u30af"

    const-string v6, "\u30aa\u30d5\u30e9\u30a4\u30f3"

    const-string v7, "\u30b5\u30a6\u30f3\u30c9"

    const-string v8, "\u753b\u50cf"

    const-string v9, "\u79fb\u52d5"

    const-string v10, "\u7f6e\u304d\u63db\u3048"

    const-string v11, "\u30db\u30fc\u30e0\u304b\u3089\u524a\u9664"

    const-string v12, "\u30a2\u30f3\u30a4\u30f3\u30b9\u30c8\u30fc\u30eb"

    const-string v13, "\u30a2\u30d7\u30ea\u60c5\u5831"

    const-string v14, "\u77e2\u5370\u30ad\u30fc\u3067\u79fb\u52d5\u3057\u3066\u3001OK \u3092\u62bc\u3057\u3066\u304f\u3060\u3055\u3044"

    const-string v15, "\u3059\u3079\u3066\u306e\u30a2\u30d7\u30ea\u304c\u8ffd\u52a0\u6e08\u307f\u3067\u3059"

    const-string v16, "\u30a2\u30d7\u30ea\u3092\u8ffd\u52a0"

    const-string v17, "%s \u3092\u7f6e\u304d\u63db\u3048"

    const-string v18, "\u58c1\u7d19"

    const-string v19, "\u30c6\u30ec\u30d3\u306e\u8a2d\u5b9a"

    const-string v20, "\u660e\u308b\u3055"

    const-string v21, "\u540d\u524d\u3092\u5909\u66f4"

    const-string v22, "\u975e\u8868\u793a\u306e\u5165\u529b\u3092\u8868\u793a"

    const-string v23, "\u30c6\u30ec\u30d3"

    const-string v24, "\u30ce\u30fc\u30c8\u30d1\u30bd\u30b3\u30f3"

    const-string v25, "\u30d1\u30bd\u30b3\u30f3"

    const-string v26, "\u30d6\u30eb\u30fc\u30ec\u30a4"

    const-string v27, "\u30b5\u30a6\u30f3\u30c9\u30d0\u30fc"

    const-string v28, "\u540d\u524d\u3092\u5165\u529b\u2026"

    .line 66
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "ja"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "\uc124\uc815"

    const-string v4, "\uc571 \ucd94\uac00"

    const-string v5, "\ub124\ud2b8\uc6cc\ud06c"

    const-string v6, "\uc624\ud504\ub77c\uc778"

    const-string v7, "\uc18c\ub9ac"

    const-string v8, "\ud654\uba74"

    const-string v9, "\uc774\ub3d9"

    const-string v10, "\ubc14\uafb8\uae30"

    const-string v11, "\ud648\uc5d0\uc11c \uc0ad\uc81c"

    const-string v12, "\uc81c\uac70"

    const-string v13, "\uc571 \uc815\ubcf4"

    const-string v14, "\ud654\uc0b4\ud45c\ub85c \uc62e\uae34 \ub2e4\uc74c OK\ub97c \ub204\ub974\uc138\uc694"

    const-string v15, "\ubaa8\ub4e0 \uc571\uc774 \uc774\ubbf8 \uc788\uc2b5\ub2c8\ub2e4"

    const-string v16, "\uc571 \ucd94\uac00"

    const-string v17, "%s \ubc14\uafb8\uae30"

    const-string v18, "\ubc30\uacbd\ud654\uba74"

    const-string v19, "TV \uc124\uc815"

    const-string v20, "\ubc1d\uae30"

    const-string v21, "\uc774\ub984 \ubcc0\uacbd"

    const-string v22, "\uc228\uae34 \uc785\ub825 \ud45c\uc2dc"

    const-string v23, "TV"

    const-string v24, "\ub178\ud2b8\ubd81"

    const-string v25, "PC"

    const-string v26, "\ube14\ub8e8\ub808\uc774"

    const-string v27, "\uc0ac\uc6b4\ub4dc\ubc14"

    const-string v28, "\uc774\ub984 \uc785\ub825\u2026"

    .line 72
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "ko"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Instellingen"

    const-string v4, "App toevoegen"

    const-string v5, "Netwerk"

    const-string v6, "Offline"

    const-string v7, "Geluid"

    const-string v8, "Beeld"

    const-string v9, "Verplaatsen"

    const-string v10, "Vervangen"

    const-string v11, "Van startscherm halen"

    const-string v12, "Verwijderen"

    const-string v13, "App-info"

    const-string v14, "Verplaats met de pijltjes en druk dan op OK"

    const-string v15, "Alle apps staan er al"

    const-string v16, "Een app toevoegen"

    const-string v17, "%s vervangen"

    const-string v18, "Achtergrond"

    const-string v19, "Tv-instellingen"

    const-string v20, "Helderheid"

    const-string v21, "Naam wijzigen"

    const-string v22, "Verborgen ingangen tonen"

    const-string v23, "TV"

    const-string v24, "Laptop"

    const-string v25, "PC"

    const-string v26, "Blu-ray"

    const-string v27, "Soundbar"

    const-string v28, "Typ een naam\u2026"

    .line 78
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "nl"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Ustawienia"

    const-string v4, "Dodaj aplikacj\u0119"

    const-string v5, "Sie\u0107"

    const-string v6, "Offline"

    const-string v7, "D\u017awi\u0119k"

    const-string v8, "Obraz"

    const-string v9, "Przenie\u015b"

    const-string v10, "Zamie\u0144"

    const-string v11, "Usu\u0144 z ekranu g\u0142\u00f3wnego"

    const-string v12, "Odinstaluj"

    const-string v13, "Informacje o aplikacji"

    const-string v14, "Przesu\u0144 strza\u0142kami, potem naci\u015bnij OK"

    const-string v15, "Wszystkie aplikacje ju\u017c tu s\u0105"

    const-string v16, "Dodaj aplikacj\u0119"

    const-string v17, "Zamie\u0144 %s"

    const-string v18, "Tapeta"

    const-string v19, "Ustawienia telewizora"

    const-string v20, "Jasno\u015b\u0107"

    const-string v21, "Zmie\u0144 nazw\u0119"

    const-string v22, "Poka\u017c ukryte wej\u015bcia"

    const-string v23, "Telewizor"

    const-string v24, "Laptop"

    const-string v25, "Komputer"

    const-string v26, "Blu-ray"

    const-string v27, "Soundbar"

    const-string v28, "Wpisz nazw\u0119\u2026"

    .line 84
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "pl"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Configura\u00e7\u00f5es"

    const-string v4, "Adicionar app"

    const-string v5, "Rede"

    const-string v6, "Sem conex\u00e3o"

    const-string v7, "Som"

    const-string v8, "Imagem"

    const-string v9, "Mover"

    const-string v10, "Substituir"

    const-string v11, "Remover do in\u00edcio"

    const-string v12, "Desinstalar"

    const-string v13, "Informa\u00e7\u00f5es do app"

    const-string v14, "Use as setas para mover e depois aperte OK"

    const-string v15, "Todos os apps j\u00e1 est\u00e3o aqui"

    const-string v16, "Adicionar um app"

    const-string v17, "Substituir %s"

    const-string v18, "Plano de fundo"

    const-string v19, "Configura\u00e7\u00f5es da TV"

    const-string v20, "Brilho"

    const-string v21, "Renomear"

    const-string v22, "Mostrar entradas ocultas"

    const-string v23, "TV"

    const-string v24, "Notebook"

    const-string v25, "PC"

    const-string v26, "Blu-ray"

    const-string v27, "Barra de som"

    const-string v28, "Digite um nome\u2026"

    .line 90
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "pt"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438"

    const-string v4, "\u0414\u043e\u0431\u0430\u0432\u0438\u0442\u044c"

    const-string v5, "\u0421\u0435\u0442\u044c"

    const-string v6, "\u041d\u0435\u0442 \u0441\u0435\u0442\u0438"

    const-string v7, "\u0417\u0432\u0443\u043a"

    const-string v8, "\u0418\u0437\u043e\u0431\u0440\u0430\u0436\u0435\u043d\u0438\u0435"

    const-string v9, "\u041f\u0435\u0440\u0435\u043c\u0435\u0441\u0442\u0438\u0442\u044c"

    const-string v10, "\u0417\u0430\u043c\u0435\u043d\u0438\u0442\u044c"

    const-string v11, "\u0423\u0431\u0440\u0430\u0442\u044c \u0441 \u0433\u043b\u0430\u0432\u043d\u043e\u0433\u043e \u044d\u043a\u0440\u0430\u043d\u0430"

    const-string v12, "\u0423\u0434\u0430\u043b\u0438\u0442\u044c"

    const-string v13, "\u041e \u043f\u0440\u0438\u043b\u043e\u0436\u0435\u043d\u0438\u0438"

    const-string v14, "\u041f\u0435\u0440\u0435\u043c\u0435\u0449\u0430\u0439\u0442\u0435 \u0441\u0442\u0440\u0435\u043b\u043a\u0430\u043c\u0438, \u0437\u0430\u0442\u0435\u043c \u043d\u0430\u0436\u043c\u0438\u0442\u0435 OK"

    const-string v15, "\u0412\u0441\u0435 \u043f\u0440\u0438\u043b\u043e\u0436\u0435\u043d\u0438\u044f \u0443\u0436\u0435 \u0437\u0434\u0435\u0441\u044c"

    const-string v16, "\u0414\u043e\u0431\u0430\u0432\u0438\u0442\u044c \u043f\u0440\u0438\u043b\u043e\u0436\u0435\u043d\u0438\u0435"

    const-string v17, "\u0417\u0430\u043c\u0435\u043d\u0438\u0442\u044c %s"

    const-string v18, "\u041e\u0431\u043e\u0438"

    const-string v19, "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u0442\u0435\u043b\u0435\u0432\u0438\u0437\u043e\u0440\u0430"

    const-string v20, "\u042f\u0440\u043a\u043e\u0441\u0442\u044c"

    const-string v21, "\u041f\u0435\u0440\u0435\u0438\u043c\u0435\u043d\u043e\u0432\u0430\u0442\u044c"

    const-string v22, "\u041f\u043e\u043a\u0430\u0437\u0430\u0442\u044c \u0441\u043a\u0440\u044b\u0442\u044b\u0435 \u0432\u0445\u043e\u0434\u044b"

    const-string v23, "\u0422\u0435\u043b\u0435\u0432\u0438\u0437\u043e\u0440"

    const-string v24, "\u041d\u043e\u0443\u0442\u0431\u0443\u043a"

    const-string v25, "\u041f\u041a"

    const-string v26, "Blu-ray"

    const-string v27, "\u0421\u0430\u0443\u043d\u0434\u0431\u0430\u0440"

    const-string v28, "\u0412\u0432\u0435\u0434\u0438\u0442\u0435 \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435\u2026"

    .line 96
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "ru"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Ayarlar"

    const-string v4, "Uygulama ekle"

    const-string v5, "A\u011f"

    const-string v6, "\u00c7evrimd\u0131\u015f\u0131"

    const-string v7, "Ses"

    const-string v8, "G\u00f6r\u00fcnt\u00fc"

    const-string v9, "Ta\u015f\u0131"

    const-string v10, "De\u011fi\u015ftir"

    const-string v11, "Ana ekrandan kald\u0131r"

    const-string v12, "Kald\u0131r"

    const-string v13, "Uygulama bilgisi"

    const-string v14, "Ok tu\u015flar\u0131yla ta\u015f\u0131y\u0131n, sonra OK\'e bas\u0131n"

    const-string v15, "T\u00fcm uygulamalar zaten burada"

    const-string v16, "Uygulama ekle"

    const-string v17, "De\u011fi\u015ftir: %s"

    const-string v18, "Duvar ka\u011f\u0131d\u0131"

    const-string v19, "TV ayarlar\u0131"

    const-string v20, "Parlakl\u0131k"

    const-string v21, "Yeniden adland\u0131r"

    const-string v22, "Gizli giri\u015fleri g\u00f6ster"

    const-string v23, "TV"

    const-string v24, "Diz\u00fcst\u00fc bilgisayar"

    const-string v25, "PC"

    const-string v26, "Blu-ray"

    const-string v27, "Soundbar"

    const-string v28, "Bir ad yaz\u0131n\u2026"

    .line 102
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "tr"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "\u041d\u0430\u043b\u0430\u0448\u0442\u0443\u0432\u0430\u043d\u043d\u044f"

    const-string v4, "\u0414\u043e\u0434\u0430\u0442\u0438 \u0434\u043e\u0434\u0430\u0442\u043e\u043a"

    const-string v5, "\u041c\u0435\u0440\u0435\u0436\u0430"

    const-string v6, "\u041e\u0444\u043b\u0430\u0439\u043d"

    const-string v7, "\u0417\u0432\u0443\u043a"

    const-string v8, "\u0417\u043e\u0431\u0440\u0430\u0436\u0435\u043d\u043d\u044f"

    const-string v9, "\u041f\u0435\u0440\u0435\u043c\u0456\u0441\u0442\u0438\u0442\u0438"

    const-string v10, "\u0417\u0430\u043c\u0456\u043d\u0438\u0442\u0438"

    const-string v11, "\u041f\u0440\u0438\u0431\u0440\u0430\u0442\u0438 \u0437 \u0433\u043e\u043b\u043e\u0432\u043d\u043e\u0433\u043e \u0435\u043a\u0440\u0430\u043d\u0430"

    const-string v12, "\u0412\u0438\u0434\u0430\u043b\u0438\u0442\u0438"

    const-string v13, "\u0406\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0456\u044f \u043f\u0440\u043e \u0434\u043e\u0434\u0430\u0442\u043e\u043a"

    const-string v14, "\u041f\u0435\u0440\u0435\u043c\u0456\u0449\u0443\u0439\u0442\u0435 \u0441\u0442\u0440\u0456\u043b\u043a\u0430\u043c\u0438, \u0430 \u043f\u043e\u0442\u0456\u043c \u043d\u0430\u0442\u0438\u0441\u043d\u0456\u0442\u044c OK"

    const-string v15, "\u0423\u0441\u0456 \u0434\u043e\u0434\u0430\u0442\u043a\u0438 \u0432\u0436\u0435 \u0442\u0443\u0442"

    const-string v16, "\u0414\u043e\u0434\u0430\u0442\u0438 \u0434\u043e\u0434\u0430\u0442\u043e\u043a"

    const-string v17, "\u0417\u0430\u043c\u0456\u043d\u0438\u0442\u0438 %s"

    const-string v18, "\u0428\u043f\u0430\u043b\u0435\u0440\u0438"

    const-string v19, "\u041d\u0430\u043b\u0430\u0448\u0442\u0443\u0432\u0430\u043d\u043d\u044f \u0442\u0435\u043b\u0435\u0432\u0456\u0437\u043e\u0440\u0430"

    const-string v20, "\u042f\u0441\u043a\u0440\u0430\u0432\u0456\u0441\u0442\u044c"

    const-string v21, "\u041f\u0435\u0440\u0435\u0439\u043c\u0435\u043d\u0443\u0432\u0430\u0442\u0438"

    const-string v22, "\u041f\u043e\u043a\u0430\u0437\u0430\u0442\u0438 \u043f\u0440\u0438\u0445\u043e\u0432\u0430\u043d\u0456 \u0432\u0445\u043e\u0434\u0438"

    const-string v23, "\u0422\u0435\u043b\u0435\u0432\u0456\u0437\u043e\u0440"

    const-string v24, "\u041d\u043e\u0443\u0442\u0431\u0443\u043a"

    const-string v25, "\u041f\u041a"

    const-string v26, "Blu-ray"

    const-string v27, "\u0421\u0430\u0443\u043d\u0434\u0431\u0430\u0440"

    const-string v28, "\u0412\u0432\u0435\u0434\u0456\u0442\u044c \u043d\u0430\u0437\u0432\u0443\u2026"

    .line 108
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "uk"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "\u8bbe\u7f6e"

    const-string v4, "\u6dfb\u52a0\u5e94\u7528"

    const-string v5, "\u7f51\u7edc"

    const-string v6, "\u672a\u8054\u7f51"

    const-string v7, "\u58f0\u97f3"

    const-string v8, "\u56fe\u50cf"

    const-string v9, "\u79fb\u52a8"

    const-string v10, "\u66ff\u6362"

    const-string v11, "\u4ece\u4e3b\u5c4f\u5e55\u79fb\u9664"

    const-string v12, "\u5378\u8f7d"

    const-string v13, "\u5e94\u7528\u4fe1\u606f"

    const-string v14, "\u7528\u65b9\u5411\u952e\u79fb\u52a8\uff0c\u7136\u540e\u6309 OK"

    const-string v15, "\u6240\u6709\u5e94\u7528\u90fd\u5df2\u5728\u8fd9\u91cc"

    const-string v16, "\u6dfb\u52a0\u5e94\u7528"

    const-string v17, "\u66ff\u6362 %s"

    const-string v18, "\u58c1\u7eb8"

    const-string v19, "\u7535\u89c6\u8bbe\u7f6e"

    const-string v20, "\u4eae\u5ea6"

    const-string v21, "\u91cd\u547d\u540d"

    const-string v22, "\u663e\u793a\u9690\u85cf\u7684\u8f93\u5165"

    const-string v23, "\u7535\u89c6"

    const-string v24, "\u7b14\u8bb0\u672c\u7535\u8111"

    const-string v25, "\u7535\u8111"

    const-string v26, "\u84dd\u5149"

    const-string v27, "\u6761\u5f62\u97f3\u7bb1"

    const-string v28, "\u8f93\u5165\u540d\u79f0\u2026"

    .line 114
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "zh"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "\u8a2d\u5b9a"

    const-string v4, "\u65b0\u589e\u61c9\u7528\u7a0b\u5f0f"

    const-string v5, "\u7db2\u8def"

    const-string v6, "\u96e2\u7dda"

    const-string v7, "\u97f3\u6548"

    const-string v8, "\u5f71\u50cf"

    const-string v9, "\u79fb\u52d5"

    const-string v10, "\u53d6\u4ee3"

    const-string v11, "\u5f9e\u4e3b\u756b\u9762\u79fb\u9664"

    const-string v12, "\u89e3\u9664\u5b89\u88dd"

    const-string v13, "\u61c9\u7528\u7a0b\u5f0f\u8cc7\u8a0a"

    const-string v14, "\u4f7f\u7528\u65b9\u5411\u9375\u79fb\u52d5\uff0c\u7136\u5f8c\u6309 OK"

    const-string v15, "\u6240\u6709\u61c9\u7528\u7a0b\u5f0f\u90fd\u5df2\u5728\u9019\u88e1"

    const-string v16, "\u65b0\u589e\u61c9\u7528\u7a0b\u5f0f"

    const-string v17, "\u53d6\u4ee3 %s"

    const-string v18, "\u684c\u5e03"

    const-string v19, "\u96fb\u8996\u8a2d\u5b9a"

    const-string v20, "\u4eae\u5ea6"

    const-string v21, "\u91cd\u65b0\u547d\u540d"

    const-string v22, "\u986f\u793a\u96b1\u85cf\u7684\u8f38\u5165"

    const-string v23, "\u96fb\u8996"

    const-string v24, "\u7b46\u8a18\u578b\u96fb\u8166"

    const-string v25, "\u96fb\u8166"

    const-string v26, "\u85cd\u5149"

    const-string v27, "\u8072\u9738"

    const-string v28, "\u8f38\u5165\u540d\u7a31\u2026"

    .line 120
    filled-new-array/range {v3 .. v28}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "zh-TW"

    .line 126
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "zh-HK"

    .line 127
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "zh-MO"

    .line 128
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 131
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static datePattern()Ljava/lang/String;
    .registers 2

    const-string v0, "en"

    .line 155
    invoke-static {}, Lcom/ansub/tvhome/Strings;->lang()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    const-string v0, "EEEE, d MMMM"

    return-object v0

    .line 156
    :cond_f
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    const-string v1, "EEEEdMMMM"

    invoke-static {v0, v1}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static lang()Ljava/lang/String;
    .registers 1

    .line 133
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static t(Ljava/lang/String;)Ljava/lang/String;
    .registers 6

    .line 137
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    .line 138
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "-"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 140
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "zh"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_48

    const-string v2, "Hant"

    .line 141
    invoke-virtual {v0}, Ljava/util/Locale;->getScript()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3b

    const-string v1, "zh-TW"

    goto :goto_48

    :cond_3b
    const-string v2, "Hans"

    .line 142
    invoke-virtual {v0}, Ljava/util/Locale;->getScript()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_48

    move-object v1, v3

    .line 144
    :cond_48
    :goto_48
    sget-object v2, Lcom/ansub/tvhome/Strings;->LANGS:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    if-nez v1, :cond_5d

    .line 145
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, [Ljava/lang/String;

    :cond_5d
    if-nez v1, :cond_60

    return-object p0

    :cond_60
    const/4 v0, 0x0

    .line 148
    :goto_61
    sget-object v2, Lcom/ansub/tvhome/Strings;->EN:[Ljava/lang/String;

    array-length v3, v2

    if-ge v0, v3, :cond_77

    .line 149
    aget-object v2, v2, v0

    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_74

    array-length v2, v1

    if-ge v0, v2, :cond_73

    aget-object p0, v1, v0

    :cond_73
    return-object p0

    :cond_74
    add-int/lit8 v0, v0, 0x1

    goto :goto_61

    :cond_77
    return-object p0
.end method
