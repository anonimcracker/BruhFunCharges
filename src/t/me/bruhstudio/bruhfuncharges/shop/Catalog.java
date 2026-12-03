package t.me.bruhstudio.bruhfuncharges.shop;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfuncharges.config.Conf;
import t.me.bruhstudio.bruhfuncharges.settings.SettingsAccess;
import t.me.bruhstudio.bruhfuncharges.storage.SqlFiles;

public final class Catalog {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private final JavaPlugin plugin;
   private final Map<String, Product> products = new LinkedHashMap<>();
   private static String[] _c_113a4e;
   private static byte[][] _b_70c5d0;

   public Catalog(JavaPlugin var1) {
      this.plugin = var1;
   }

   public void load() {
      this._native_api_15();
   }

   private Product read(String var1, Conf var2) {
      return this._native_api_16(var1, var2);
   }

   private Product.Gear readGear(Conf var1) {
      return this._native_api_17(var1);
   }

   private static Map<String, Object> cast(Map<?, ?> var0) {
      return _native_api_18(var0);
   }

   @Nullable
   public Product get(String var1) {
      return this._native_api_19(var1);
   }

   public Map<String, Product> all() {
      return this._native_api_20();
   }

   public List<String> limitedIds() {
      return this._native_api_21();
   }

   private static void _sec_8a5c6d() {
   }

   static {
      _native_clinit_22();
   }

