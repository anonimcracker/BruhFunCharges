package t.me.bruhstudio.bruhfuncharges;

import java.nio.charset.StandardCharsets;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfuncharges.config.Conf;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;
import t.me.bruhstudio.bruhfuncharges.gui.Guis;
import t.me.bruhstudio.bruhfuncharges.text.Texts;

final class ChargesPluginSchedule {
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
   private final ChargesPlugin owner;
   private static String[] _c_2936a6;
   private static byte[][] _b_f8ae8f;

   ChargesPluginSchedule(ChargesPlugin var1) {
      this.owner = var1;
   }

   void scheduleWeekly() {
      this._native_api_21();
   }

   void weekly() {
      this._native_api_22();
   }

   void scheduleBurn() {
      this._native_api_23();
   }

   void burn() {
      this._native_api_24();
   }

   void changed(UUID var1, long var2, String var4, String var5) {
      this._native_api_25(var1, var2, var4, var5);
   }

   String source(CommandSender var1, String var2) {
      return this._native_api_26(var1, var2);
   }

   private static Runnable _lambda_bridge_10(ChargesPluginSchedule var0) {
      return _jvm_bridge_30(var0);
   }

   private static Runnable _lambda_bridge_11(ChargesPluginSchedule var0) {
      return _jvm_bridge_31(var0);
   }

   private static Runnable _lambda_bridge_12(ChargesPluginSchedule var0) {
      return _jvm_bridge_32(var0);
   }

