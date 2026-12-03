package t.me.bruhstudio.bruhfuncharges.command;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.api.ChargeEntry;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;
import t.me.bruhstudio.bruhfuncharges.shop.Catalog;
import t.me.bruhstudio.bruhfuncharges.shop.Product;
import t.me.bruhstudio.bruhfuncharges.text.Texts;

final class ChargesCommandMutation {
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
   private final ChargesCommand owner;
   private static String[] _c_d794ed;
   private static byte[][] _b_c29b4e;

   ChargesCommandMutation(ChargesCommand var1) {
      this.owner = var1;
   }

   String change(CommandSender var1, long var2) {
      return this._native_api_13(var1, var2);
   }

   String origin(CommandSender var1, ChargeEntry var2) {
      return this._native_api_14(var1, var2);
   }

   void change(CommandSender var1, String var2, String[] var3) {
      this._native_api_15(var1, var2, var3);
   }

   void cashback(CommandSender var1, String[] var2) {
      this._native_api_16(var1, var2);
   }

   void resetLimits(CommandSender var1, String[] var2) {
      this._native_api_17(var1, var2);
   }

   @Nullable
   static OfflinePlayer target(String var0) {
      return _native_api_18(var0);
   }

   private static void _sec_f9c1c4() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_303e55(int var0, int var1) {
      String var2 = _c_d794ed[var0];
      switch (var2 != null ? 687820460 : 1982413247) {
         case 687820460:
            return var2;
         case 1982413247:
            byte[] var3 = _b_c29b4e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -99,
               -25,
               54,
               -85,
               -62,
               6,
               26,
               -97,
               -58,
               -97,
               -29,
               58,
               -99,
               122,
               -3,
               94,
               31,
               32,
               -79,
               115,
               2,
               106,
               95,
               109,
               109,
               105,
               -120,
               -65,
               -13,
               3,
               -63,
               -91
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1830094270 : -67375261) {
                  case -1830094270:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (103872188) {
                        case 103872188:
                           continue;
                        default:
                           throw null;
                     }
                  case -67375261:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d794ed[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c29b4e[0] = new byte[]{10, -125, 55, -23, 66, 62, 28, -63, 85, -18, -11, 72, 14, 8, -29, 26, -125};
      _b_c29b4e[1] = new byte[]{95, 9, 1, 119, 23, -76, 47, 64, 0, 122, -61, -5};
      _b_c29b4e[2] = new byte[]{88, 88, 69};
      _b_c29b4e[3] = new byte[]{-115, -56, -105};
      _b_c29b4e[4] = new byte[]{61, 78, -12, -105, 109};
      _b_c29b4e[5] = new byte[]{83, -49, 40, -12};
      _b_c29b4e[6] = new byte[]{-3, 4, 99, 86};
      _b_c29b4e[7] = new byte[]{21, 65, -83, -68, 69, -22, -117, -120, 89, 56};
      _b_c29b4e[8] = new byte[]{100, -74, -111};
      _b_c29b4e[9] = new byte[]{30, 50, -39, 96, 78, -103, -20, 92, 79, 75};
      _b_c29b4e[10] = new byte[]{-94, -86, 2, -63, -14, 1, 55, -3, -13, -45, -27, 74, -85, 60, -42, 41};
      _b_c29b4e[11] = new byte[]{-66, -38, 74, 35, -18, 113, 120, 27, -16};
      _b_c29b4e[12] = new byte[]{-83, 10, -81, -125, -27, -73, -112, -75, -4, 117, 102, 9};
      _b_c29b4e[13] = new byte[]{16, 6, -2, -5, 92};
      _b_c29b4e[14] = new byte[]{-81, -45, 36, 87};
   }

   private static void _str_chunk_1() {
      _b_c29b4e[15] = new byte[]{-99, 7, 110, -90, -40, -6};
      _b_c29b4e[16] = new byte[]{100, -2, 93, 4, 43, 21};
      _b_c29b4e[17] = new byte[]{5, 59, -123, 110, 85, -112, -89, 82, 76, 79, 95, -9, 7, -87};
      _b_c29b4e[18] = new byte[]{7, 105, -61, -19};
      _b_c29b4e[19] = new byte[]{19, -106, -118, -72, 76, 112, -89, -66, 72, -23, 94, 18, 19, 1, 64, 126, -111, 86, 13, 111};
      _b_c29b4e[20] = new byte[]{112, 93, -50, 100, 46, -124, -30, 91, 42, 26, 26, -64};
      _b_c29b4e[21] = new byte[]{98, 110, -91, 21, 50, -59, -111, 59, 57, 21, 120, -78, 96, -10, 112, -31, -29, -84, 44, -49};
      _b_c29b4e[22] = new byte[]{14, 96, -19, 119, 94, -53, -34, 79, 71, 25, 33};
      _b_c29b4e[23] = new byte[]{-9, 36, -40, -43, -21, -48, -1, -19, -29, 7, 0, 69, -83, -88};
      _b_c29b4e[24] = new byte[]{103, -54, 0, 58, 32, 47, 120, 14, 60, -89, -60, -91, 123, 95, -53, -33, -85, 10, -110, -30, -6, 83, 111, -16};
      _b_c29b4e[25] = new byte[]{-99, 107, 92, -128, -127, -104, 102, -74, -101};
      _b_c29b4e[26] = new byte[]{97, 2, -125, -14, 113, -18, -84};
      _b_c29b4e[27] = new byte[]{47, -104, -7, 72, 100};
      _b_c29b4e[28] = new byte[]{24, 0, 38, -96, 71, -32};
   }

   private String _native_api_13(CommandSender var1, long var2) {
      switch ((840 * 841 & 1) != 0 ? 935149526 : 1696163587) {
         case 935149526:
            throw null;
         case 1696163587:
            return _jvm_bridge_22(
               _jvm_bridge_20(this.owner.plugin),
               var1,
               switch (var2 >= 0L ? -1350229266 : -1614511345) {
                  case -1614511345 -> new String(
                  new char[]{
                     (char)(31451 ^ 31411),
                     (char)('饁' ^ '館'),
                     (char)(7788 ^ 7711),
                     (char)('ꞹ' ^ '\ua7cd'),
                     (char)(7379 ^ 7356),
                     (char)('\ude42' ^ '\ude30'),
                     (char)(15546 ^ 15555),
                     (char)('꜑' ^ 'ꜿ'),
                     (char)(32312 ^ 32341),
                     (char)('붴' ^ '뷝'),
                     (char)(5795 ^ 5837),
                     (char)(29822 ^ 29707),
                     (char)('聻' ^ '耈')
                  }
               );
                  case -1350229266 -> {
                     yield new String(
                        new char[]{
                           (char)('ꑬ' ^ 'ꐄ'),
                           (char)(25771 ^ 25794),
                           (char)(23625 ^ 23610),
                           (char)(22539 ^ 22655),
                           (char)(22390 ^ 22297),
                           (char)(17605 ^ 17591),
                           (char)('鵊' ^ '鴳'),
                           (char)('턫' ^ '턅'),
                           (char)(11269 ^ 11381),
                           (char)(7402 ^ 7302),
                           (char)('閱' ^ '闄'),
                           (char)('適' ^ '通')
                        }
                     );
                     switch (-1497388202) {
                        case -1497388202:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               },
               Map.of(new String(new char[]{(char)(26130 ^ 26209), (char)('\uedbc' ^ '\uedc9'), (char)('袩' ^ '裄')}), _jvm_bridge_21(Math.abs(var2)))
            );
         default:
            throw null;
      }
   }

   private String _native_api_14(CommandSender var1, ChargeEntry var2) {
      switch ((4862 * 4863 & 1) != 0 ? -981704885 : 772726929) {
         case -981704885:
            throw null;
         case 772726929:
            switch (_jvm_bridge_23(var2).equals(new String(new char[]{(char)('鬏' ^ '魍'), (char)('Ꙣ' ^ '\ua637'), (char)(17928 ^ 18001)}))
               ? 853537378
               : 1687843582) {
               case 853537378:
                  Product var3 = _jvm_bridge_26(_jvm_bridge_24(this.owner.plugin), _jvm_bridge_25(var2));

                  return switch (var3 == null ? -1157517992 : 881825721) {
                     case -1157517992 -> {
                        yield _jvm_bridge_27(var2);
                        switch (-1403656679) {
                           case -1403656679:
                           default:
                              throw null;
                        }
                     }
                     case 881825721 -> _jvm_bridge_28(var3);
                     default -> throw null;
                  };
               case 1687843582:
                  return _jvm_bridge_30(this.owner.plugin, var1, _jvm_bridge_29(var2));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_15(CommandSender var1, String var2, String[] var3) {
      if ((8712 * 8713 & 1) != 0) {
         throw null;
      } else {
         if (var3.length < (814695384 ^ 814695387)) {
            _jvm_bridge_32(_jvm_bridge_31(this.owner.plugin), var1, _str_303e55(0, 762517234));
         } else {
            OfflinePlayer var4 = _jvm_bridge_33(var3[(68424981 ^ -68424980) + ((68424981 & -68424980) << 1)]);
            if (var4 == null) {
               _jvm_bridge_35(
                  _jvm_bridge_34(this.owner.plugin), var1, _str_303e55(1, -1287283545), Map.of(_str_303e55(2, 287102898), var3[-197622547 + 197622548])
               );
            } else {
               long var5;
               try {
                  var5 = Long.parseLong(var3[-492537666 ^ -492537668]);
               } catch (NumberFormatException var12) {
                  var5 = -4632052741571274187L ^ 4632052741571274186L;
               }

               if (var5 >= 0L && (var5 != 0L || var2.equals(_str_303e55(3, -137016733)))) {
                  String var7 = var3.length > (-2042562616 ^ -2042562613) ? var3[-107828738 + 107828741] : _str_303e55(4, 1437584833);
                  String var8 = var4.getName() == null ? var3[(210908471 ^ -210908470) + ((210908471 & -210908470) << 1)] : var4.getName();
                  UUID var9 = var4.getUniqueId();
                  int var11 = (106275475 ^ -106275476) + ((106275475 & -106275476) << 1);
                  switch (var2.hashCode()) {
                     case 3173137:
                        if (var2.equals(_str_303e55(5, 979911081))) {
                           var11 = -166755211 + 166755211;
                        }
                        break;
                     case 3552391:
                        if (var2.equals(_str_303e55(6, -1740733932))) {
                           var11 = -192321024 + 192321025;
                        }
                  }

                  switch (var11) {
                     case 0:
                        _jvm_bridge_37(_jvm_bridge_36(this.owner.plugin), var9, var5, var7);
                        _jvm_bridge_40(
                           _jvm_bridge_38(this.owner.plugin),
                           var1,
                           _str_303e55(7, 2130100969),
                           Map.of(_str_303e55(2, 287102898), var8, _str_303e55(8, -590732150), _jvm_bridge_39(var5))
                        );
                        break;
                     case 1:
                        if (_jvm_bridge_42(_jvm_bridge_41(this.owner.plugin), var9, var5, var7)) {
                           _jvm_bridge_45(
                              _jvm_bridge_43(this.owner.plugin),
                              var1,
                              _str_303e55(9, -1568493086),
                              Map.of(_str_303e55(2, 287102898), var8, _str_303e55(8, -590732150), _jvm_bridge_44(var5))
                           );
                        } else {
                           _jvm_bridge_50(
                              _jvm_bridge_46(this.owner.plugin),
                              var1,
                              _str_303e55(10, 56174942),
                              Map.of(
                                 _str_303e55(2, 287102898),
                                 var8,
                                 _str_303e55(8, -590732150),
                                 _jvm_bridge_49(_jvm_bridge_48(_jvm_bridge_47(this.owner.plugin), var9))
                              )
                           );
                        }
                        break;
                     default:
                        _jvm_bridge_52(_jvm_bridge_51(this.owner.plugin), var9, var5);
                        _jvm_bridge_55(
                           _jvm_bridge_53(this.owner.plugin),
                           var1,
                           _str_303e55(11, -518956734),
                           Map.of(_str_303e55(2, 287102898), var8, _str_303e55(8, -590732150), _jvm_bridge_54(var5))
                        );
                  }
               } else {
                  _jvm_bridge_57(
                     _jvm_bridge_56(this.owner.plugin),
                     var1,
                     _str_303e55(12, 1206624085),
                     Map.of(_str_303e55(13, 631537915), var3[(263445992 ^ -263445990) + ((263445992 & -263445990) << 1)])
                  );
               }
            }
         }
      }
   }

   private void _native_api_16(CommandSender var1, String[] var2) {
      if ((7032 * 7033 & 1) != 0) {
         throw null;
      } else {
         if (var2.length >= (1602012950 ^ 1602012946)
            && (
               var2[(268082940 ^ -268082939) + ((268082940 & -268082939) << 1)].equalsIgnoreCase(_str_303e55(14, -1971632574))
                  || var2[1393979619 ^ 1393979618].equalsIgnoreCase(_str_303e55(15, 1748209524))
            )) {
            OfflinePlayer var3 = _jvm_bridge_58(var2[-140652196 ^ -140652194]);
            if (var3 == null) {
               _jvm_bridge_60(
                  _jvm_bridge_59(this.owner.plugin), var1, _str_303e55(1, -1287283545), Map.of(_str_303e55(2, 287102898), var2[-54559849 + 54559851])
               );
            } else {
               double var4;
               try {
                  var4 = Double.parseDouble(
                     var2[(257844812 ^ -257844809) + ((257844812 & -257844809) << 1)]
                        .replace((char)(1830626577 ^ 1830626621), (char)((68748520 ^ -68748474) + ((68748520 & -68748474) << 1)))
                  );
               } catch (NumberFormatException var9) {
                  var4 = -1.0;
               }

               boolean var6 = var2[(102836653 ^ -102836652) + ((102836653 & -102836652) << 1)].equalsIgnoreCase(_str_303e55(14, -1971632574));
               long var7 = var6
                  ? (long)Math.floor(var4 * (double)_jvm_bridge_62(_jvm_bridge_61(this.owner.plugin)))
                  : (long)Math.floor(var4 / (double)_jvm_bridge_64(_jvm_bridge_63(this.owner.plugin)));
               if (!(var4 <= 0.0) && var7 > 0L) {
                  _jvm_bridge_66(_jvm_bridge_65(this.owner.plugin), var3.getUniqueId(), var7, _str_303e55(16, -838502755));
                  _jvm_bridge_69(
                     _jvm_bridge_67(this.owner.plugin),
                     var1,
                     _str_303e55(17, -1394689799),
                     Map.of(
                        _str_303e55(2, 287102898),
                        var3.getName() == null ? var2[-242253561 + 242253563] : var3.getName(),
                        _str_303e55(8, -590732150),
                        _jvm_bridge_68(var7),
                        _str_303e55(18, 848619245),
                        var6 ? _str_303e55(19, -1821520290) : _str_303e55(20, 1898461244)
                     )
                  );
               } else {
                  _jvm_bridge_71(
                     _jvm_bridge_70(this.owner.plugin), var1, _str_303e55(12, 1206624085), Map.of(_str_303e55(13, 631537915), var2[-287392878 ^ -287392879])
                  );
               }
            }
         } else {
            _jvm_bridge_73(_jvm_bridge_72(this.owner.plugin), var1, _str_303e55(21, -671158882));
         }
      }
   }

   private void _native_api_17(CommandSender var1, String[] var2) {
      switch ((7671 * 7672 & 1) != 0 ? -521843491 : -143116127) {
         case -521843491:
            throw null;
         case -143116127:
            switch (var2.length < -255562353 + 255562355 ? -2126090790 : 1014242650) {
               case -2126090790:
                  _jvm_bridge_75(_jvm_bridge_74(this.owner.plugin), null);
                  _jvm_bridge_77(
                     _jvm_bridge_76(this.owner.plugin),
                     var1,
                     new String(
                        new char[]{
                           (char)('윰' ^ '응'),
                           (char)(6794 ^ 6894),
                           (char)('鐏' ^ '鑢'),
                           (char)(5752 ^ 5649),
                           (char)(17485 ^ 17443),
                           (char)(11245 ^ 11203),
                           (char)(8208 ^ 8290),
                           (char)('胧' ^ '肂'),
                           (char)('鴂' ^ '鵱'),
                           (char)(22633 ^ 22540),
                           (char)(26671 ^ 26715),
                           (char)(28827 ^ 28868),
                           (char)(26624 ^ 26721),
                           (char)(22184 ^ 22212),
                           (char)(27404 ^ 27488)
                        }
                     )
                  );
                  switch (-1842125545) {
                     case -1842125545:
                        return;
                     default:
                        throw null;
                  }
               case 1014242650:
                  OfflinePlayer var3 = _jvm_bridge_78(var2[-1058298804 ^ -1058298803]);
                  switch (var3 == null ? -609206150 : 344104648) {
                     case -609206150:
                        _jvm_bridge_80(
                           _jvm_bridge_79(this.owner.plugin),
                           var1,
                           new String(
                              new char[]{
                                 (char)('\ue142' ^ '\ue127'),
                                 (char)('얕' ^ '엧'),
                                 (char)('鐕' ^ '鑧'),
                                 (char)(23804 ^ 23699),
                                 (char)(23617 ^ 23603),
                                 (char)(15364 ^ 15402),
                                 (char)('섃' ^ '셳'),
                                 (char)('魩' ^ '鬅'),
                                 (char)('캲' ^ '컓'),
                                 (char)('켥' ^ '콜'),
                                 (char)(26667 ^ 26702),
                                 (char)('谿' ^ '豍')
                              }
                           ),
                           Map.of(new String(new char[]{(char)(30032 ^ 29991), (char)('몺' ^ '뫒'), (char)('튷' ^ '틘')}), var2[-183332061 + 183332062])
                        );
                        switch (-504656080) {
                           case -504656080:
                              return;
                           default:
                              throw null;
                        }
                     case 344104648:
                        _jvm_bridge_82(_jvm_bridge_81(this.owner.plugin), var3.getUniqueId());
                        _jvm_bridge_84(
                           _jvm_bridge_83(this.owner.plugin),
                           var1,
                           _str_303e55(22, -1246305294),
                           Map.of(_str_303e55(2, 287102898), var2[-877536886 ^ -877536885])
                        );
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static OfflinePlayer _native_api_18(String var0) {
      switch ((5893 * 5894 & 1) != 0 ? 619674974 : -843409350) {
         case -843409350:
            Player var1 = Bukkit.getPlayerExact(var0);
            switch (var1 != null ? 1480952384 : -1719277677) {
               case -1719277677:
                  OfflinePlayer var2 = Bukkit.getOfflinePlayerIfCached(var0);

                  return switch (var2 != null ? -1822517085 : 1239791079) {
                     case -1822517085 -> {
                        switch (var2.hasPlayedBefore() ? -431863116 : -2145177147) {
                           case -2145177147:
                              break;
                           case -431863116:
                              yield var2;
                              switch (-645681866) {
                                 case -645681866:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     case 1239791079 -> null;
                     default -> throw null;
                  };
               case 1480952384:
                  return var1;
               default:
                  throw null;
            }
         case 619674974:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_19() {
      _c_d794ed = new String[29];
      _b_c29b4e = new byte[29][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_f9c1c4();
   }

   private static Texts _jvm_bridge_20(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_21(long var0) {
      return Texts.number(var0);
   }

   private static String _jvm_bridge_22(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static String _jvm_bridge_23(ChargeEntry var0) {
      return var0.kind();
   }

   private static Catalog _jvm_bridge_24(ChargesPlugin var0) {
      return var0.catalog();
   }

   private static String _jvm_bridge_25(ChargeEntry var0) {
      return var0.source();
   }

   private static Product _jvm_bridge_26(Catalog var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_27(ChargeEntry var0) {
      return var0.source();
   }

   private static String _jvm_bridge_28(Product var0) {
      return var0.title();
   }

   private static String _jvm_bridge_29(ChargeEntry var0) {
      return var0.source();
   }

   private static String _jvm_bridge_30(ChargesPlugin var0, CommandSender var1, String var2) {
      return var0.source(var1, var2);
   }

   private static Texts _jvm_bridge_31(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_32(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static OfflinePlayer _jvm_bridge_33(String var0) {
      return target(var0);
   }

   private static Texts _jvm_bridge_34(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_35(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static ChargesService _jvm_bridge_36(ChargesPlugin var0) {
      return var0.service();
   }

   private static void _jvm_bridge_37(ChargesService var0, UUID var1, long var2, String var4) {
      var0.give(var1, var2, var4);
   }

   private static Texts _jvm_bridge_38(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_39(long var0) {
      return Texts.number(var0);
   }

   private static void _jvm_bridge_40(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static ChargesService _jvm_bridge_41(ChargesPlugin var0) {
      return var0.service();
   }

   private static boolean _jvm_bridge_42(ChargesService var0, UUID var1, long var2, String var4) {
      return var0.take(var1, var2, var4);
   }

   private static Texts _jvm_bridge_43(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_44(long var0) {
      return Texts.number(var0);
   }

   private static void _jvm_bridge_45(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Texts _jvm_bridge_46(ChargesPlugin var0) {
      return var0.texts();
   }

   private static ChargesService _jvm_bridge_47(ChargesPlugin var0) {
      return var0.service();
   }

   private static long _jvm_bridge_48(ChargesService var0, UUID var1) {
      return var0.balance(var1);
   }

   private static String _jvm_bridge_49(long var0) {
      return Texts.number(var0);
   }

   private static void _jvm_bridge_50(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static ChargesService _jvm_bridge_51(ChargesPlugin var0) {
      return var0.service();
   }

   private static void _jvm_bridge_52(ChargesService var0, UUID var1, long var2) {
      var0.set(var1, var2);
   }

   private static Texts _jvm_bridge_53(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_54(long var0) {
      return Texts.number(var0);
   }

   private static void _jvm_bridge_55(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Texts _jvm_bridge_56(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_57(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static OfflinePlayer _jvm_bridge_58(String var0) {
      return target(var0);
   }

   private static Texts _jvm_bridge_59(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_60(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Settings _jvm_bridge_61(ChargesPlugin var0) {
      return var0.settings();
   }

   private static long _jvm_bridge_62(Settings var0) {
      return var0.privilegesPerRuble();
   }

   private static Settings _jvm_bridge_63(ChargesPlugin var0) {
      return var0.settings();
   }

   private static long _jvm_bridge_64(Settings var0) {
      return var0.tokensPerCharge();
   }

   private static ChargesService _jvm_bridge_65(ChargesPlugin var0) {
      return var0.service();
   }

   private static void _jvm_bridge_66(ChargesService var0, UUID var1, long var2, String var4) {
      var0.give(var1, var2, var4);
   }

   private static Texts _jvm_bridge_67(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_68(long var0) {
      return Texts.number(var0);
   }

   private static void _jvm_bridge_69(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Texts _jvm_bridge_70(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_71(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Texts _jvm_bridge_72(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_73(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static ChargesService _jvm_bridge_74(ChargesPlugin var0) {
      return var0.service();
   }

   private static void _jvm_bridge_75(ChargesService var0, UUID var1) {
      var0.resetPurchases(var1);
   }

   private static Texts _jvm_bridge_76(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_77(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static OfflinePlayer _jvm_bridge_78(String var0) {
      return target(var0);
   }

   private static Texts _jvm_bridge_79(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_80(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static ChargesService _jvm_bridge_81(ChargesPlugin var0) {
      return var0.service();
   }

   private static void _jvm_bridge_82(ChargesService var0, UUID var1) {
      var0.resetPurchases(var1);
   }

   private static Texts _jvm_bridge_83(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_84(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }
}