   private static String _str_24729e(int var0, int var1) {
      String var2 = _c_113a4e[var0];
      switch (var2 != null ? -475982291 : 1126071700) {
         case -475982291:
            return var2;
         case 1126071700:
            byte[] var3 = _b_70c5d0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -34,
               59,
               -74,
               -123,
               2,
               -100,
               104,
               -84,
               -32,
               -63,
               -105,
               -15,
               -106,
               -114,
               109,
               6,
               -97,
               -128,
               85,
               -38,
               -22,
               -115,
               -42,
               -81,
               6,
               7,
               67,
               -53,
               62,
               41,
               -64,
               87
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1214035559 : -1337572487) {
                  case -1337572487:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_113a4e[var0] = var7;
                     return var7;
                  case -1214035559:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1029279808) {
                        case 1029279808:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_70c5d0[0] = new byte[]{99, -71, 127, -85, -62, 15, -93, -98};
      _b_70c5d0[1] = new byte[]{114, -93, 72, 48, -127, 29};
      _b_70c5d0[2] = new byte[]{-56, 40, 17};
      _b_70c5d0[3] = new byte[]{127, -93, -50};
      _b_70c5d0[4] = new byte[]{-8, -96, -92, -41};
      _b_70c5d0[5] = new byte[]{124, 108, 117, -83, -128, -54, -81};
      _b_70c5d0[6] = new byte[]{-76, 36, 56, 25, 86, -125, -25};
      _b_70c5d0[7] = new byte[]{56, 3, -6, -8, -103, -75, 38, -51, 111, -79};
      _b_70c5d0[8] = new byte[]{23, -69, -54, 88};
      _b_70c5d0[9] = new byte[]{-111, -113, -114, 57, 111, 41, 89, 14};
      _b_70c5d0[10] = new byte[]{120, -113, 83, -110, -101, 57};
      _b_70c5d0[11] = new byte[]{-23, 122, 7, 123, 4};
      _b_70c5d0[12] = new byte[]{-88, -85, -26, -59};
      _b_70c5d0[13] = new byte[]{24, 112, -88, -80, -15};
      _b_70c5d0[14] = new byte[]{-73, 104, 116, 21, 83};
   }

   private static void _str_chunk_1() {
      _b_70c5d0[15] = new byte[]{126, -15, 55, -5, -31, 67, -30, -34, 15, 80, 27, -114, 108, 85};
      _b_70c5d0[16] = new byte[]{-34, 99, 16, 81, 26, -64, -102, 120, -32, -116, 32, 43, -118, -34, -53, -62, -47, -33, -26, 14, -24, -63, 118, 119};
      _b_70c5d0[17] = new byte[]{62, -92, -51, 47, -95, 17, 5, 4, 93};
      _b_70c5d0[18] = new byte[]{65, -37, -110, -95, -46, 113, 79};
      _b_70c5d0[19] = new byte[]{93, 46, 109, 4, -107};
      _b_70c5d0[20] = new byte[]{41, -33, 49, -17, -11, 121};
   }

   private void _native_api_15() {
      switch ((5370 * 5371 & 1) != 0 ? 25681575 : -280465593) {
         case -280465593:
            File var1 = new File(
               this.plugin.getDataFolder(),
               new String(
                  new char[]{
                     (char)('쪽' ^ '쫮'),
                     (char)(9074 ^ 8986),
                     (char)(11262 ^ 11153),
                     (char)(17067 ^ 17115),
                     (char)(11384 ^ 11350),
                     (char)('퐇' ^ '푾'),
                     (char)('ꊓ' ^ 'ꋾ'),
                     (char)(9134 ^ 9154)
                  }
               )
            );
            switch (!_jvm_bridge_23(var1) ? -117130156 : -715241704) {
               case -117130156:
                  this.plugin
                     .saveResource(
                        new String(
                           new char[]{
                              (char)('웧' ^ '운'),
                              (char)(24747 ^ 24771),
                              (char)('\ueb19' ^ '\ueb76'),
                              (char)(21829 ^ 21813),
                              (char)(9449 ^ 9415),
                              (char)(14610 ^ 14699),
                              (char)(24345 ^ 24436),
                              (char)(22622 ^ 22578)
                           }
                        ),
                        (((19861781 ^ -19861781) + ((19861781 & -19861781) << 1)) != 0)
                     );
               case -715241704:
                  this.products.clear();
                  Conf var2 = new Conf(
                     _jvm_bridge_24(var1),
                     new String(
                        new char[]{
                           (char)('\uefb8' ^ '\uefeb'),
                           (char)(29322 ^ 29410),
                           (char)(8750 ^ 8769),
                           (char)(20445 ^ 20397),
                           (char)(24295 ^ 24265),
                           (char)(27171 ^ 27226),
                           (char)(22491 ^ 22454),
                           (char)(9934 ^ 9890)
                        }
                     ),
                     this.plugin.getLogger()
                  );
                  ConfigurationSection var3 = _jvm_bridge_26(
                     _jvm_bridge_25(
                        var2,
                        new String(
                           new char[]{
                              (char)(28092 ^ 28140),
                              (char)('헂' ^ '햰'),
                              (char)(23775 ^ 23728),
                              (char)(26595 ^ 26503),
                              (char)('\uef8a' ^ '\uefff'),
                              (char)(14117 ^ 14150),
                              (char)(15752 ^ 15868),
                              (char)(31925 ^ 31942)
                           }
                        )
                     )
                  );
                  Iterator var4 = var3.getKeys(((1191106702 ^ 1191106702) != 0)).iterator();

                  while (true) {
                     switch (var4.hasNext() ? 1822793660 : -898195431) {
                        case -898195431:
                           return;
                        case 1822793660:
                           String var5 = (String)var4.next();
                           Conf var6 = new Conf(var3.getConfigurationSection(var5), _str_24729e(0, 1587997422), this.plugin.getLogger());
                           this.products.put(var5, _jvm_bridge_27(this, var5, var6));
                           switch (2043373169) {
                              case 2043373169:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case 25681575:
            throw null;
         default:
            throw null;
      }
   }

   private Product _native_api_16(String var1, Conf var2) {
      switch ((1113 * 1114 & 1) != 0 ? -194772701 : -1271164550) {
         case -1271164550:
            Product.Amount var3 = null;
            switch (_jvm_bridge_28(var2, _str_24729e(1, -1064176147)) ? 2122412037 : -1718542793) {
               case 2122412037:
                  Conf var4 = _jvm_bridge_29(var2, _str_24729e(1, -1064176147));
                  var3 = new Product.Amount(
                     (int)_jvm_bridge_30(var4, _str_24729e(2, 1657371227)),
                     (int)_jvm_bridge_31(var4, _str_24729e(3, -2080310804)),
                     _jvm_bridge_32(var4, _str_24729e(4, 645657971))
                  );
               case -1718542793:
                  ArrayList var12 = new ArrayList();
                  Iterator var5 = _jvm_bridge_33(var2).getMapList(_str_24729e(5, 1236546288)).iterator();

                  while (true) {
                     switch (var5.hasNext() ? 1084587549 : 408026280) {
                        case 408026280:
                           return new Product(
                              var1,
                              _jvm_bridge_41(var2, _str_24729e(11, -1832572829)),
                              (int)_jvm_bridge_42(var2, _str_24729e(12, 876608549)),
                              _jvm_bridge_43(var2, _str_24729e(13, 1450654102)),
                              switch (_jvm_bridge_44(var2, _str_24729e(14, -105956827)) ? 13039610 : -248967771) {
                                 case -248967771 -> (224871263 ^ -224871263) + ((224871263 & -224871263) << 1);
                                 case 13039610 -> {
                                    yield (int)_jvm_bridge_45(var2, _str_24729e(14, -105956827));
                                    switch (703831120) {
                                       case 703831120:
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              },
                              var3,
                              var12
                           );
                        case 1084587549:
                           Map var6 = (Map)var5.next();
                           int var11 = var12.size();
                           ConfigurationSection var10000;
                           ConfigurationSection var7 = var10000.createSection(_str_24729e(6, -336892619) + var11, _jvm_bridge_35(var6));
                           Conf var8 = new Conf(var7, _str_24729e(7, 220418229) + var1, this.plugin.getLogger());
                           Product.Gear var9 = null;
                           List var10 = List.of();

                           var10000 = _jvm_bridge_34(var2);
                           var10 = switch (_jvm_bridge_36(var8, _str_24729e(8, -1356995186)) ? 759191654 : -619309201) {
                              case -619309201 -> _jvm_bridge_39(var8, _str_24729e(9, -782902516));
                              case 759191654 -> {
                                 var9 = _jvm_bridge_38(this, _jvm_bridge_37(var8, _str_24729e(8, -1356995186)));
                                 switch (358703379) {
                                    case 358703379:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           var12.add(new Product.Reward((int)_jvm_bridge_40(var8, _str_24729e(10, 1888276977)), var10, var9));
                           switch (706361548) {
                              case 706361548:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case -194772701:
            throw null;
         default:
            throw null;
      }
   }

   private Product.Gear _native_api_17(Conf var1) {
      switch ((2950 * 2951 & 1) != 0 ? 12019468 : 411168540) {
         case 12019468:
            throw null;
         case 411168540:
            LinkedHashMap var2 = new LinkedHashMap();
            Conf var3 = _jvm_bridge_46(
               var1,
               new String(
                  new char[]{
                     (char)(25233 ^ 25300),
                     (char)(16683 ^ 16709),
                     (char)(26435 ^ 26400),
                     (char)(11677 ^ 11765),
                     (char)('\uec10' ^ '\uec71'),
                     (char)(7789 ^ 7683),
                     (char)(8367 ^ 8411),
                     (char)('趐' ^ '跣')
                  }
               )
            );
            Iterator var4 = _jvm_bridge_47(var3).getKeys(((2129079468 ^ 2129079468) != 0)).iterator();

            while (true) {
               switch (var4.hasNext() ? -897760509 : -344164473) {
                  case -897760509:
                     String var5 = (String)var4.next();
                     Conf var6 = _jvm_bridge_48(var3, var5);
                     var2.put(
                        var5,
                        new Product.EnchantRoll(
                           (int)_jvm_bridge_49(var6, new String(new char[]{(char)(17204 ^ 17273), (char)(22650 ^ 22547), (char)('腘' ^ '脶')})),
                           (int)_jvm_bridge_50(var6, new String(new char[]{(char)('쉙' ^ '숔'), (char)('쏁' ^ '쎠'), (char)('돃' ^ '뎻')})),
                           (int)_jvm_bridge_51(
                              var6,
                              new String(
                                 new char[]{
                                    (char)(8248 ^ 8315),
                                    (char)(8373 ^ 8413),
                                    (char)(29203 ^ 29298),
                                    (char)(25273 ^ 25303),
                                    (char)('鸕' ^ '鹶'),
                                    (char)(18617 ^ 18652)
                                 }
                              )
                           )
                        )
                     );
                     switch (1476468870) {
                        case 1476468870:
                           continue;
                        default:
                           throw null;
                     }
                  case -344164473:
                     return new Product.Gear(
                        _jvm_bridge_52(
                           var1,
                           new String(
                              new char[]{
                                 (char)(20398 ^ 20451),
                                 (char)('\ue103' ^ '\ue162'),
                                 (char)(10373 ^ 10481),
                                 (char)(28840 ^ 28877),
                                 (char)(19385 ^ 19403),
                                 (char)(6785 ^ 6888),
                                 (char)('꠶' ^ 'ꡗ'),
                                 (char)('\ued93' ^ '\uedff'),
                                 (char)(32017 ^ 32098)
                              }
                           )
                        ),
                        var2
                     );
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static Map<String, Object> _native_api_18(Map<?, ?> var0) {
      switch ((2074 * 2075 & 1) != 0 ? 1734248443 : 1500810668) {
         case 1500810668:
            return var0;
         case 1734248443:
            throw null;
         default:
            throw null;
      }
   }

   private Product _native_api_19(String var1) {
      switch ((2047 * 2048 & 1) != 0 ? 1178825693 : -1865280614) {
         case -1865280614:
            return this.products.get(var1);
         case 1178825693:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Product> _native_api_20() {
      switch ((2087 * 2088 & 1) != 0 ? -1503387121 : 608105065) {
         case -1503387121:
            throw null;
         case 608105065:
            return this.products;
         default:
            throw null;
      }
   }

   private List<String> _native_api_21() {
      switch ((6749 * 6750 & 1) != 0 ? -2035899706 : 165599398) {
         case -2035899706:
            throw null;
         case 165599398:
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.products.values().iterator();

            while (true) {
               switch (var2.hasNext() ? -635479613 : -2032878581) {
                  case -2032878581:
                     return var1;
                  case -635479613:
                     Product var3 = (Product)var2.next();
                     switch (_jvm_bridge_53(var3) ? 462793381 : 253559081) {
                        case 253559081:
                           break;
                        case 462793381:
                           var1.add(_jvm_bridge_54(var3));
                           break;
                        default:
                           throw null;
                     }

                     switch (-791431516) {
                        case -791431516:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_22() {
      _c_113a4e = new String[21];
      _b_70c5d0 = new byte[21][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_8a5c6d();
   }

   private static boolean _jvm_bridge_23(File var0) {
      return SqlFiles.exists(var0);
   }

   private static YamlConfiguration _jvm_bridge_24(File var0) {
      return SettingsAccess.yaml(var0);
   }

   private static Conf _jvm_bridge_25(Conf var0, String var1) {
      return var0.sub(var1);
   }

   private static ConfigurationSection _jvm_bridge_26(Conf var0) {
      return var0.raw();
   }

   private static Product _jvm_bridge_27(Catalog var0, String var1, Conf var2) {
      return var0.read(var1, var2);
   }

   private static boolean _jvm_bridge_28(Conf var0, String var1) {
      return var0.has(var1);
   }

   private static Conf _jvm_bridge_29(Conf var0, String var1) {
      return var0.sub(var1);
   }

   private static long _jvm_bridge_30(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_31(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static String _jvm_bridge_32(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static ConfigurationSection _jvm_bridge_33(Conf var0) {
      return var0.raw();
   }

   private static ConfigurationSection _jvm_bridge_34(Conf var0) {
      return var0.raw();
   }

   private static Map _jvm_bridge_35(Map var0) {
      return cast(var0);
   }

   private static boolean _jvm_bridge_36(Conf var0, String var1) {
      return var0.has(var1);
   }

   private static Conf _jvm_bridge_37(Conf var0, String var1) {
      return var0.sub(var1);
   }

   private static Product.Gear _jvm_bridge_38(Catalog var0, Conf var1) {
      return var0.readGear(var1);
   }

   private static List _jvm_bridge_39(Conf var0, String var1) {
      return var0.list(var1);
   }

   private static long _jvm_bridge_40(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static String _jvm_bridge_41(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static long _jvm_bridge_42(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_43(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static boolean _jvm_bridge_44(Conf var0, String var1) {
      return var0.has(var1);
   }

   private static long _jvm_bridge_45(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static Conf _jvm_bridge_46(Conf var0, String var1) {
      return var0.sub(var1);
   }

   private static ConfigurationSection _jvm_bridge_47(Conf var0) {
      return var0.raw();
   }

   private static Conf _jvm_bridge_48(Conf var0, String var1) {
      return var0.sub(var1);
   }

   private static long _jvm_bridge_49(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_50(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_51(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static List _jvm_bridge_52(Conf var0, String var1) {
      return var0.list(var1);
   }

   private static boolean _jvm_bridge_53(Product var0) {
      return var0.limited();
   }

   private static String _jvm_bridge_54(Product var0) {
      return var0.id();
   }
}