   private static Runnable _lambda_bridge_13(ChargesPluginSchedule var0, ChargesService.Burned var1) {
      switch ((8471 * 8472 & 1) != 0 ? -770445604 : 1002865820) {
         case -770445604:
            throw null;
         case 1002865820:
            return _jvm_bridge_33(var0, var1);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_14(ChargesPluginSchedule var0) {
      return _jvm_bridge_34(var0);
   }

   private static void _sec_fda724() {
   }

   static {
      _native_clinit_35();
   }

   private static String _str_370679(int var0, int var1) {
      String var2 = _c_2936a6[var0];
      switch (var2 != null ? 1987118490 : -1671022718) {
         case -1671022718:
            byte[] var3 = _b_f8ae8f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -117,
               -14,
               -14,
               62,
               -107,
               -18,
               -50,
               -31,
               -21,
               -122,
               -115,
               101,
               48,
               37,
               17,
               -27,
               30,
               -114,
               -108,
               11,
               -124,
               -51,
               -27,
               -10,
               13,
               -59,
               42,
               -69,
               -32,
               102,
               -111,
               -49
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1806388005 : -1356384481) {
                  case -1356384481:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_2936a6[var0] = var7;
                     return var7;
                  case 1806388005:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1746259218) {
                        case 1746259218:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1987118490:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_f8ae8f[0] = new byte[]{-108};
      _b_f8ae8f[1] = new byte[]{-71, 39, -40, -78, -28, 46, -17, 97, -106, 8, -86, -24, 88, -31};
      _b_f8ae8f[2] = new byte[]{102, 110, -110, 28, 96, 118, -6, -61, 6, 15, -4, 73, -63, -79, 113, -41, -67, 21, -31, 41, 107, 69, -125, -40};
      _b_f8ae8f[3] = new byte[]{-72, 18, 92, -26, -27, 28, 118, 59, -123};
      _b_f8ae8f[4] = new byte[]{17, 118, 49, 84, 64, 103, 14};
      _b_f8ae8f[5] = new byte[]{-35, -18, -2, 63, -41};
      _b_f8ae8f[6] = new byte[]{-51, -83, -79, -108, -45, -80};
   }

   private void _native_api_21() {
      switch ((1859 * 1860 & 1) != 0 ? 364425080 : -236037469) {
         case -236037469:
            switch (this.owner.weeklyTask != null ? -1495554873 : 359158916) {
               case -1495554873:
                  this.owner.weeklyTask.cancel();
                  this.owner.weeklyTask = null;
               case 359158916:
                  switch (_jvm_bridge_36(this.owner.settings) ? 1013390779 : -562031783) {
                     case 1013390779:
                        this.owner.weeklyTask = Bukkit.getScheduler()
                           .runTaskTimerAsynchronously(
                              this.owner, _jvm_bridge_37(this), 5263930354150548363L ^ 5263930354150548383L, -2390292178262247432L ^ -2390292178262248632L
                           );
                     case -562031783:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 364425080:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_22() {
      switch ((9919 * 9920 & 1) != 0 ? -1217087296 : 645747739) {
         case -1217087296:
            throw null;
         case 645747739:
            ZonedDateTime var1 = ZonedDateTime.now(_jvm_bridge_38(this.owner.settings));
            LocalDate var2 = var1.toLocalDate().with(TemporalAdjusters.previousOrSame(_jvm_bridge_39(this.owner.settings)));
            switch (var2.equals(var1.toLocalDate()) ? 270166877 : 1776363914) {
               case 270166877:
                  var2 = switch (var1.toLocalTime().isBefore(_jvm_bridge_40(this.owner.settings)) ? 759299057 : 418704227) {
                     case 418704227 -> {
                     }
                     case 759299057 -> var2.minusWeeks(1L);
                     default -> throw null;
                  };
               case 1776363914:
                  String var3 = var2.toString();
                  String var4 = _jvm_bridge_41(
                     this.owner.service,
                     new String(
                        new char[]{
                           (char)('诛' ^ '讷'),
                           (char)(12116 ^ 12093),
                           (char)('ꖜ' ^ 'ꗱ'),
                           (char)('鄞' ^ '酷'),
                           (char)('\udf9e' ^ '\udfea'),
                           (char)('\ue76f' ^ '\ue71c'),
                           (char)('췍' ^ '춒'),
                           (char)(26873 ^ 26766),
                           (char)(24427 ^ 24334),
                           (char)('\ua4cb' ^ '꒮'),
                           (char)('舻' ^ '艐')
                        }
                     )
                  );
                  switch (!var3.equals(var4) ? -1342130867 : 1983298091) {
                     case -1342130867:
                        _jvm_bridge_42(
                           this.owner.service,
                           new String(
                              new char[]{
                                 (char)(29656 ^ 29620),
                                 (char)('\ue5d4' ^ '\ue5bd'),
                                 (char)('\udd17' ^ '\udd7a'),
                                 (char)('헍' ^ '햤'),
                                 (char)(23455 ^ 23531),
                                 (char)(13017 ^ 12970),
                                 (char)('뒗' ^ '듈'),
                                 (char)('镒' ^ '锥'),
                                 (char)('黧' ^ '麂'),
                                 (char)(20579 ^ 20486),
                                 (char)('혫' ^ '홀')
                              }
                           ),
                           var3
                        );
                        switch (var4 != null ? -1288048888 : -2018716684) {
                           case -2018716684:
                              break;
                           case -1288048888:
                              _jvm_bridge_43(this.owner.service, null);
                              _jvm_bridge_44(this.owner)
                                 .info(
                                    new String(
                                          new char[]{
                                             (char)(5487 ^ 4434),
                                             (char)(8861 ^ 9896),
                                             (char)(16732 ^ 17768),
                                             (char)('깕' ^ 'ꩠ'),
                                             (char)('陦' ^ '鉝'),
                                             (char)('푆' ^ '퀊'),
                                             (char)('鸘' ^ '騥'),
                                             (char)('쐊' ^ '쁁'),
                                             (char)('뙅' ^ '뉰'),
                                             (char)('麼' ^ '麜'),
                                             (char)('쎻' ^ '잀'),
                                             (char)(17007 ^ 18007),
                                             (char)(19437 ^ 20433),
                                             (char)('앦' ^ '셞'),
                                             (char)(16190 ^ 15228),
                                             (char)('쪬' ^ '컧'),
                                             (char)('\ue179' ^ '\ue159'),
                                             (char)(10918 ^ 11929),
                                             (char)(15233 ^ 16319),
                                             (char)(24897 ^ 25979),
                                             (char)(13413 ^ 12326),
                                             (char)('킀' ^ '풿'),
                                             (char)('遽' ^ '鑃'),
                                             (char)(7803 ^ 6721),
                                             (char)(15545 ^ 15513),
                                             (char)('쬓' ^ '켭'),
                                             (char)('ꈤ' ^ 'ꘕ'),
                                             (char)('\ue526' ^ '\ue11b'),
                                             (char)(30397 ^ 29438),
                                             (char)(27855 ^ 26868),
                                             (char)('覊' ^ '趿'),
                                             (char)('\ueb72' ^ '\uef4f'),
                                             (char)('쬺' ^ '콱'),
                                             (char)(31447 ^ 31479),
                                             (char)(11186 ^ 11162),
                                             (char)(14307 ^ 13278),
                                             (char)(7710 ^ 6699),
                                             (char)(6087 ^ 5107),
                                             (char)(29946 ^ 28879),
                                             (char)(12052 ^ 11055),
                                             (char)('ꕫ' ^ 'ꄤ'),
                                             (char)('쐀' ^ '쐠'),
                                             (char)('볷' ^ '뢶'),
                                             (char)('혆' ^ '혦')
                                          }
                                       )
                                       + var3
                                       + _str_370679(0, 2004575030)
                                 );
                              Bukkit.getScheduler().runTask(this.owner, _jvm_bridge_45(this));
                              break;
                           default:
                              throw null;
                        }
                     case 1983298091:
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

   private void _native_api_23() {
      switch ((2323 * 2324 & 1) != 0 ? -654784722 : -428202931) {
         case -654784722:
            throw null;
         case -428202931:
            switch (this.owner.burnTask != null ? -374932284 : -102752442) {
               case -374932284:
                  this.owner.burnTask.cancel();
                  this.owner.burnTask = null;
               case -102752442:
                  switch (_jvm_bridge_46(this.owner.settings) ? -596764595 : -1965063708) {
                     case -596764595:
                        long var1 = _jvm_bridge_47(this.owner.settings);
                        this.owner.burnTask = Bukkit.getScheduler().runTaskTimerAsynchronously(this.owner, _jvm_bridge_48(this), var1, var1);
                     case -1965063708:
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

   private void _native_api_24() {
      switch ((830 * 831 & 1) != 0 ? 932463297 : 1694698796) {
         case 932463297:
            throw null;
         case 1694698796:
            Iterator var1 = _jvm_bridge_49(this.owner.service).iterator();

            while (true) {
               switch (var1.hasNext() ? -39633527 : -369903233) {
                  case -369903233:
                     return;
                  case -39633527:
                     ChargesService.Burned var2 = (ChargesService.Burned)var1.next();
                     Bukkit.getScheduler().runTask(this.owner, _jvm_bridge_50(this, var2));
                     switch (-2013864002) {
                        case -2013864002:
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

   private void _native_api_25(UUID var1, long var2, String var4, String var5) {
      switch ((1998 * 1999 & 1) != 0 ? -1313542854 : 1604531199) {
         case -1313542854:
            throw null;
         case 1604531199:
            Player var6 = Bukkit.getPlayer(var1);
            switch (var6 != null ? -97406397 : -2103230834) {
               case -97406397:
                  _jvm_bridge_51(this.owner.guis, var1);
                  switch (var4.equals(new String(new char[]{(char)('鼒' ^ '齕'), (char)('迩' ^ '辠'), (char)(20779 ^ 20861), (char)('\ue0ef' ^ '\ue0aa')}))
                     ? 570614777
                     : 387621747) {
                     case 387621747:
                        break;
                     case 570614777:
                        switch (_jvm_bridge_52(this.owner.settings) ? -284098012 : -1947398615) {
                           case -1947398615:
                              return;
                           case -284098012:
                              _jvm_bridge_55(
                                 this.owner.texts,
                                 var6,
                                 new String(
                                    new char[]{
                                       (char)('흈' ^ '휦'),
                                       (char)('\ue046' ^ '\ue029'),
                                       (char)(19007 ^ 19019),
                                       (char)('\ud9ca' ^ '\ud9a3'),
                                       (char)('ꅲ' ^ 'ꄔ'),
                                       (char)(14153 ^ 14128),
                                       (char)(16400 ^ 16446),
                                       (char)(12392 ^ 12303),
                                       (char)(19289 ^ 19248),
                                       (char)('脍' ^ '腻'),
                                       (char)(32254 ^ 32155)
                                    }
                                 ),
                                 Map.of(
                                    new String(new char[]{(char)(9512 ^ 9563), (char)('썕' ^ '쌠'), (char)('쭶' ^ '쬛')}),
                                    _jvm_bridge_53(var2),
                                    new String(
                                       new char[]{
                                          (char)('뢫' ^ '룄'),
                                          (char)(19106 ^ 19152),
                                          (char)(6558 ^ 6647),
                                          (char)(14331 ^ 14236),
                                          (char)(18762 ^ 18723),
                                          (char)('믄' ^ '뮪')
                                       }
                                    ),
                                    _jvm_bridge_54(this, var6, var5)
                                 )
                              );
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -2103230834:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_26(CommandSender var1, String var2) {
      switch ((385 * 386 & 1) != 0 ? -335274414 : -1865031580) {
         case -1865031580:
            return switch (_jvm_bridge_57(
                     _jvm_bridge_56(this.owner.settings),
                     new String(
                        new char[]{
                           (char)(19795 ^ 19712),
                           (char)(15859 ^ 15772),
                           (char)('\uaaf8' ^ 'ꪍ'),
                           (char)('ꯁ' ^ 'ꮳ'),
                           (char)('휂' ^ '흡'),
                           (char)(16418 ^ 16455),
                           (char)(15621 ^ 15734),
                           (char)('藜' ^ '藲'),
                           (char)(24509 ^ 24566),
                           (char)('쩮' ^ '쨀'),
                           (char)(17000 ^ 16903),
                           (char)('풢' ^ '퓕'),
                           (char)(24205 ^ 24291)
                        }
                     )
                  )
                  .contains(var2)
               ? 111429585
               : -1483125236) {
               case -1483125236 -> var2;
               case 111429585 -> {
                  yield _jvm_bridge_58(
                     this.owner.texts,
                     var1,
                     new String(
                           new char[]{
                              (char)('酘' ^ '鄫'),
                              (char)(4758 ^ 4857),
                              (char)('\ue589' ^ '\ue5fc'),
                              (char)(5546 ^ 5592),
                              (char)(9717 ^ 9622),
                              (char)('\uede6' ^ '\ued83'),
                              (char)('踃' ^ '踭')
                           }
                        )
                        + var2
                  );
                  switch (-938583028) {
                     case -938583028:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case -335274414:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_27(ChargesService.Burned var1) {
      switch ((9410 * 9411 & 1) != 0 ? -978116423 : -1307524343) {
         case -1307524343:
            Player var2 = Bukkit.getPlayer(_jvm_bridge_59(var1));
            switch (var2 != null ? 582415578 : 1514220946) {
               case 582415578:
                  _jvm_bridge_61(this.owner.guis, _jvm_bridge_60(var1));
                  switch (_jvm_bridge_62(this.owner.settings) ? -655922145 : 1110351468) {
                     case -655922145:
                        _jvm_bridge_65(
                           this.owner.texts,
                           var2,
                           new String(
                              new char[]{
                                 (char)('\udcc8' ^ '\udca6'),
                                 (char)('쇻' ^ '솔'),
                                 (char)(11897 ^ 11789),
                                 (char)('ꏵ' ^ 'ꎜ'),
                                 (char)(28800 ^ 28902),
                                 (char)('윂' ^ '읻'),
                                 (char)('ꅀ' ^ 'ꅮ'),
                                 (char)(9127 ^ 9157),
                                 (char)('굟' ^ '괪'),
                                 (char)('踋' ^ '蹹'),
                                 (char)('\ue019' ^ '\ue077')
                              }
                           ),
                           Map.of(new String(new char[]{(char)('ꯔ' ^ 'ꮧ'), (char)(7438 ^ 7547), (char)('鲪' ^ '鳇')}), _jvm_bridge_64(_jvm_bridge_63(var1)))
                        );
                     case 1110351468:
                        break;
                     default:
                        throw null;
                  }
               case 1514220946:
                  return;
               default:
                  throw null;
            }
         case -978116423:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_28() {
      switch ((6418 * 6419 & 1) != 0 ? 15629616 : 1627097579) {
         case 15629616:
            throw null;
         case 1627097579:
            Bukkit.getOnlinePlayers().forEach(_jvm_bridge_66(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_29(Player var1) {
      switch ((1584 * 1585 & 1) != 0 ? -200802837 : -1907238353) {
         case -1907238353:
            _jvm_bridge_67(this.owner.guis, var1.getUniqueId());
            return;
         case -200802837:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_30(ChargesPluginSchedule var0) {
      return var0::weekly;
   }

   private static Runnable _jvm_bridge_31(ChargesPluginSchedule var0) {
      return () -> this._native_api_28();
   }

   private static Runnable _jvm_bridge_32(ChargesPluginSchedule var0) {
      return var0::burn;
   }

   private static Runnable _jvm_bridge_33(ChargesPluginSchedule var0, ChargesService.Burned var1) {
      return () -> this._native_api_27(var1);
   }

   private static Consumer _jvm_bridge_34(ChargesPluginSchedule var0) {
      return var1 -> this._native_api_29(var1);
   }

   private static void _native_clinit_35() {
      _c_2936a6 = new String[7];
      _b_f8ae8f = new byte[7][];
      _str_chunk_0();
      _sec_fda724();
   }

   private static boolean _jvm_bridge_36(Settings var0) {
      return var0.weeklyEnabled();
   }

   private static Runnable _jvm_bridge_37(ChargesPluginSchedule var0) {
      return _lambda_bridge_10(var0);
   }

   private static ZoneId _jvm_bridge_38(Settings var0) {
      return var0.weeklyZone();
   }

   private static DayOfWeek _jvm_bridge_39(Settings var0) {
      return var0.weeklyDay();
   }

   private static LocalTime _jvm_bridge_40(Settings var0) {
      return var0.weeklyTime();
   }

   private static String _jvm_bridge_41(ChargesService var0, String var1) {
      return var0.meta(var1);
   }

   private static void _jvm_bridge_42(ChargesService var0, String var1, String var2) {
      var0.setMeta(var1, var2);
   }

   private static void _jvm_bridge_43(ChargesService var0, UUID var1) {
      var0.resetPurchases(var1);
   }

   private static Logger _jvm_bridge_44(ChargesPlugin var0) {
      return var0.getLogger();
   }

   private static Runnable _jvm_bridge_45(ChargesPluginSchedule var0) {
      return _lambda_bridge_11(var0);
   }

   private static boolean _jvm_bridge_46(Settings var0) {
      return var0.burnEnabled();
   }

   private static long _jvm_bridge_47(Settings var0) {
      return var0.burnIntervalTicks();
   }

   private static Runnable _jvm_bridge_48(ChargesPluginSchedule var0) {
      return _lambda_bridge_12(var0);
   }

   private static List _jvm_bridge_49(ChargesService var0) {
      return var0.burnExpired();
   }

   private static Runnable _jvm_bridge_50(ChargesPluginSchedule var0, ChargesService.Burned var1) {
      return _lambda_bridge_13(var0, var1);
   }

   private static void _jvm_bridge_51(Guis var0, UUID var1) {
      var0.refresh(var1);
   }

   private static boolean _jvm_bridge_52(Settings var0) {
      return var0.notifyGive();
   }

   private static String _jvm_bridge_53(long var0) {
      return Texts.number(var0);
   }

   private static String _jvm_bridge_54(ChargesPluginSchedule var0, CommandSender var1, String var2) {
      return var0.source(var1, var2);
   }

   private static void _jvm_bridge_55(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Conf _jvm_bridge_56(Settings var0) {
      return var0.conf();
   }

   private static List _jvm_bridge_57(Conf var0, String var1) {
      return var0.list(var1);
   }

   private static String _jvm_bridge_58(Texts var0, CommandSender var1, String var2) {
      return var0.value(var1, var2);
   }

   private static UUID _jvm_bridge_59(ChargesService.Burned var0) {
      return var0.player();
   }

   private static UUID _jvm_bridge_60(ChargesService.Burned var0) {
      return var0.player();
   }

   private static void _jvm_bridge_61(Guis var0, UUID var1) {
      var0.refresh(var1);
   }

   private static boolean _jvm_bridge_62(Settings var0) {
      return var0.notifyBurn();
   }

   private static long _jvm_bridge_63(ChargesService.Burned var0) {
      return var0.amount();
   }

   private static String _jvm_bridge_64(long var0) {
      return Texts.number(var0);
   }

   private static void _jvm_bridge_65(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_66(ChargesPluginSchedule var0) {
      return _lambda_bridge_14(var0);
   }

   private static void _jvm_bridge_67(Guis var0, UUID var1) {
      var0.refresh(var1);
   }
}
