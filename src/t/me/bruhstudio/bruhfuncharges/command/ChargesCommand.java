package t.me.bruhstudio.bruhfuncharges.command;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.api.ChargeEntry;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;
import t.me.bruhstudio.bruhfuncharges.text.Texts;

public final class ChargesCommand implements CommandExecutor, TabCompleter {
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
   final ChargesCommandMutation chargesCommandMutation = new ChargesCommandMutation(this);
   static final String ADMIN = "bruhfuncharges.admin";
   static final List<String> SUBCOMMANDS = List.of(
      _str_14e168(10, 871213393),
      _str_14e168(11, -777642382),
      _str_14e168(12, 2002706937),
      _str_14e168(7, 1313070494),
      _str_14e168(8, -327393144),
      _str_14e168(6, -1467258387)
   );
   final ChargesPlugin plugin;
   private static String[] _c_579781 = new String[19];
   private static byte[][] _b_8f5bd6 = new byte[19][];

   public ChargesCommand(ChargesPlugin var1) {
      this.plugin = var1;
   }

   public boolean onCommand(CommandSender var1, Command var2, String var3, String[] var4) {
      return this._native_api_19(var1, var2, var3, var4);
   }

   void show(CommandSender var1, UUID var2, String var3) {
      this._native_api_20(var1, var2, var3);
   }

   public String change(CommandSender var1, long var2) {
      return this._native_api_21(var1, var2);
   }

   public String origin(CommandSender var1, ChargeEntry var2) {
      return this._native_api_22(var1, var2);
   }

   public List<String> onTabComplete(CommandSender var1, Command var2, String var3, String[] var4) {
      return this._native_api_23(var1, var2, var3, var4);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_11aa20();
   }

   private static Consumer _lambda_bridge_9(ArrayList var0) {
      return _jvm_bridge_26(var0);
   }

   private static Predicate _lambda_bridge_10(String var0) {
      return _jvm_bridge_27(var0);
   }

   private static void _sec_11aa20() {
   }

   private static List _f_b01ba2() {
      return SUBCOMMANDS;
   }

   private static List _f_a224e2() {
      return SUBCOMMANDS;
   }

