package t.me.bruhstudio.bruhfuncharges.shop;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.api.ChargeBurn;
import t.me.bruhstudio.bruhfuncharges.api.ChargeEntry;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;
import t.me.bruhstudio.bruhfuncharges.text.Texts;

public final class ShopView {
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
   private final ChargesPlugin plugin;
   private static String[] _c_850626;
   private static byte[][] _b_63e25d;

   public ShopView(ChargesPlugin var1) {
      this.plugin = var1;
   }

   public List<String> priceBlock(Player var1, Product var2) {
      return this._native_api_13(var1, var2);
   }

   public String goods(Player var1, int var2) {
      return this._native_api_14(var1, var2);
   }

   public List<String> burns(Player var1) {
      return this._native_api_15(var1);
   }

   public List<String> history(Player var1) {
      return this._native_api_16(var1);
   }

   private String buyTitle(ChargeEntry var1) {
      return this._native_api_17(var1);
   }

   private static void _sec_ad0e0d() {
   }

   static {
      _native_clinit_18();
   }

   private static String _str_6b06ec(int var0, int var1) {
      String var2 = _c_850626[var0];
      switch (var2 != null ? 1886276771 : -1945382002) {
         case -1945382002:
            byte[] var3 = _b_63e25d[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -42,
               -97,
               127,
               -8,
               37,
               -38,
               -106,
               120,
               -40,
               18,
               42,
               -11,
               -44,
               -37,
               -56,
               38,
               72,
               -18,
               117,
               -96,
               -118,
               -125,
               25,
               14,
               119,
               -99,
               17,
               -72,
               -82,
               51,
               -80,
               55
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1321845185 : 1319234149) {
                  case -1321845185:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1191997871) {
                        case -1191997871:
                           continue;
                        default:
                           throw null;
                     }
                  case 1319234149:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_850626[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1886276771:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_63e25d[0] = new byte[]{-58, -29, 22, -39, 104, -94, -7, 71, -34};
      _b_63e25d[1] = new byte[]{77, 62, 34, 71, -29, 99, -42, -34, 83, -66};
      _b_63e25d[2] = new byte[]{94, 112, 121};
      _b_63e25d[3] = new byte[]{19};
      _b_63e25d[4] = new byte[]{121, -76, -55, -95, -41, -8, 34, 62, 113, 63, -121};
      _b_63e25d[5] = new byte[]{54, -22, 1, -39, -46};
      _b_63e25d[6] = new byte[]{-116, -31, 92, 104};
      _b_63e25d[7] = new byte[]{49, 35, -111, -118, -97, 108, 118, 22, 45, -88, -56, -110};
      _b_63e25d[8] = new byte[]{13, 2, -82, 40, -93, 67, 65, -75, 25, -109};
      _b_63e25d[9] = new byte[]{91, -53, -19, 66};
      _b_63e25d[10] = new byte[]{-88, -33, 55};
      _b_63e25d[11] = new byte[]{99, -49, 120, 21, -51, -114, -105, -120, 119, 94, 29, 28, 125, -105, -63, -41};
      _b_63e25d[12] = new byte[]{103, 121, -115, -77, -55, 55, 106, 45, 69, -2, -62, -73};
      _b_63e25d[13] = new byte[]{-54, -24, -33, -49, 46};
      _b_63e25d[14] = new byte[]{-110, -97, 30, 106, 117};
   }

   private static void _str_chunk_1() {
      _b_63e25d[15] = new byte[]{-67, 75, 84, -103, 13, 3, -70, 31, -86, -52, 29, -104, -115, 4, -30, 92, 43};
      _b_63e25d[16] = new byte[]{-54, 115, 85};
      _b_63e25d[17] = new byte[]{62, 116, -69, 93, -114, 60, 85, -37, 41, -13, -14, 92, 14, 39, 13, -127};
      _b_63e25d[18] = new byte[]{-42, 105, -2, -40};
      _b_63e25d[19] = new byte[]{104, 65, 5, 121, -97, 9};
      _b_63e25d[20] = new byte[]{100, -84, 93, -127, -112, -14, -66, 91, 114, 36, 14, -117};
      _b_63e25d[21] = new byte[]{-121, -84, -122, 39, 115, -14, 101, -3, -116, 33, -50, 43, -98};
      _b_63e25d[22] = new byte[]{86, -90, -41, 86, -93, -1};
      _b_63e25d[23] = new byte[]{56, -128, -25, -6, -120, -48, 5, 118, 121, 86, -65, -10, 96, -43};
      _b_63e25d[24] = new byte[]{12, -63, 61, 21, -25, -128, -128, -107, 2, 89, 121, 22, 18, -115, -118, -37, -36, -73, 34, 77, 82, -55, 93, -17};
      _b_63e25d[25] = new byte[]{-3, -23, 125, -81, 77, -66, -126, 45, -82};
      _b_63e25d[26] = new byte[]{-10, -23, -77, -35, 74, -95, 89};
      _b_63e25d[27] = new byte[]{-32, -22, -63, 103, 7};
      _b_63e25d[28] = new byte[]{-84, 49, 31, -113, 95, 117};
   }

   private List<String> _native_api_13(Player var1, Product var2) {
      switch ((3559 * 3560 & 1) != 0 ? 1575560143 : -1288756867) {
         case -1288756867:
            Texts var3 = _jvm_bridge_19(this.plugin);
            UUID var4 = var1.getUniqueId();
            ArrayList var5 = new ArrayList();
            var5.add(_jvm_bridge_20(var3, var1, _str_6b06ec(0, 1359352931)));
            var5.add(_jvm_bridge_23(var3, var1, _str_6b06ec(1, -818755096), Map.of(_str_6b06ec(2, 1835768571), _jvm_bridge_22(_jvm_bridge_21(var2)))));
            switch (_jvm_bridge_24(var2) != null ? -370217580 : -1403567657) {
               case -370217580:
                  Product.Amount var6 = _jvm_bridge_25(var2);

                  String var7 = switch (_jvm_bridge_26(var6) ? 1309924196 : -314579008) {
                     case -314579008 -> String.valueOf(_jvm_bridge_29(var6));
                     case 1309924196 -> {
                        int var9 = _jvm_bridge_28(var6);
                        int var8 = _jvm_bridge_27(var6);
                        yield var8 + _str_6b06ec(3, -1952200005) + var9;
                        switch (1277623395) {
                           case 1277623395:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  var5.add(
                     _jvm_bridge_31(
                        var3, var1, _str_6b06ec(4, 702104540), Map.of(_str_6b06ec(5, 1175458962), var7, _str_6b06ec(6, -464908241), _jvm_bridge_30(var6))
                     )
                  );
               case -1403567657:
                  var5.add(
                     _jvm_bridge_35(
                        var3,
                        var1,
                        _str_6b06ec(7, 42062996),
                        Map.of(_str_6b06ec(2, 1835768571), _jvm_bridge_34(_jvm_bridge_33(_jvm_bridge_32(this.plugin), var4)))
                     )
                  );
                  var5.add(_jvm_bridge_36(var3, var1, _str_6b06ec(0, 1359352931)));
                  switch (_jvm_bridge_37(var2) ? -1820069560 : 1957030344) {
                     case -1820069560:
                        int var10 = _jvm_bridge_39(_jvm_bridge_38(this.plugin), var1);
                        var5.add(
                           _jvm_bridge_44(
                              var3,
                              var1,
                              _str_6b06ec(8, -1598098008),
                              Map.of(
                                 _str_6b06ec(9, -554227720),
                                 String.valueOf(_jvm_bridge_42(_jvm_bridge_40(this.plugin), var4, _jvm_bridge_41(var2))),
                                 _str_6b06ec(10, 2133860627),
                                 String.valueOf(_jvm_bridge_43(var2))
                              )
                           )
                        );
                        var5.add(
                           _jvm_bridge_47(
                              var3,
                              var1,
                              _str_6b06ec(11, -1654114106),
                              Map.of(
                                 _str_6b06ec(9, -554227720),
                                 String.valueOf(_jvm_bridge_46(_jvm_bridge_45(this.plugin), var4)),
                                 _str_6b06ec(10, 2133860627),
                                 String.valueOf(var10)
                              )
                           )
                        );
                        int var11 = _jvm_bridge_49(_jvm_bridge_48(this.plugin), var1, var2);
                        var5.add(
                           _jvm_bridge_51(
                              var3,
                              var1,
                              _str_6b06ec(12, 1000181442),
                              Map.of(_str_6b06ec(13, 1507137663), String.valueOf(var11), _str_6b06ec(14, -166826205), _jvm_bridge_50(this, var1, var11))
                           )
                        );
                     case 1957030344:
                        return var5;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1575560143:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_14(Player var1, int var2) {
      switch ((3458 * 3459 & 1) != 0 ? -1450834135 : 1316589998) {
         case -1450834135:
            throw null;
         case 1316589998:
            int var3 = var2 % ((64042161 ^ -64042151) + ((64042161 & -64042151) << 1));
            int var4 = var2 % (-124135198 + 124135298);

            String var5 = switch (var3 == (202890070 ^ -202890069) + ((202890070 & -202890069) << 1) ? 675420561 : -164391514) {
               case 675420561 -> {
                  switch (var4 != (129318608 ^ -129318597) + ((129318608 & -129318597) << 1) ? -1045134822 : 1138129431) {
                     case -1045134822:
                        yield new String(new char[]{(char)('螘' ^ '蟷'), (char)(5569 ^ 5551), (char)(23638 ^ 23603)});
                        switch (-1944918058) {
                           case -1944918058:
                           default:
                              throw null;
                        }
                     case 1138129431:
                        break;
                     default:
                        throw null;
                  }
               }
               case -164391514 -> {
                  switch (var3 >= -24618363 + 24618365 ? 143094674 : 584341553) {
                     case 143094674:
                        label79:
                        switch (var3 <= (33760551 ^ -33760547) + ((33760551 & -33760547) << 1) ? -1489953498 : -1895820374) {
                           case -1895820374:
                              break;
                           case -1489953498:
                              switch (var4 >= (125018152 ^ -125018140) + ((125018152 & -125018140) << 1) ? -419996411 : 833892785) {
                                 case -419996411:
                                    switch (var4 > -206883049 + 206883063 ? 1387287442 : 1053929876) {
                                       case 1053929876:
                                          break label79;
                                       case 1387287442:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 833892785:
                                    yield new String(new char[]{(char)(16526 ^ 16616), (char)(12648 ^ 12557), (char)(27393 ^ 27510)});
                                    switch (657227964) {
                                       case 657227964:
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 584341553:
                        break;
                     default:
                        throw null;
                  }

                  yield new String(new char[]{(char)('驛' ^ '騶'), (char)(20553 ^ 20520), (char)(24559 ^ 24449), (char)('螻' ^ '蟂')});
               }
               default -> throw null;
            };
            return _jvm_bridge_53(
               _jvm_bridge_52(this.plugin),
               var1,
               new String(
                     new char[]{
                        (char)(30370 ^ 30417),
                        (char)('등' ^ '뒙'),
                        (char)(29992 ^ 30023),
                        (char)(28660 ^ 28548),
                        (char)(7338 ^ 7300),
                        (char)(31607 ^ 31504),
                        (char)('쁮' ^ '쀁'),
                        (char)('씮' ^ '앁'),
                        (char)(25496 ^ 25596),
                        (char)('씼' ^ '앏'),
                        (char)(20804 ^ 20763)
                     }
                  )
                  + var5
            );
         default:
            throw null;
      }
   }

   private List<String> _native_api_15(Player var1) {
      switch ((8449 * 8450 & 1) != 0 ? -2054424865 : -2028503620) {
         case -2054424865:
            throw null;
         case -2028503620:
            List var2 = _jvm_bridge_57(_jvm_bridge_54(this.plugin), var1.getUniqueId(), _jvm_bridge_56(_jvm_bridge_55(this.plugin)));
            switch (var2.isEmpty() ? 1342522367 : 860899232) {
               case 860899232:
                  long var3 = System.currentTimeMillis();
                  ArrayList var5 = new ArrayList();
                  Iterator var6 = var2.iterator();

                  while (true) {
                     switch (var6.hasNext() ? 695528206 : 1907945065) {
                        case 695528206:
                           ChargeBurn var7 = (ChargeBurn)var6.next();
                           var5.add(
                              _jvm_bridge_66(
                                 _jvm_bridge_60(this.plugin),
                                 var1,
                                 new String(
                                    new char[]{
                                       (char)('\udd78' ^ '\udd1a'),
                                       (char)('\ue3a0' ^ '\ue3d5'),
                                       (char)(18614 ^ 18628),
                                       (char)('쯙' ^ '쮷'),
                                       (char)('찔' ^ '찺'),
                                       (char)(9902 ^ 9948),
                                       (char)(13081 ^ 13174),
                                       (char)('鹜' ^ '鸫')
                                    }
                                 ),
                                 Map.of(
                                    new String(new char[]{(char)(25655 ^ 25668), (char)(16475 ^ 16430), (char)(10252 ^ 10337)}),
                                    _jvm_bridge_62(_jvm_bridge_61(var7)),
                                    new String(new char[]{(char)(6758 ^ 6666), (char)(15396 ^ 15425), (char)(13337 ^ 13439), (char)(27955 ^ 27975)}),
                                    _jvm_bridge_65(_jvm_bridge_63(this.plugin), var1, _jvm_bridge_64(var7) - var3)
                                 )
                              )
                           );
                           switch (-873324216) {
                              case -873324216:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1907945065:
                           return var5;
                        default:
                           throw null;
                     }
                  }
               case 1342522367:
                  return List.of(
                     _jvm_bridge_59(
                        _jvm_bridge_58(this.plugin),
                        var1,
                        new String(
                           new char[]{
                              (char)(20748 ^ 20846),
                              (char)(25508 ^ 25553),
                              (char)(25720 ^ 25610),
                              (char)('\ue7d9' ^ '\ue7b7'),
                              (char)(19203 ^ 19245),
                              (char)('떯' ^ '뗁'),
                              (char)('\uddc3' ^ '\uddac'),
                              (char)('햽' ^ '헓'),
                              (char)(30872 ^ 30973)
                           }
                        )
                     )
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private List<String> _native_api_16(Player var1) {
      switch ((6454 * 6455 & 1) != 0 ? -1160230442 : 1057534578) {
         case -1160230442:
            throw null;
         case 1057534578:
            List var2 = _jvm_bridge_70(_jvm_bridge_67(this.plugin), var1.getUniqueId(), _jvm_bridge_69(_jvm_bridge_68(this.plugin)));
            switch (var2.isEmpty() ? 727397684 : 166111282) {
               case 166111282:
                  ArrayList var3 = new ArrayList();
                  Iterator var4 = var2.iterator();

                  while (true) {
                     switch (var4.hasNext() ? 1477515872 : -123329030) {
                        case -123329030:
                           return var3;
                        case 1477515872:
                           ChargeEntry var5 = (ChargeEntry)var4.next();

                           String var10000 = switch (_jvm_bridge_73(var5).equals(_str_6b06ec(16, -1301038754)) ? 1542967447 : 157891877) {
                              case 157891877 -> _jvm_bridge_76(this.plugin, var1, _jvm_bridge_75(var5));
                              case 1542967447 -> {
                                 yield _jvm_bridge_74(this, var5);
                                 switch (-1269555362) {
                                    case -1269555362:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           String var6 = var10000;

                           Texts var10001 = _jvm_bridge_77(this.plugin);
                           String var10003 = _str_6b06ec(17, -794128763);
                           String var10004 = _str_6b06ec(18, 1323605623);
                           String var10005 = _jvm_bridge_80(_jvm_bridge_78(this.plugin), var1, _jvm_bridge_79(var5));
                           String var10006 = _str_6b06ec(19, -283396387);
                           Texts var10007 = _jvm_bridge_81(this.plugin);
                           String var10009 = switch (_jvm_bridge_82(var5) >= 0L ? 7037749 : -2117002053) {
                              case -2117002053 -> _str_6b06ec(21, -1416996295);
                              case 7037749 -> {
                                 yield _str_6b06ec(20, 223435482);
                                 switch (-783652724) {
                                    case -783652724:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           var3.add(
                              _jvm_bridge_86(
                                 var10001,
                                 var1,
                                 var10003,
                                 Map.of(
                                    var10004,
                                    var10005,
                                    var10006,
                                    _jvm_bridge_85(var10007, var1, var10009, Map.of(_str_6b06ec(2, 1835768571), _jvm_bridge_84(Math.abs(_jvm_bridge_83(var5))))),
                                    _str_6b06ec(22, -910078993),
                                    var6
                                 )
                              )
                           );
                           switch (106342230) {
                              case 106342230:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case 727397684:
                  return List.of(_jvm_bridge_72(_jvm_bridge_71(this.plugin), var1, _str_6b06ec(15, 340111622)));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_17(ChargeEntry var1) {
      switch ((5988 * 5989 & 1) != 0 ? 2112649509 : -494401419) {
         case -494401419:
            Product var2 = _jvm_bridge_89(_jvm_bridge_87(this.plugin), _jvm_bridge_88(var1));

            return switch (var2 == null ? -1827653045 : -1903562106) {
               case -1903562106 -> _jvm_bridge_91(var2);
               case -1827653045 -> {
                  yield _jvm_bridge_90(var1);
                  switch (-1141932678) {
                     case -1141932678:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 2112649509:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_18() {
      _c_850626 = new String[29];
      _b_63e25d = new byte[29][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_ad0e0d();
   }

   private static Texts _jvm_bridge_19(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_20(Texts var0, CommandSender var1, String var2) {
      return var0.raw(var1, var2);
   }

   private static long _jvm_bridge_21(Product var0) {
      return var0.price();
   }

   private static String _jvm_bridge_22(long var0) {
      return Texts.number(var0);
   }

   private static String _jvm_bridge_23(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static Product.Amount _jvm_bridge_24(Product var0) {
      return var0.amount();
   }

   private static Product.Amount _jvm_bridge_25(Product var0) {
      return var0.amount();
   }

   private static boolean _jvm_bridge_26(Product.Amount var0) {
      return var0.ranged();
   }

   private static int _jvm_bridge_27(Product.Amount var0) {
      return var0.min();
   }

   private static int _jvm_bridge_28(Product.Amount var0) {
      return var0.max();
   }

   private static int _jvm_bridge_29(Product.Amount var0) {
      return var0.min();
   }

   private static String _jvm_bridge_30(Product.Amount var0) {
      return var0.unit();
   }

   private static String _jvm_bridge_31(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static ChargesService _jvm_bridge_32(ChargesPlugin var0) {
      return var0.service();
   }

   private static long _jvm_bridge_33(ChargesService var0, UUID var1) {
      return var0.balance(var1);
   }

   private static String _jvm_bridge_34(long var0) {
      return Texts.number(var0);
   }

   private static String _jvm_bridge_35(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static String _jvm_bridge_36(Texts var0, CommandSender var1, String var2) {
      return var0.raw(var1, var2);
   }

   private static boolean _jvm_bridge_37(Product var0) {
      return var0.limited();
   }

   private static ShopService _jvm_bridge_38(ChargesPlugin var0) {
      return var0.shop();
   }

   private static int _jvm_bridge_39(ShopService var0, Player var1) {
      return var0.totalMax(var1);
   }

   private static ChargesService _jvm_bridge_40(ChargesPlugin var0) {
      return var0.service();
   }

   private static String _jvm_bridge_41(Product var0) {
      return var0.id();
   }

   private static int _jvm_bridge_42(ChargesService var0, UUID var1, String var2) {
      return var0.purchased(var1, var2);
   }

   private static int _jvm_bridge_43(Product var0) {
      return var0.limit();
   }

   private static String _jvm_bridge_44(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static ChargesService _jvm_bridge_45(ChargesPlugin var0) {
      return var0.service();
   }

   private static int _jvm_bridge_46(ChargesService var0, UUID var1) {
      return var0.purchasedTotal(var1);
   }

   private static String _jvm_bridge_47(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static ShopService _jvm_bridge_48(ChargesPlugin var0) {
      return var0.shop();
   }

   private static int _jvm_bridge_49(ShopService var0, Player var1, Product var2) {
      return var0.available(var1, var2);
   }

   private static String _jvm_bridge_50(ShopView var0, Player var1, int var2) {
      return var0.goods(var1, var2);
   }

   private static String _jvm_bridge_51(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static Texts _jvm_bridge_52(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_53(Texts var0, CommandSender var1, String var2) {
      return var0.value(var1, var2);
   }

   private static ChargesService _jvm_bridge_54(ChargesPlugin var0) {
      return var0.service();
   }

   private static Settings _jvm_bridge_55(ChargesPlugin var0) {
      return var0.settings();
   }

   private static int _jvm_bridge_56(Settings var0) {
      return var0.burnWindow();
   }

   private static List _jvm_bridge_57(ChargesService var0, UUID var1, int var2) {
      return var0.upcomingBurns(var1, var2);
   }

   private static Texts _jvm_bridge_58(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_59(Texts var0, CommandSender var1, String var2) {
      return var0.raw(var1, var2);
   }

   private static Texts _jvm_bridge_60(ChargesPlugin var0) {
      return var0.texts();
   }

   private static long _jvm_bridge_61(ChargeBurn var0) {
      return var0.amount();
   }

   private static String _jvm_bridge_62(long var0) {
      return Texts.number(var0);
   }

   private static Texts _jvm_bridge_63(ChargesPlugin var0) {
      return var0.texts();
   }

   private static long _jvm_bridge_64(ChargeBurn var0) {
      return var0.expiresAt();
   }

   private static String _jvm_bridge_65(Texts var0, CommandSender var1, long var2) {
      return var0.left(var1, var2);
   }

   private static String _jvm_bridge_66(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static ChargesService _jvm_bridge_67(ChargesPlugin var0) {
      return var0.service();
   }

   private static Settings _jvm_bridge_68(ChargesPlugin var0) {
      return var0.settings();
   }

   private static int _jvm_bridge_69(Settings var0) {
      return var0.historyInMenu();
   }

   private static List _jvm_bridge_70(ChargesService var0, UUID var1, int var2) {
      return var0.history(var1, var2);
   }

   private static Texts _jvm_bridge_71(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_72(Texts var0, CommandSender var1, String var2) {
      return var0.raw(var1, var2);
   }

   private static String _jvm_bridge_73(ChargeEntry var0) {
      return var0.kind();
   }

   private static String _jvm_bridge_74(ShopView var0, ChargeEntry var1) {
      return var0.buyTitle(var1);
   }

   private static String _jvm_bridge_75(ChargeEntry var0) {
      return var0.source();
   }

   private static String _jvm_bridge_76(ChargesPlugin var0, CommandSender var1, String var2) {
      return var0.source(var1, var2);
   }

   private static Texts _jvm_bridge_77(ChargesPlugin var0) {
      return var0.texts();
   }

   private static Texts _jvm_bridge_78(ChargesPlugin var0) {
      return var0.texts();
   }

   private static long _jvm_bridge_79(ChargeEntry var0) {
      return var0.time();
   }

   private static String _jvm_bridge_80(Texts var0, CommandSender var1, long var2) {
      return var0.date(var1, var2);
   }

   private static Texts _jvm_bridge_81(ChargesPlugin var0) {
      return var0.texts();
   }

   private static long _jvm_bridge_82(ChargeEntry var0) {
      return var0.delta();
   }

   private static long _jvm_bridge_83(ChargeEntry var0) {
      return var0.delta();
   }

   private static String _jvm_bridge_84(long var0) {
      return Texts.number(var0);
   }

   private static String _jvm_bridge_85(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static String _jvm_bridge_86(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static Catalog _jvm_bridge_87(ChargesPlugin var0) {
      return var0.catalog();
   }

   private static String _jvm_bridge_88(ChargeEntry var0) {
      return var0.source();
   }

   private static Product _jvm_bridge_89(Catalog var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_90(ChargeEntry var0) {
      return var0.source();
   }

   private static String _jvm_bridge_91(Product var0) {
      return var0.title();
   }
}
