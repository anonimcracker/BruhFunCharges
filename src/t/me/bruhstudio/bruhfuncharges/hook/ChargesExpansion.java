package t.me.bruhstudio.bruhfuncharges.hook;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginDescriptionFile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.api.ChargeBurn;
import t.me.bruhstudio.bruhfuncharges.api.ChargeEntry;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;
import t.me.bruhstudio.bruhfuncharges.shop.Catalog;
import t.me.bruhstudio.bruhfuncharges.shop.Product;
import t.me.bruhstudio.bruhfuncharges.shop.ShopService;
import t.me.bruhstudio.bruhfuncharges.text.Texts;

public final class ChargesExpansion extends PlaceholderExpansion {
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
   private static String[] _c_dafceb;
   private static byte[][] _b_4b68ff;

   public ChargesExpansion(ChargesPlugin var1) {
      this.plugin = var1;
   }

   @NotNull
   public String getIdentifier() {
      return this._native_api_17();
   }

   @NotNull
   public String getAuthor() {
      return this._native_api_18();
   }

   @NotNull
   public String getVersion() {
      return this._native_api_19();
   }

   public boolean persist() {
      return this._native_api_20();
   }

   @Nullable
   public String onRequest(OfflinePlayer var1, @NotNull String var2) {
      return this._native_api_21(var1, var2);
   }

   private String history(OfflinePlayer var1, UUID var2, String var3) {
      return this._native_api_22(var1, var2, var3);
   }

   private String title(String var1) {
      return this._native_api_23(var1);
   }

   private String total(OfflinePlayer var1, String var2) {
      return this._native_api_24(var1, var2);
   }

   private String limit(OfflinePlayer var1, UUID var2, String var3) {
      return this._native_api_25(var1, var2, var3);
   }

   private static void _sec_9771c1() {
   }

   static {
      _native_clinit_26();
   }