   private static String _str_14e168(int var0, int var1) {
      String var2 = _c_579781[var0];
      switch (var2 != null ? 1847741414 : -1804917296) {
         case -1804917296:
            byte[] var3 = _b_8f5bd6[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -107, 89, 40, 14, -73, 30, 94, 103, -84, -82, -25, 91, 8, 20, -75, 57, 115, 91, 52, -12, -59, 10, -2, -111, -33, 84, 34, 105, 38, -81, -61, 107
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1427654968 : -1300618142) {
                  case -1427654968:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-42256753) {
                        case -42256753:
                           continue;
                        default:
                           throw null;
                     }
                  case -1300618142:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_579781[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1847741414:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_8f5bd6[0] = new byte[]{24, 41, -110, 124, 45, 50, -29, 9, 37, -53, 74, 25, -125, 121, 19, 87, -12, 53, -103};
      _b_8f5bd6[1] = new byte[]{0, 3, -84, -27, 38, 67, -63, -121, 51, -25, 100, -65, -102, 79, 106, -37, -32, 30, -84, 25};
      _b_8f5bd6[2] = new byte[]{-19, 3, -16, 64, -40, 24, -127, 53, -48, -31, 40, 37, 101, 80, 126, 97, 11, 1};
      _b_8f5bd6[3] = new byte[]{53, 23, 56, -90, 0, 12, 76, -52, 8, -21, -32, -18};
      _b_8f5bd6[4] = new byte[]{-102, -37, 93};
      _b_8f5bd6[5] = new byte[]{-31, 99, -119, 107, -44, 120, -3, 8, -49, -117, 93, 34, 106, 53, 9, 93};
      _b_8f5bd6[6] = new byte[]{10, 85, -49, -55, 59, 19};
      _b_8f5bd6[7] = new byte[]{121, -31, 24, 37, 93, -81, 116, 68, 91, 7, -41};
      _b_8f5bd6[8] = new byte[]{126, 88, 39, -118, 93, 31, 65, -32};
      _b_8f5bd6[9] = new byte[]{37, -3, 113, -11, 8, -16, 24, -112, 17, 1, -78, -83};
      _b_8f5bd6[10] = new byte[]{-93, -103, -77, 88};
      _b_8f5bd6[11] = new byte[]{-109, 38, -27, -70};
      _b_8f5bd6[12] = new byte[]{31, -35, 2};
      _b_8f5bd6[13] = new byte[]{43, 104, 88, 126, 74, 58, 37, 27, 93, -60, -102, 42, -20, 52};
      _b_8f5bd6[14] = new byte[]{-40, 63, -116, -35, -30, 124, -82, -76, -31, -35, 82, -122, 89, 122, 17, -6, 112, 58, -123, 39, -118, 120, 92, 78};
   }

   private static void _str_chunk_1() {
      _b_8f5bd6[15] = new byte[]{83, -109, -46, 35, 50, -58, -78, 72, 55};
      _b_8f5bd6[16] = new byte[]{66, 72, -4, -107, 47, 2, -119};
      _b_8f5bd6[17] = new byte[]{-17, -37, 35, -13, -39};
      _b_8f5bd6[18] = new byte[]{-105, 58, 126, 100, -75, 124};
   }

   private boolean _native_api_19(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((2517 * 2518 & 1) != 0 ? 283562003 : -442608373) {
         case -442608373:
            switch (var4.length == 0 ? 1356928983 : -1439669530) {
               case -1439669530:
                  String var8 = var4[-1304621324 ^ -1304621324].toLowerCase(Locale.ROOT);
                  switch (!_jvm_bridge_31().contains(var8) ? -1803221844 : 1815327774) {
                     case -1803221844:
                        switch (!var1.hasPermission(_str_14e168(1, -2081347337)) ? -1250873022 : -1985575012) {
                           case -1985575012:
                              OfflinePlayer var6 = _jvm_bridge_34(var4[(94649110 ^ -94649110) + ((94649110 & -94649110) << 1)]);
                              switch (var6 == null ? 1789549611 : 1968553643) {
                                 case 1789549611:
                                    _jvm_bridge_36(
                                       _jvm_bridge_35(this.plugin),
                                       var1,
                                       _str_14e168(3, -949863227),
                                       Map.of(_str_14e168(4, 1696262776), var4[(53410013 ^ -53410013) + ((53410013 & -53410013) << 1)])
                                    );
                                    return ((1858568860 ^ 1858568861) != 0);
                                 case 1968553643:
                                    _jvm_bridge_37(this, var1, var6.getUniqueId(), switch (var6.getName() == null ? -1225307846 : -1449618651) {
                                       case -1449618651 -> var6.getName();
                                       case -1225307846 -> {
                                          yield var4[(158503854 ^ -158503854) + ((158503854 & -158503854) << 1)];
                                          switch (713657312) {
                                             case 713657312:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    });
                                    return (((156324736 ^ -156324735) + ((156324736 & -156324735) << 1)) != 0);
                                 default:
                                    throw null;
                              }
                           case -1250873022:
                              _jvm_bridge_33(_jvm_bridge_32(this.plugin), var1, _str_14e168(2, 564799517));
                              return ((-263018804 + 263018805) != 0);
                           default:
                              throw null;
                        }
                     case 1815327774:
                        switch (!var1.hasPermission(_str_14e168(1, -2081347337)) ? 1849498105 : -1245818020) {
                           case -1245818020:
                              int var7;
                              var7 = -188102640 ^ 188102639;
                              label111:
                              switch (var8.hashCode()) {
                                 case -934641255:
                                    switch (var8.equals(_str_14e168(6, -1467258387)) ? -904726103 : 472413171) {
                                       case -904726103:
                                          var7 = -5435973 + 5435973;
                                          switch (582907547) {
                                             case 582907547:
                                                break label111;
                                             default:
                                                throw null;
                                          }
                                       case 472413171:
                                          break label111;
                                       default:
                                          throw null;
                                    }
                                 case -67186137:
                                    switch (var8.equals(_str_14e168(7, 1313070494)) ? -1957589819 : -502119313) {
                                       case -1957589819:
                                          var7 = 654046107 ^ 654046106;
                                          switch (493582449) {
                                             case 493582449:
                                                break label111;
                                             default:
                                                throw null;
                                          }
                                       case -502119313:
                                          break label111;
                                       default:
                                          throw null;
                                    }
                                 case 24489626:
                                    switch (var8.equals(_str_14e168(8, -327393144)) ? 220974356 : -1777112064) {
                                       case -1777112064:
                                          break;
                                       case 220974356:
                                          var7 = (56912000 ^ -56911998) + ((56912000 & -56911998) << 1);
                                          break;
                                       default:
                                          throw null;
                                    }
                              }

                              switch (var7) {
                                 case 0:
                                    _jvm_bridge_40(this.plugin);
                                    _jvm_bridge_42(_jvm_bridge_41(this.plugin), var1, _str_14e168(9, -1842036527));
                                    switch (1491271027) {
                                       case 1491271027:
                                          return ((-164975587 + 164975588) != 0);
                                       default:
                                          throw null;
                                    }
                                 case 1:
                                    _jvm_bridge_43(this.chargesCommandMutation, var1, var4);
                                    switch (688672081) {
                                       case 688672081:
                                          return ((-164975587 + 164975588) != 0);
                                       default:
                                          throw null;
                                    }
                                 case 2:
                                    _jvm_bridge_44(this.chargesCommandMutation, var1, var4);
                                    switch (-819965984) {
                                       case -819965984:
                                          return ((-164975587 + 164975588) != 0);
                                       default:
                                          throw null;
                                    }
                                 default:
                                    _jvm_bridge_45(this.chargesCommandMutation, var1, var8, var4);
                                    return ((-164975587 + 164975588) != 0);
                              }
                           case 1849498105:
                              _jvm_bridge_39(_jvm_bridge_38(this.plugin), var1, _str_14e168(5, 181618705));
                              return (((174684459 ^ -174684458) + ((174684459 & -174684458) << 1)) != 0);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1356928983:
                  switch (!(var1 instanceof Player) ? -807979245 : -233116654) {
                     case -807979245:
                        _jvm_bridge_29(_jvm_bridge_28(this.plugin), var1, _str_14e168(0, 499647208));
                        return (((1720065 ^ -1720064) + ((1720065 & -1720064) << 1)) != 0);
                     case -233116654:
                        Player var5 = (Player)var1;
                        _jvm_bridge_30(this, var1, var5.getUniqueId(), var5.getName());
                        return (((150227984 ^ -150227983) + ((150227984 & -150227983) << 1)) != 0);
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 283562003:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20(CommandSender var1, UUID var2, String var3) {
      switch ((6283 * 6284 & 1) != 0 ? -200864409 : 948190752) {
         case -200864409:
            throw null;
         case 948190752:
            _jvm_bridge_50(
               _jvm_bridge_46(this.plugin),
               var1,
               new String(
                  new char[]{
                     (char)('\ue7f7' ^ '\ue795'),
                     (char)(12190 ^ 12287),
                     (char)('쑍' ^ '쐡'),
                     (char)('칁' ^ '츠'),
                     (char)('萶' ^ '葘'),
                     (char)('랸' ^ '럛'),
                     (char)('ꝃ' ^ 'Ꜧ')
                  }
               ),
               Map.of(
                  new String(new char[]{(char)('씲' ^ '악'), (char)(12673 ^ 12777), (char)(32193 ^ 32174)}),
                  var3,
                  new String(new char[]{(char)(5269 ^ 5350), (char)('茕' ^ '荠'), (char)('뎲' ^ '돟')}),
                  _jvm_bridge_49(_jvm_bridge_48(_jvm_bridge_47(this.plugin), var2))
               )
            );
            return;
         default:
            throw null;
      }
   }

   private String _native_api_21(CommandSender var1, long var2) {
      switch ((277 * 278 & 1) != 0 ? -2104640712 : -2097737210) {
         case -2104640712:
            throw null;
         case -2097737210:
            return _jvm_bridge_51(this.chargesCommandMutation, var1, var2);
         default:
            throw null;
      }
   }

   private String _native_api_22(CommandSender var1, ChargeEntry var2) {
      switch ((4679 * 4680 & 1) != 0 ? -872069495 : 1996388252) {
         case -872069495:
            throw null;
         case 1996388252:
            return _jvm_bridge_52(this.chargesCommandMutation, var1, var2);
         default:
            throw null;
      }
   }

   private List<String> _native_api_23(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((6891 * 6892 & 1) != 0 ? -1359344710 : 1974453031) {
         case -1359344710:
            throw null;
         case 1974453031:
            switch (!var1.hasPermission(
                  new String(
                     new char[]{
                        (char)('\uec27' ^ '\uec45'),
                        (char)('먢' ^ '멐'),
                        (char)(6036 ^ 6113),
                        (char)('쟖' ^ '잾'),
                        (char)(6800 ^ 6902),
                        (char)(17965 ^ 18008),
                        (char)('ꏸ' ^ 'ꎖ'),
                        (char)('랞' ^ '럽'),
                        (char)(11453 ^ 11477),
                        (char)(4757 ^ 4852),
                        (char)('퉸' ^ '툊'),
                        (char)(31345 ^ 31254),
                        (char)('꾽' ^ '꿘'),
                        (char)('\uee43' ^ '\uee30'),
                        (char)(17998 ^ 18016),
                        (char)('\uea29' ^ '\uea48'),
                        (char)('믅' ^ '뮡'),
                        (char)('ꄫ' ^ 'ꅆ'),
                        (char)(10202 ^ 10163),
                        (char)(13849 ^ 13943)
                     }
                  )
               )
               ? -1912685533
               : 315846769) {
               case -1912685533:
                  return List.of();
               case 315846769:
                  ArrayList var5;
                  var5 = new ArrayList();
                  label39:
                  switch (var4.length == (22022085 ^ -22022084) + ((22022085 & -22022084) << 1) ? -1941958698 : -1065211150) {
                     case -1941958698:
                        var5.addAll(_jvm_bridge_53());
                        switch (-1097107507) {
                           case -1097107507:
                              break label39;
                           default:
                              throw null;
                        }
                     case -1065211150:
                        switch (var4.length == (-312126262 ^ -312126264) ? -1243491272 : -1106381480) {
                           case -1243491272:
                              Bukkit.getOnlinePlayers().forEach(_jvm_bridge_54(var5));
                              switch (7463531) {
                                 case 7463531:
                                    break label39;
                                 default:
                                    throw null;
                              }
                           case -1106381480:
                              return List.of();
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }

                  String var6 = var4[var4.length - ((222698884 ^ -222698883) + ((222698884 & -222698883) << 1))].toLowerCase(Locale.ROOT);
                  var5.removeIf(_jvm_bridge_55(var6));
                  return var5;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_24(String var0, String var1) {
      switch ((3034 * 3035 & 1) != 0 ? 1453135682 : -1869026620) {
         case -1869026620:
            return ((switch (!var1.toLowerCase(Locale.ROOT).startsWith(var0) ? 1575099998 : 622348262) {
               case 622348262 -> 79979092 ^ 79979092;
               case 1575099998 -> {
                  yield -35140952 + 35140953;
                  switch (513757872) {
                     case 513757872:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 1453135682:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_25(ArrayList var0, Player var1) {
      switch ((581 * 582 & 1) != 0 ? -673019332 : 427274132) {
         case -673019332:
            throw null;
         case 427274132:
            var0.add(var1.getName());
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_26(ArrayList var0) {
      return var1 -> _native_api_25(var0, var1);
   }

   private static Predicate _jvm_bridge_27(String var0) {
      return var1 -> _native_api_24(var0, var1);
   }

   private static Texts _jvm_bridge_28(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_29(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static void _jvm_bridge_30(ChargesCommand var0, CommandSender var1, UUID var2, String var3) {
      var0.show(var1, var2, var3);
   }

   private static List _jvm_bridge_31() {
      return _f_b01ba2();
   }

   private static Texts _jvm_bridge_32(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_33(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static OfflinePlayer _jvm_bridge_34(String var0) {
      return ChargesCommandMutation.target(var0);
   }

   private static Texts _jvm_bridge_35(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_36(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_37(ChargesCommand var0, CommandSender var1, UUID var2, String var3) {
      var0.show(var1, var2, var3);
   }

   private static Texts _jvm_bridge_38(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_39(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static void _jvm_bridge_40(ChargesPlugin var0) {
      var0.reloadAll();
   }

   private static Texts _jvm_bridge_41(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_42(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static void _jvm_bridge_43(ChargesCommandMutation var0, CommandSender var1, String[] var2) {
      var0.resetLimits(var1, var2);
   }

   private static void _jvm_bridge_44(ChargesCommandMutation var0, CommandSender var1, String[] var2) {
      var0.cashback(var1, var2);
   }

   private static void _jvm_bridge_45(ChargesCommandMutation var0, CommandSender var1, String var2, String[] var3) {
      var0.change(var1, var2, var3);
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

   private static String _jvm_bridge_51(ChargesCommandMutation var0, CommandSender var1, long var2) {
      return var0.change(var1, var2);
   }

   private static String _jvm_bridge_52(ChargesCommandMutation var0, CommandSender var1, ChargeEntry var2) {
      return var0.origin(var1, var2);
   }

   private static List _jvm_bridge_53() {
      return _f_a224e2();
   }

   private static Consumer _jvm_bridge_54(ArrayList var0) {
      return _lambda_bridge_9(var0);
   }

   private static Predicate _jvm_bridge_55(String var0) {
      return _lambda_bridge_10(var0);
   }
}
