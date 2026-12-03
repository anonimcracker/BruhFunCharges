package t.me.bruhstudio.bruhfuncharges.config;

import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Durations {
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
   private static final Pattern PART = Pattern.compile(_str_7ead3b(0, 1420944783), 2);
   private static String[] _c_64f8ce = new String[7];
   private static byte[][] _b_78cc58 = new byte[7][];

   private Durations() {
   }

   public static long parseMillis(String var0) {
      return _native_api_9(var0);
   }

   static {
      _str_chunk_0();
      _sec_7f3440();
   }

   private static void _sec_7f3440() {
   }

   private static Pattern _f_5e3628() {
      return PART;
   }

   private static String _str_7ead3b(int var0, int var1) {
      String var2 = _c_64f8ce[var0];
      switch (var2 != null ? -782862015 : -136812552) {
         case -782862015:
            return var2;
         case -136812552:
            byte[] var3 = _b_78cc58[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               109,
               -35,
               85,
               124,
               -90,
               124,
               -117,
               119,
               103,
               104,
               -23,
               74,
               46,
               80,
               -24,
               9,
               52,
               69,
               35,
               -87,
               -101,
               -119,
               -45,
               -50,
               -46,
               -7,
               -70,
               -65,
               -72,
               59,
               -98,
               -73
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1835507618 : -628461853) {
                  case -628461853:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_64f8ce[var0] = var7;
                     return var7;
                  case 1835507618:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-72743783) {
                        case -72743783:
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
      _b_78cc58[0] = new byte[]{-54, 100, -128, 3, 0, -59, 73, 9, -64, -42, 60, 118, -52, -58, 4, 116};
      _b_78cc58[1] = new byte[]{86, 59, -76, -45, -34, -113, 97, -44, 19, -43, 5, -28, 79, -89};
      _b_78cc58[2] = new byte[]{70, 15, -63, 125, -107, -86, 75, 118, 76, -81, 108, 69, 25, -118, 124, 24, 81, -112, -94, -88, -78, 79, 65, -61};
      _b_78cc58[3] = new byte[]{34, -127, 63, -121, -86, 50, -9, -114, 117};
      _b_78cc58[4] = new byte[]{115, -12, 92, 53, -9, 88, -127};
      _b_78cc58[5] = new byte[]{42, -124, -109, 94, -11};
      _b_78cc58[6] = new byte[]{-110, -59, -33, -11, 89, 101};
   }

   private static long _native_api_9(String var0) {
      switch ((8529 * 8530 & 1) != 0 ? -255376007 : -1093998750) {
         case -1093998750:
            switch (var0 != null ? -215567 : -1841054591) {
               case -215567:
                  switch (!var0.isBlank() ? -366486668 : 556902024) {
                     case -366486668:
                        switch (!var0.equals(new String(new char[]{(char)('랔' ^ '랤')})) ? -1360514705 : 1181183996) {
                           case -1360514705:
                              Matcher var1 = _jvm_bridge_10().matcher(var0);
                              long var2 = 0L;

                              while (true) {
                                 switch (var1.find() ? 800789584 : -170003146) {
                                    case -170003146:
                                       switch (var2 == 0L ? -1115129518 : 1811697459) {
                                          case -1115129518:
                                             throw new IllegalArgumentException(
                                                new String(
                                                      new char[]{
                                                         (char)(4525 ^ 5520),
                                                         (char)(8355 ^ 9366),
                                                         (char)('놟' ^ '놿'),
                                                         (char)(6544 ^ 7635),
                                                         (char)(30933 ^ 31969),
                                                         (char)(25179 ^ 26219),
                                                         (char)(31642 ^ 32673),
                                                         (char)(15439 ^ 14449),
                                                         (char)(29183 ^ 30142),
                                                         (char)(23770 ^ 22678),
                                                         (char)('铘' ^ '铸'),
                                                         (char)(22689 ^ 23777),
                                                         (char)('錶' ^ '霆'),
                                                         (char)('蘰' ^ '與'),
                                                         (char)(18168 ^ 17094),
                                                         (char)('\udafb' ^ '\udeca'),
                                                         (char)(9094 ^ 10182),
                                                         (char)('鋉' ^ '雹'),
                                                         (char)(28647 ^ 27557),
                                                         (char)(31290 ^ 32374),
                                                         (char)('쐄' ^ '쐤'),
                                                         (char)('ꇰ' ^ 'ꗄ'),
                                                         (char)(26042 ^ 24961),
                                                         (char)('\ue375' ^ '\ue74d'),
                                                         (char)(15390 ^ 14428),
                                                         (char)('귝' ^ 'ꧨ'),
                                                         (char)(5094 ^ 6109),
                                                         (char)(4871 ^ 5963),
                                                         (char)('솤' ^ '얙'),
                                                         (char)('펬' ^ '힒'),
                                                         (char)('숟' ^ '왞'),
                                                         (char)('阍' ^ '鉏'),
                                                         (char)(23938 ^ 22990),
                                                         (char)('踾' ^ '踄'),
                                                         (char)(21855 ^ 21887)
                                                      }
                                                   )
                                                   + var0
                                             );
                                          case 1811697459:
                                             return var2;
                                          default:
                                             throw null;
                                       }
                                    case 800789584:
                                       long var4 = Long.parseLong(var1.group((33364108 ^ -33364107) + ((33364108 & -33364107) << 1)));

                                       long var10002 = switch (Character.toLowerCase(var1.group(-81227531 + 81227533).charAt(-134366110 + 134366110))) {
                                          case 'd' -> {
                                             yield 4508393155024086830L ^ 4508393155076635438L;
                                             switch (2027249842) {
                                                case 2027249842:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          case 'h' -> {
                                             yield -1494059627797896380L ^ -1494059627796738620L;
                                             switch (-2043301753) {
                                                case -2043301753:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          case 'm' -> {
                                             yield 4072117133579008346L ^ 4072117133579047738L;
                                             switch (492056754) {
                                                case 492056754:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          default -> 6301129401383484121L ^ 6301129401383483697L;
                                       };

                                       var2 += var4 * var10002;
                                       switch (2091985963) {
                                          case 2091985963:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              }
                           case 1181183996:
                              break;
                           default:
                              throw null;
                        }
                     case 556902024:
                        break;
                     default:
                        throw null;
                  }
               case -1841054591:
                  return 0L;
               default:
                  throw null;
            }
         case -255376007:
            throw null;
         default:
            throw null;
      }
   }

   private static Pattern _jvm_bridge_10() {
      return _f_5e3628();
   }
}