   private static String _str_7a8169(int var0, int var1) {
      String var2 = _c_dafceb[var0];
      switch (var2 != null ? 1277739694 : -1577744542) {
         case -1577744542:
            byte[] var3 = _b_4b68ff[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               17,
               99,
               34,
               46,
               -82,
               -128,
               89,
               -125,
               15,
               -74,
               -60,
               -91,
               -117,
               89,
               81,
               78,
               -108,
               -37,
               -109,
               36,
               -42,
               86,
               -122,
               -92,
               67,
               -108,
               -8,
               -72,
               22,
               59,
               -72,
               -83
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -58902707 : -514011736) {
                  case -514011736:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_dafceb[var0] = var7;
                     return var7;
                  case -58902707:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-778016462) {
                        case -778016462:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1277739694:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_4b68ff[0] = new byte[]{96, -37, 98, 93, -45, 58, 16};
      _b_4b68ff[1] = new byte[]{-112, -108, 82, -61, 35, 117, 32, 80, -118, 79, -86, 68, 9, -69, 57, -89, 19};
      _b_4b68ff[2] = new byte[]{82, -5, 24, 116, -36, 31, 110, -33, 76};
      _b_4b68ff[3] = new byte[]{-42, -80, -47, -110, 88, 84, -89, 57, -56, 95, 46, 0, 77, -102, -76, -14};
      _b_4b68ff[4] = new byte[]{23, -23, -93, 45, -10, 5, -57, -74, 27, 40, 71, -95};
      _b_4b68ff[5] = new byte[]{3};
      _b_4b68ff[6] = new byte[]{-108, -111, 49, -3, 44, 105, 64, 123};
      _b_4b68ff[7] = new byte[]{-50, 106, -1, 14, 105};
      _b_4b68ff[8] = new byte[]{18, -18, -40, -92, -75, 59};
      _b_4b68ff[9] = new byte[]{-19, -119, -79, -57, 85, 113, -64, 48, -9, 92, 74, 93};
      _b_4b68ff[10] = new byte[]{-113, 61, 64, 124};
      _b_4b68ff[11] = new byte[]{104, 88, 12, -98, -45, -74};
      _b_4b68ff[12] = new byte[]{114, 39, -28, 34, -54, -33, -107, -43, 116, -9, 4, -82};
      _b_4b68ff[13] = new byte[]{-62, 51, -81, 64, 122, -53, -34, -73, -39, -26, 84, -54, 67};
      _b_4b68ff[14] = new byte[]{-91, -18, 107};
   }

   private static void _str_chunk_1() {
      _b_4b68ff[15] = new byte[]{-56, 39, 38, 30, 113, -40};
      _b_4b68ff[16] = new byte[]{-25, -118, 32};
      _b_4b68ff[17] = new byte[]{78, -87, -46, -40, -54};
      _b_4b68ff[18] = new byte[]{4, -126, -119, 91};
      _b_4b68ff[19] = new byte[]{-38, 68, 116, -28, 78};
      _b_4b68ff[20] = new byte[]{-18};
      _b_4b68ff[21] = new byte[]{32, -116, -27, -93, -36, 122, -107, 2, 113, 2, 14, 41, -32, -89};
      _b_4b68ff[22] = new byte[]{-86, -64, -65, -51, 13, 39, -112, 96, -76, 0, 72, 72, 44, -14, -52, -67, 97, 127, 27, -57, 111, -31, 29, 75};
      _b_4b68ff[23] = new byte[]{80, -109, -121, 127, -84, 98, -22, -48, 19};
      _b_4b68ff[24] = new byte[]{-78, 83, 102, -116, 66, -67, 30};
      _b_4b68ff[25] = new byte[]{-2, 77, 7, 46, 85};
      _b_4b68ff[26] = new byte[]{73, -62, -39, 69, -10, 32};
   }

   private String _native_api_17() {
      switch ((4912 * 4913 & 1) != 0 ? -844678527 : 1337468581) {
         case -844678527:
            throw null;
         case 1337468581:
            return new String(
               new char[]{
                  (char)('퀭' ^ '큏'),
                  (char)(29604 ^ 29654),
                  (char)(18976 ^ 19029),
                  (char)('\udb47' ^ '\udb2f'),
                  (char)('\udf91' ^ '\udff7'),
                  (char)('聡' ^ '耔'),
                  (char)('\ue604' ^ '\ue66a'),
                  (char)('솬' ^ '쇏'),
                  (char)(19986 ^ 20090),
                  (char)(12770 ^ 12675),
                  (char)(6735 ^ 6717),
                  (char)(12547 ^ 12644),
                  (char)('덑' ^ '댴'),
                  (char)(14026 ^ 14009)
               }
            );
         default:
            throw null;
      }
   }

   private String _native_api_18() {
      switch ((9679 * 9680 & 1) != 0 ? -1085654524 : -1917234045) {
         case -1917234045:
            return new String(
               new char[]{
                  (char)(12324 ^ 12392), (char)(15074 ^ 14979), (char)(18645 ^ 18597), (char)(25904 ^ 25923), (char)(16371 ^ 16283), (char)(15172 ^ 15141)
               }
            );
         case -1085654524:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_19() {
      switch ((4117 * 4118 & 1) != 0 ? -1600128353 : -1583062867) {
         case -1600128353:
            throw null;
         case -1583062867:
            return _jvm_bridge_27(this.plugin).getVersion();
         default:
            throw null;
      }
   }

   private boolean _native_api_20() {
      switch ((2827 * 2828 & 1) != 0 ? -1126563973 : -1387689914) {
         case -1387689914:
            return (((249419724 ^ -249419723) + ((249419724 & -249419723) << 1)) != 0);
         case -1126563973:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_21(OfflinePlayer var1, String var2) {
      switch ((9165 * 9166 & 1) != 0 ? 2140493980 : -984742415) {
         case -984742415:
            switch (var1 == null ? -131497950 : -192704403) {
               case -192704403:
                  UUID var3;
                  String var4;
                  int var6;
                  var3 = var1.getUniqueId();
                  var4 = var2.toLowerCase(Locale.ROOT);
                  var6 = -255571618 + 255571617;
                  label133:
                  switch (var4.hashCode()) {
                     case -905823876:
                        switch (var4.equals(_str_7a8169(3, -930367831)) ? -2056536293 : 41311423) {
                           case -2056536293:
                              var6 = -1804616410 ^ -1804616411;
                           case 41311423:
                              break label133;
                           default:
                              throw null;
                        }
                     case -339185956:
                        switch (var4.equals(_str_7a8169(0, 304929043)) ? -839683796 : 1252812373) {
                           case -839683796:
                              var6 = (151631027 ^ -151631027) + ((151631027 & -151631027) << 1);
                              switch (-515001849) {
                                 case -515001849:
                                    break label133;
                                 default:
                                    throw null;
                              }
                           case 1252812373:
                              break label133;
                           default:
                              throw null;
                        }
                     case 509359897:
                        switch (var4.equals(_str_7a8169(1, -1944283421)) ? 1926749028 : 1012958437) {
                           case 1012958437:
                              break label133;
                           case 1926749028:
                              var6 = 1968529708 ^ 1968529709;
                              switch (-2071460986) {
                                 case -2071460986:
                                    break label133;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1216700315:
                        label117:
                        switch (var4.equals(_str_7a8169(2, 776142125)) ? 697958274 : -1291614386) {
                           case -1291614386:
                              break;
                           case 697958274:
                              var6 = (214631397 ^ -214631395) + ((214631397 & -214631395) << 1);
                              switch (-1173226712) {
                                 case -1173226712:
                                    break label117;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                  }

                  switch (var6) {
                     case 0:
                        return String.valueOf(_jvm_bridge_29(_jvm_bridge_28(this.plugin), var3));
                     case 1:
                        return _jvm_bridge_32(_jvm_bridge_31(_jvm_bridge_30(this.plugin), var3));
                     case 2:
                        ChargeBurn var7 = _jvm_bridge_34(_jvm_bridge_33(this.plugin), var3);

                        return switch (var7 == null ? -579989375 : -1800915432) {
                           case -1800915432 -> _jvm_bridge_39(_jvm_bridge_37(this.plugin), var1.getPlayer(), _jvm_bridge_38(var7) - System.currentTimeMillis());
                           case -579989375 -> {
                              yield _jvm_bridge_36(_jvm_bridge_35(this.plugin), var1.getPlayer(), _str_7a8169(4, 1794239350));
                              switch (-1916204009) {
                                 case -1916204009:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        };
                     case 3:
                        ChargeBurn var8 = _jvm_bridge_41(_jvm_bridge_40(this.plugin), var3);

                        return switch (var8 == null ? 757476664 : -790670488) {
                           case -790670488 -> String.valueOf(_jvm_bridge_42(var8));
                           case 757476664 -> {
                              yield _str_7a8169(5, 87724578);
                              switch (-209572980) {
                                 case -209572980:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        };
                     default:
                        switch (var4.startsWith(_str_7a8169(6, -1486840851)) ? 619582471 : 1571704355) {
                           case 619582471:
                              return _jvm_bridge_43(this, var1, var3, var4.substring(_str_7a8169(6, -1486840851).length()));
                           case 1571704355:
                              switch (var4.startsWith(_str_7a8169(7, 1101620907)) ? 1494679700 : -341916470) {
                                 case -341916470:
                                    return switch (var4.startsWith(_str_7a8169(8, -476584849)) ? 1601752485 : 1295014155) {
                                       case 1295014155 -> null;
                                       case 1601752485 -> {
                                          yield _jvm_bridge_45(this, var1, var3, var4.substring(_str_7a8169(8, -476584849).length()));
                                          switch (942504385) {
                                             case 942504385:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    };
                                 case 1494679700:
                                    return _jvm_bridge_44(this, var1, var4.substring(_str_7a8169(7, 1101620907).length()));
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                  }
               case -131497950:
                  return null;
               default:
                  throw null;
            }
         case 2140493980:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_22(OfflinePlayer var1, UUID var2, String var3) {
      if ((7129 * 7130 & 1) != 0) {
         throw null;
      } else {
         int var4;
         try {
            var4 = Integer.parseInt(var3);
         } catch (NumberFormatException var8) {
            return null;
         }

         List var5 = _jvm_bridge_47(_jvm_bridge_46(this.plugin), var2, var4);
         if (var4 >= (98810596 ^ -98810595) + ((98810596 & -98810595) << 1) && var5.size() >= var4) {
            ChargeEntry var6 = (ChargeEntry)var5.get(var4 - (-162267052 ^ -162267051));
            Player var7 = var1.getPlayer();
            return _jvm_bridge_62(
               _jvm_bridge_48(this.plugin),
               var7,
               _str_7a8169(9, -1646230636),
               Map.of(
                  _str_7a8169(10, 1007105769),
                  _jvm_bridge_51(_jvm_bridge_49(this.plugin), var7, _jvm_bridge_50(var6)),
                  _str_7a8169(11, -565226726),
                  _jvm_bridge_56(
                     _jvm_bridge_52(this.plugin),
                     var7,
                     _jvm_bridge_53(var6) >= 0L ? _str_7a8169(12, 2025139467) : _str_7a8169(13, 452868539),
                     Map.of(_str_7a8169(14, -1255868217), _jvm_bridge_55(Math.abs(_jvm_bridge_54(var6))))
                  ),
                  _str_7a8169(15, 1466775222),
                  _jvm_bridge_57(var6).equals(_str_7a8169(16, -245646156))
                     ? _jvm_bridge_59(this, _jvm_bridge_58(var6))
                     : _jvm_bridge_61(this.plugin, var7, _jvm_bridge_60(var6))
               )
            );
         } else {
            return "";
         }
      }
   }

   private String _native_api_23(String var1) {
      switch ((6444 * 6445 & 1) != 0 ? 1126905590 : -829647763) {
         case -829647763:
            Product var2 = _jvm_bridge_64(_jvm_bridge_63(this.plugin), var1);

            return switch (var2 == null ? 262998965 : -2124228446) {
               case -2124228446 -> _jvm_bridge_65(var2);
               case 262998965 -> {
                  yield var1;
                  switch (2114816926) {
                     case 2114816926:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1126905590:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_24(OfflinePlayer var1, String var2) {
      switch ((817 * 818 & 1) != 0 ? 1480823251 : 1997443705) {
         case 1480823251:
            throw null;
         case 1997443705:
            Player var3 = var1.getPlayer();
            switch (var3 == null ? 1263622692 : -826783727) {
               case -826783727:
                  int var4;
                  int var5;
                  int var7;
                  var4 = _jvm_bridge_67(_jvm_bridge_66(this.plugin), var1.getUniqueId());
                  var5 = _jvm_bridge_69(_jvm_bridge_68(this.plugin), var3);
                  var7 = -221433236 + 221433235;
                  label87:
                  switch (var2.hashCode()) {
                     case 0:
                        switch (var2.equals("") ? -2094197525 : -2124084346) {
                           case -2124084346:
                              break label87;
                           case -2094197525:
                              var7 = (177533628 ^ -177533628) + ((177533628 & -177533628) << 1);
                              switch (-429144228) {
                                 case -429144228:
                                    break label87;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 2938021:
                        switch (var2.equals(new String(new char[]{(char)('꿲' ^ '꾭'), (char)(32634 ^ 32535), (char)('魹' ^ '鬘'), (char)(30719 ^ 30599)}))
                           ? 999585060
                           : -55437519) {
                           case -55437519:
                              break label87;
                           case 999585060:
                              var7 = (262578036 ^ -262578034) + ((262578036 & -262578034) << 1);
                              switch (-1206551115) {
                                 case -1206551115:
                                    break label87;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 91052262:
                        switch (var2.equals(
                              new String(new char[]{(char)('쒼' ^ '쓣'), (char)('괵' ^ '굙'), (char)('컝' ^ '캸'), (char)(21886 ^ 21784), (char)('銇' ^ '鋳')})
                           )
                           ? -428194502
                           : -2106402312) {
                           case -2106402312:
                              break label87;
                           case -428194502:
                              var7 = (160575726 ^ -160575723) + ((160575726 & -160575723) << 1);
                              break label87;
                           default:
                              throw null;
                        }
                     case 91333788:
                        label77:
                        switch (var2.equals(
                              new String(
                                 new char[]{
                                    (char)('\ue992' ^ '\ue9cd'), (char)(6327 ^ 6338), (char)(11892 ^ 11783), (char)(29800 ^ 29709), (char)('\ue566' ^ '\ue502')
                                 }
                              )
                           )
                           ? 279922311
                           : -1870764824) {
                           case -1870764824:
                              break;
                           case 279922311:
                              var7 = (5898460 ^ -5898459) + ((5898460 & -5898459) << 1);
                              switch (-152114356) {
                                 case -152114356:
                                    break label77;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                  }
                  return switch (var7) {
                     case 0 -> {
                        yield var4 + new String(new char[]{(char)('\ue38d' ^ '\ue3a2')}) + var5;
                        switch (-29222604) {
                           case -29222604:
                           default:
                              throw null;
                        }
                     }
                     case 1 -> {
                        yield String.valueOf(var4);
                        switch (-1799831662) {
                           case -1799831662:
                           default:
                              throw null;
                        }
                     }
                     case 2 -> {
                        yield String.valueOf(var5);
                        switch (1830024731) {
                           case 1830024731:
                           default:
                              throw null;
                        }
                     }
                     case 3 -> {
                        yield String.valueOf(Math.max((6028479 ^ -6028479) + ((6028479 & -6028479) << 1), var5 - var4));
                        switch (288586921) {
                           case 288586921:
                           default:
                              throw null;
                        }
                     }
                     default -> null;
                  };
               case 1263622692:
                  return "";
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_25(OfflinePlayer var1, UUID var2, String var3) {
      switch ((7941 * 7942 & 1) != 0 ? 613598798 : 230872665) {
         case 230872665:
            String var4 = "";
            Iterator var5 = List.of(_str_7a8169(17, -1820082432), _str_7a8169(18, 231377994), _str_7a8169(19, -1405924460)).iterator();

            while (true) {
               switch (var5.hasNext() ? 590833921 : 957164109) {
                  case 590833921:
                     String var6 = (String)var5.next();
                     label124:
                     switch (var3.endsWith(var6) ? 575320258 : -1704460490) {
                        case -1704460490:
                           switch (1755241683) {
                              case 1755241683:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 575320258:
                           var4 = var6;
                           var3 = var3.substring(-112568312 + 112568312, var3.length() - var6.length());
                           switch (1746893521) {
                              case 1746893521:
                                 break label124;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 957164109:
                     Product var11 = _jvm_bridge_71(_jvm_bridge_70(this.plugin), var3);
                     switch (var11 != null ? -1935582229 : -716581079) {
                        case -1935582229:
                           switch (_jvm_bridge_72(var11) ? 627631046 : 104800281) {
                              case 104800281:
                                 break;
                              case 627631046:
                                 int var8;
                                 int var12;
                                 var12 = _jvm_bridge_75(_jvm_bridge_73(this.plugin), var2, _jvm_bridge_74(var11));
                                 var8 = -62327386 + 62327385;
                                 label98:
                                 switch (var4.hashCode()) {
                                    case 0:
                                       switch (var4.equals("") ? 876640618 : -1306697475) {
                                          case -1306697475:
                                             break label98;
                                          case 876640618:
                                             var8 = (142259628 ^ -142259628) + ((142259628 & -142259628) << 1);
                                             switch (-1916322004) {
                                                case -1916322004:
                                                   break label98;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 2938021:
                                       switch (var4.equals(_str_7a8169(18, 231377994)) ? 479551359 : 574949970) {
                                          case 479551359:
                                             var8 = -151147027 + 151147029;
                                          case 574949970:
                                             break label98;
                                          default:
                                             throw null;
                                       }
                                    case 91333788:
                                       switch (var4.equals(_str_7a8169(17, -1820082432)) ? -1563478602 : 187908553) {
                                          case -1563478602:
                                             var8 = (158677161 ^ -158677160) + ((158677161 & -158677160) << 1);
                                             switch (-566810255) {
                                                case -566810255:
                                                   break;
                                                default:
                                                   throw null;
                                             }
                                          case 187908553:
                                             break;
                                          default:
                                             throw null;
                                       }
                                 }
                                 return switch (var8) {
                                    case 0 -> {
                                       int var10 = _jvm_bridge_76(var11);
                                       yield var12 + _str_7a8169(20, 1316576976) + var10;
                                       switch (-2013234963) {
                                          case -2013234963:
                                          default:
                                             throw null;
                                       }
                                    }
                                    case 1 -> {
                                       yield String.valueOf(var12);
                                       switch (1900303703) {
                                          case 1900303703:
                                          default:
                                             throw null;
                                       }
                                    }
                                    case 2 -> {
                                       yield String.valueOf(_jvm_bridge_77(var11));
                                       switch (-345076103) {
                                          case -345076103:
                                          default:
                                             throw null;
                                       }
                                    }
                                    default -> String.valueOf(Math.max(-2050474754 ^ -2050474754, _jvm_bridge_78(var11) - var12));
                                 };
                              default:
                                 throw null;
                           }
                        case -716581079:
                           return switch (var11 == null ? -1423457224 : -1307939676) {
                              case -1423457224 -> {
                                 yield null;
                                 switch (385341825) {
                                    case 385341825:
                                    default:
                                       throw null;
                                 }
                              }
                              case -1307939676 -> "";
                              default -> throw null;
                           };
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 613598798:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_26() {
      _c_dafceb = new String[27];
      _b_4b68ff = new byte[27][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_9771c1();
   }

   private static PluginDescriptionFile _jvm_bridge_27(ChargesPlugin var0) {
      return var0.getDescription();
   }

   private static ChargesService _jvm_bridge_28(ChargesPlugin var0) {
      return var0.service();
   }

   private static long _jvm_bridge_29(ChargesService var0, UUID var1) {
      return var0.balance(var1);
   }

   private static ChargesService _jvm_bridge_30(ChargesPlugin var0) {
      return var0.service();
   }

   private static long _jvm_bridge_31(ChargesService var0, UUID var1) {
      return var0.balance(var1);
   }

   private static String _jvm_bridge_32(long var0) {
      return Texts.number(var0);
   }

   private static ChargesService _jvm_bridge_33(ChargesPlugin var0) {
      return var0.service();
   }

   private static ChargeBurn _jvm_bridge_34(ChargesService var0, UUID var1) {
      return var0.nextExpiry(var1);
   }

   private static Texts _jvm_bridge_35(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_36(Texts var0, CommandSender var1, String var2) {
      return var0.value(var1, var2);
   }

   private static Texts _jvm_bridge_37(ChargesPlugin var0) {
      return var0.texts();
   }

   private static long _jvm_bridge_38(ChargeBurn var0) {
      return var0.expiresAt();
   }

   private static String _jvm_bridge_39(Texts var0, CommandSender var1, long var2) {
      return var0.left(var1, var2);
   }

   private static ChargesService _jvm_bridge_40(ChargesPlugin var0) {
      return var0.service();
   }

   private static ChargeBurn _jvm_bridge_41(ChargesService var0, UUID var1) {
      return var0.nextExpiry(var1);
   }

   private static long _jvm_bridge_42(ChargeBurn var0) {
      return var0.amount();
   }

   private static String _jvm_bridge_43(ChargesExpansion var0, OfflinePlayer var1, UUID var2, String var3) {
      return var0.history(var1, var2, var3);
   }

   private static String _jvm_bridge_44(ChargesExpansion var0, OfflinePlayer var1, String var2) {
      return var0.total(var1, var2);
   }

   private static String _jvm_bridge_45(ChargesExpansion var0, OfflinePlayer var1, UUID var2, String var3) {
      return var0.limit(var1, var2, var3);
   }

   private static ChargesService _jvm_bridge_46(ChargesPlugin var0) {
      return var0.service();
   }

   private static List _jvm_bridge_47(ChargesService var0, UUID var1, int var2) {
      return var0.history(var1, var2);
   }

   private static Texts _jvm_bridge_48(ChargesPlugin var0) {
      return var0.texts();
   }

   private static Texts _jvm_bridge_49(ChargesPlugin var0) {
      return var0.texts();
   }

   private static long _jvm_bridge_50(ChargeEntry var0) {
      return var0.time();
   }

   private static String _jvm_bridge_51(Texts var0, CommandSender var1, long var2) {
      return var0.date(var1, var2);
   }

   private static Texts _jvm_bridge_52(ChargesPlugin var0) {
      return var0.texts();
   }

   private static long _jvm_bridge_53(ChargeEntry var0) {
      return var0.delta();
   }

   private static long _jvm_bridge_54(ChargeEntry var0) {
      return var0.delta();
   }

   private static String _jvm_bridge_55(long var0) {
      return Texts.number(var0);
   }

   private static String _jvm_bridge_56(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static String _jvm_bridge_57(ChargeEntry var0) {
      return var0.kind();
   }

   private static String _jvm_bridge_58(ChargeEntry var0) {
      return var0.source();
   }

   private static String _jvm_bridge_59(ChargesExpansion var0, String var1) {
      return var0.title(var1);
   }

   private static String _jvm_bridge_60(ChargeEntry var0) {
      return var0.source();
   }

   private static String _jvm_bridge_61(ChargesPlugin var0, CommandSender var1, String var2) {
      return var0.source(var1, var2);
   }

   private static String _jvm_bridge_62(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static Catalog _jvm_bridge_63(ChargesPlugin var0) {
      return var0.catalog();
   }

   private static Product _jvm_bridge_64(Catalog var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_65(Product var0) {
      return var0.title();
   }

   private static ChargesService _jvm_bridge_66(ChargesPlugin var0) {
      return var0.service();
   }

   private static int _jvm_bridge_67(ChargesService var0, UUID var1) {
      return var0.purchasedTotal(var1);
   }

   private static ShopService _jvm_bridge_68(ChargesPlugin var0) {
      return var0.shop();
   }

   private static int _jvm_bridge_69(ShopService var0, Player var1) {
      return var0.totalMax(var1);
   }

   private static Catalog _jvm_bridge_70(ChargesPlugin var0) {
      return var0.catalog();
   }

   private static Product _jvm_bridge_71(Catalog var0, String var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_72(Product var0) {
      return var0.limited();
   }

   private static ChargesService _jvm_bridge_73(ChargesPlugin var0) {
      return var0.service();
   }

   private static String _jvm_bridge_74(Product var0) {
      return var0.id();
   }

   private static int _jvm_bridge_75(ChargesService var0, UUID var1, String var2) {
      return var0.purchased(var1, var2);
   }

   private static int _jvm_bridge_76(Product var0) {
      return var0.limit();
   }

   private static int _jvm_bridge_77(Product var0) {
      return var0.limit();
   }

   private static int _jvm_bridge_78(Product var0) {
      return var0.limit();
   }
}
