package t.me.bruhstudio.bruhfuncharges.compat;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;

public final class PersistentKeys {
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
   private static String[] _c_157be9;
   private static byte[][] _b_b6b75e;

   private PersistentKeys() {
   }

   public static String namespace(Plugin var0) {
      return _native_api_15(var0);
   }

   public static NamespacedKey of(Plugin var0, String var1) {
      return _native_api_16(var0, var1);
   }

   public static String normalizeKey(String var0) {
      return _native_api_17(var0);
   }

   public static NamespacedKey of(String var0, String var1) {
      return _native_api_18(var0, var1);
   }

   private static void _sec_802070() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_c4f6c5(int var0, int var1) {
      String var2 = _c_157be9[var0];
      switch (var2 != null ? 946456149 : 96267074) {
         case 96267074:
            byte[] var3 = _b_b6b75e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -53,
               -65,
               -101,
               -67,
               121,
               -53,
               -66,
               46,
               102,
               109,
               92,
               124,
               58,
               -122,
               -56,
               55,
               17,
               78,
               -4,
               -87,
               -43,
               -75,
               -87,
               -12,
               -94,
               98,
               67,
               -74,
               39,
               -22,
               -9,
               -30
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -451070630 : -1745144096) {
                  case -1745144096:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_157be9[var0] = var7;
                     return var7;
                  case -451070630:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-685408710) {
                        case -685408710:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 946456149:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_b6b75e[0] = new byte[]{72, 59, 112, -99, -61, 77, 0, 10, -44, -21, -84, 84, -99, 78, 52, 21, -30, -56, 23, -126, 106};
      _b_b6b75e[1] = new byte[]{93, -94, 71, 12, -21, -47, 121, -112, -32, 103, -108, -47, -91, -128, 21, -99};
      _b_b6b75e[2] = new byte[]{81, 90, 31, -82, -25, 41, 33, 54, -20, -101, -53, 115, -79};
      _b_b6b75e[3] = new byte[]{88, 79, -42, 72, -18, 60, -24, -57, -10, -125, 13, -110, -90, 101, -98, -39};
      _b_b6b75e[4] = new byte[]{7, 70, -86, -22, -79, 53, -108, 112, -67, -123, 108, 42, -5, 99};
      _b_b6b75e[5] = new byte[]{68, 22, 101, -123, -14, 101, 91, 19, -18, -40, -94};
      _b_b6b75e[6] = new byte[]{-2, -127, 61, 39, 72, -14, 3, -66, 80, 85, -5, -30, 8, -70, 122, -74, 53};
      _b_b6b75e[7] = new byte[]{2, 69, -12, -63, -76, 54, -54, 88, -95, -118, 37, 3, -30};
      _b_b6b75e[8] = new byte[]{-36, -52, -56, 99, 106, -65, -10, -5, 114, 31, 31};
      _b_b6b75e[9] = new byte[]{98, -5, -128, 29, -44, -120, -66, -123, -59, 58, 64, -45, -108, -61};
      _b_b6b75e[10] = new byte[]{-35, -116, 91, -68, 107, -1, 101, 35, 119, 95, -128, 114, 32};
      _b_b6b75e[11] = new byte[]{8, 28, 18, 94, -66, 111, 44, -63, -86, -35, -46, -100, -2, 35};
      _b_b6b75e[12] = new byte[]{46, 46, -23, -8, -104, 93, -41, 103, -108, -21, 55, 34};
      _b_b6b75e[13] = new byte[]{-63, -4, -66, -102, 119, -113, -128, 5, 123, 57, 96, 64, 60, -46, -17};
      _b_b6b75e[14] = new byte[]{-121, -80, 121, 53, 49, -61, 71, -86, 61, 126, -84, -7, 123, -107};
   }

   private static void _str_chunk_1() {
      _b_b6b75e[15] = new byte[]{69, 74, 48, -41, -13, 57, 14, 73, -4, -113, -20, 10, -91};
      _b_b6b75e[16] = new byte[]{-30, 33, 7, 113, 84, 82, 57, -17, 85, -11, -57, -71, 3, 15, 81, -14, 51, -48};
      _b_b6b75e[17] = new byte[]{-115, -26, -33, 19, 59, -107, -31, -127, 54, 35, 0, -55};
      _b_b6b75e[18] = new byte[]{78, 85, -105, -115, -8, 38, -87, 26, -18, -102, 81, 87};
      _b_b6b75e[19] = new byte[]{-16, -84, 110, 44, 70, -33, 80, -69, 80, 120, -88, -32, 17, -98};
      _b_b6b75e[20] = new byte[]{-119, 18, 37, -50, 63, 97, 27, 88, 41, -42, -2, 1, 115, 58, 98, 88, 94, -29, 68};
      _b_b6b75e[21] = new byte[]{-2, 92, -3, 104, 72, 47, -61, -29, 67, -109, 41, -88, 1, 114};
      _b_b6b75e[22] = new byte[]{-31, -71, -76, 10, 87, -54, -118, -125, 79, 112, 98, -48};
      _b_b6b75e[23] = new byte[]{117, -2, -120, -92, -61, -115, -74, 45, -33, 46, 85, 127, -110, -58};
      _b_b6b75e[24] = new byte[]{-33, -7, 64, 71, 105, -118, 126, -49, 117, 45, -122, -121, 34, -43, 21};
      _b_b6b75e[25] = new byte[]{60, 74, 27, -31, -118, 57, 37, 110, -100, -102, -38};
      _b_b6b75e[26] = new byte[]{-99, -27, -45, -125, 43, -106, -19, 15, 55, 36, 17, 69, 96, -35};
      _b_b6b75e[27] = new byte[]{116, -99, -90, 61, -62, -18, -104, -91, -55, 92, 114, -32, -110, -94, -23, -77};
      _b_b6b75e[28] = new byte[]{2, 37, 97, -36, -76, 86, 95, 85, -71, -11};
      _b_b6b75e[29] = new byte[]{-94, -112, 57, 126, 20, -29, 7, -32, 3, 83, -29, -74, 95, -81, 114, -7, 116, 103, 88};
   }

   private static void _str_chunk_2() {
      _b_b6b75e[30] = new byte[]{-106, -79, -16, 24, 32, -62, -50, -126, 43, 116, 44, -48};
      _b_b6b75e[31] = new byte[]{-65, 11, -57, -70, 9, 120, -7, 35, 5, -46, 16, 97};
      _b_b6b75e[32] = new byte[]{-40, 61, -97, 84, 110, 78, -95, -52, 118, -18, 68, -109, 36};
      _b_b6b75e[33] = new byte[]{-8, -52, 87, -9, 78, -65, 105, 111, 91, 13, -117};
      _b_b6b75e[34] = new byte[]{119, -11, 47, -111, -63, -122, 17, 7, -47, 59, -8};
      _b_b6b75e[35] = new byte[]{-60, 25, -27, 51, 114, 106, -37, -72, 100, -51, 62, -11, 57, 33};
      _b_b6b75e[36] = new byte[]{-83, 44, -67, -83, 27, 95, -125, 36, 7, -21, 102, 107, 80, 20};
      _b_b6b75e[37] = new byte[]{25, 121, 116, 76, -81, 10, 74, -60, -94, -72, -75, -115};
      _b_b6b75e[38] = new byte[]{51, 71, 76, -18, -123, 52, 114, 96, -120, -114, -110, 52};
      _b_b6b75e[39] = new byte[]{68, -67, 0, -120, -14, -50, 62, 4, -30, 115, -58, 78, -89, -123};
      _b_b6b75e[40] = new byte[]{50, 60, -37, 42, -124, 79, -27, -93, -104, -22, 0, -16, -60};
      _b_b6b75e[41] = new byte[]{-12, 38, -125, -43, 68, 78, -89, 94, 72, -15, 73, 25, 19};
      _b_b6b75e[42] = new byte[]{-91, -24, 125, 108, 3, -120, 80, -24, 29};
      _b_b6b75e[43] = new byte[]{-9, 123, 58, 29, 66, 22, 24, -119, 81, -67, -3, -37};
      _b_b6b75e[44] = new byte[]{-47, -13, -17, -65, 107, -99, -57};
   }

   private static void _str_chunk_3() {
      _b_b6b75e[45] = new byte[]{-125, 67, -96, 91, 38};
      _b_b6b75e[46] = new byte[]{126, 24, -101, -19, -42, 102, -74, 112, -60, -50, 80, 38, -115, 58, -46};
      _b_b6b75e[47] = new byte[]{72, -126, 67, -116, -32, -4, 99, 10, -27, 83, -98};
      _b_b6b75e[48] = new byte[]{43, -73, 11, 42, -125, -56, 38, -80, -128};
      _b_b6b75e[49] = new byte[]{4, 52, -14, -56, -84, 75, -42, 64, -72, -23, 57, 0};
      _b_b6b75e[50] = new byte[]{-113, -33, -66, 102, 39, -89, -105, -4, 40, 2, 126, -16, 123, -6};
      _b_b6b75e[51] = new byte[]{124, -37, 102, 5, -44, -93, 71, -115, -64, 10, -83, -54};
      _b_b6b75e[52] = new byte[]{-39, -125, 41, -93, 113, -5, 16, 47, 123, 74, -23, 125, 60};
      _b_b6b75e[53] = new byte[]{-63, -86, 16, 65, 105, -46, 41, -58, 104, 117, -47, -108};
      _b_b6b75e[54] = new byte[]{-38, 60, -33, -33, 114, 69, -27, 83, 122, -14, 2, 73, 46, 25};
      _b_b6b75e[55] = new byte[]{-110, 25, -121, 125, 58, 96, -77, -32, 46, -62, 91, -93, 112, 41, -44, -1};
      _b_b6b75e[56] = new byte[]{6, -120, 79, 28, -82, -3, 119, -112, -91, 65, -52, -63, -32};
      _b_b6b75e[57] = new byte[]{-67, -60, 54, -70, 21, -76, 21, 60, 7, 13};
      _b_b6b75e[58] = new byte[]{8, 35, -3, 88, -96, 83, -34, -59, -78, -4, 33, -102, -73, 20, -77};
      _b_b6b75e[59] = new byte[]{-127, 5, -91, -10, 41, 116, -122, 123, 38, -39, 98, 46, 114, 32, -16, 116, 75, -79, -51, -20};
   }

   private static void _str_chunk_4() {
      _b_b6b75e[60] = new byte[]{50, 90, 109, -107, -102, 54, 83, 19, -102, -119, -81, 75, -115, 109, 35};
      _b_b6b75e[61] = new byte[]{20, 114, 84, 51, -68, 28, 121, -77, -66, -69};
      _b_b6b75e[62] = new byte[]{99, -80, 0, -47, -53, -34, 41, 72, -62, 120, -38, 25};
      _b_b6b75e[63] = new byte[]{66, -114, -53, 111, -22, -31, -30, -14, -8, 93, 11, -77, -93, -14, -105, -21};
      _b_b6b75e[64] = new byte[]{-97, 92, -78, 13, 55, 52, -111, -108, 34};
      _b_b6b75e[65] = new byte[]{-73, -84, 126, -84, 31, -57, 87, 36, 9, 121, -66, 100};
      _b_b6b75e[66] = new byte[]{-41, -86, 44, 73, 99, -62, 12, -59, 107, 99, -5, -104, 47};
      _b_b6b75e[67] = new byte[]{-25, -16, -28, -21, 66, -98, -43, 44, 73, 56};
      _b_b6b75e[68] = new byte[]{79, -27, -35, -110, -8, -115, -4, 1, -16, 46, 26, 83, -84, -37};
      _b_b6b75e[69] = new byte[]{96, 11, -101, 63, -58, 111, -66, -84};
      _b_b6b75e[70] = new byte[]{52, -81, 64, -37, -107, -41, 110, 88};
      _b_b6b75e[71] = new byte[]{-71, 74, 8, 120, 12, 56, 42, -26, 29};
      _b_b6b75e[72] = new byte[]{-26, -98, -15, -26, 94, -2, -44};
      _b_b6b75e[73] = new byte[]{-2, 14, -70, -118, 67, 97, -108};
      _b_b6b75e[74] = new byte[]{68, 104, 98, 54, -1, 29, 64, -70, -31, -68};
   }

   private static void _str_chunk_5() {
      _b_b6b75e[75] = new byte[]{78, -68, 42, -46, -1, -38, 8, 92, -21, 104};
      _b_b6b75e[76] = new byte[]{-12, -103, 19, 113, 84, -7, 43, -7};
      _b_b6b75e[77] = new byte[]{-38, -85, -57, 24, 103, -57, -23, -118, 101, 101, 2, -34};
      _b_b6b75e[78] = new byte[]{-50, 48, -116, -71, 115, 95, -77, 50, 117, -28};
      _b_b6b75e[79] = new byte[]{-121, 18, 111, 91, 62, 117, 87, -55, 33};
      _b_b6b75e[80] = new byte[]{-96, -26, 52, -18, 81, -121, 26, 113, 66, 111, -2, 46, 11, -50};
      _b_b6b75e[81] = new byte[]{87, 78, -5, -100, -3, 62, -118, 15, -6, -119, 45, 83, -70, 127, -88, 6, -61, -72, -119, -120, 75, 80, -49, -39};
      _b_b6b75e[82] = new byte[]{43, 37, -78, 34, -38, 67, -127, -77, -37};
      _b_b6b75e[83] = new byte[]{9, 75, -99, -44, -12, 50, -69};
      _b_b6b75e[84] = new byte[]{-42, -102, 86, 113, 112};
      _b_b6b75e[85] = new byte[]{14, 73, 26, 26, -68, 60};
   }

   private static String _native_api_15(Plugin var0) {
      switch ((2606 * 2607 & 1) != 0 ? -864105360 : -1788005683) {
         case -1788005683:
            switch (var0 == null ? 1516041944 : 1918150778) {
               case 1516041944:
                  throw new IllegalArgumentException(_str_c4f6c5(0, 1201596627));
               case 1918150778:
                  int var2;
                  String var1 = var0.getName().toLowerCase(Locale.ROOT);
                  var2 = 1499194713 ^ -1499194714;
                  label695:
                  switch (var1.hashCode()) {
                     case -1783525117:
                        switch (var1.equals(_str_c4f6c5(9, -932301109)) ? 226462364 : 1321515015) {
                           case 226462364:
                              var2 = (3624304 ^ -3624296) + ((3624304 & -3624296) << 1);
                              switch (-2087422045) {
                                 case -2087422045:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1321515015:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1739013535:
                        switch (var1.equals(_str_c4f6c5(16, -1528173493)) ? 1801274138 : 1194313248) {
                           case 1194313248:
                              break label695;
                           case 1801274138:
                              var2 = (42673251 ^ -42673236) + ((42673251 & -42673236) << 1);
                              switch (-883616796) {
                                 case -883616796:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1600064276:
                        switch (var1.equals(_str_c4f6c5(8, -1239023243)) ? -1317761446 : -1924134501) {
                           case -1924134501:
                              break label695;
                           case -1317761446:
                              var2 = -237191679 + 237191686;
                              switch (29328948) {
                                 case 29328948:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1600054254:
                        switch (var1.equals(_str_c4f6c5(33, 582549841)) ? 1358674836 : 1680570354) {
                           case 1358674836:
                              var2 = -203985233 + 203985265;
                              switch (-474109436) {
                                 case -474109436:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1680570354:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599762661:
                        switch (var1.equals(_str_c4f6c5(5, 1351343085)) ? 769023766 : 907657882) {
                           case 769023766:
                              var2 = (100613954 ^ -100613950) + ((100613954 & -100613950) << 1);
                              switch (65691578) {
                                 case 65691578:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 907657882:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599758833:
                        switch (var1.equals(_str_c4f6c5(34, 1153513694)) ? 1850549134 : -1334033324) {
                           case -1334033324:
                              break label695;
                           case 1850549134:
                              var2 = -139178902 + 139178935;
                              switch (625003441) {
                                 case 625003441:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1599544454:
                        switch (var1.equals(_str_c4f6c5(25, 888506261)) ? -1659288128 : -1986573737) {
                           case -1986573737:
                              break label695;
                           case -1659288128:
                              var2 = 865850566 ^ 865850590;
                              switch (-2134576019) {
                                 case -2134576019:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1436478269:
                        switch (var1.equals(_str_c4f6c5(36, 2018763012)) ? 873357176 : -156404853) {
                           case -156404853:
                              break label695;
                           case 873357176:
                              var2 = -32411939 + 32411974;
                              switch (-48956258) {
                                 case -48956258:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1427984765:
                        switch (var1.equals(_str_c4f6c5(23, 1902523356)) ? -1522474953 : 555280888) {
                           case -1522474953:
                              var2 = 1860843134 ^ 1860843112;
                              switch (468101544) {
                                 case 468101544:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 555280888:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1299259749:
                        switch (var1.equals(_str_c4f6c5(26, 1446848564)) ? -338618292 : -224704379) {
                           case -338618292:
                              var2 = (122833756 ^ -122833731) + ((122833756 & -122833731) << 1);
                              switch (785611640) {
                                 case 785611640:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -224704379:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1172618146:
                        switch (var1.equals(_str_c4f6c5(39, 1575907565)) ? -2007043181 : 611876151) {
                           case -2007043181:
                              var2 = -251943464 + 251943502;
                              switch (-1932456433) {
                                 case -1932456433:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 611876151:
                              break label695;
                           default:
                              throw null;
                        }
                     case -752871836:
                        switch (var1.equals(_str_c4f6c5(11, -1946365535)) ? 1721375765 : 1115341433) {
                           case 1115341433:
                              break label695;
                           case 1721375765:
                              var2 = -201929438 + 201929448;
                              switch (-286690888) {
                                 case -286690888:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -512166018:
                        switch (var1.equals(_str_c4f6c5(14, -526942930)) ? 90747918 : -540993731) {
                           case -540993731:
                              break label695;
                           case 90747918:
                              var2 = -7837088 + 7837101;
                              switch (1069943582) {
                                 case 1069943582:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -467986472:
                        switch (var1.equals(_str_c4f6c5(29, -1411949301)) ? 1082314408 : -1656070931) {
                           case -1656070931:
                              break label695;
                           case 1082314408:
                              var2 = -1203946192 ^ -1203946196;
                              switch (1501884481) {
                                 case 1501884481:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -358515226:
                        switch (var1.equals(_str_c4f6c5(27, -397913891)) ? -1749534068 : -1581933966) {
                           case -1749534068:
                              var2 = -2001336265 ^ -2001336275;
                              switch (309033906) {
                                 case 309033906:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -1581933966:
                              break label695;
                           default:
                              throw null;
                        }
                     case -82065342:
                        switch (var1.equals(_str_c4f6c5(7, 337283243)) ? -588751990 : -1538903814) {
                           case -1538903814:
                              break label695;
                           case -588751990:
                              var2 = -519162970 ^ -519162976;
                              switch (-1613657875) {
                                 case -1613657875:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -63469903:
                        switch (var1.equals(_str_c4f6c5(32, -2123239311)) ? -643124346 : -146849884) {
                           case -643124346:
                              var2 = -102480825 + 102480856;
                              switch (-1065400649) {
                                 case -1065400649:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -146849884:
                              break label695;
                           default:
                              throw null;
                        }
                     case -48308977:
                        switch (var1.equals(_str_c4f6c5(2, 2079430648)) ? 1548767048 : 1977842867) {
                           case 1548767048:
                              var2 = 548346162 ^ 548346163;
                              switch (1550557044) {
                                 case 1550557044:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1977842867:
                              break label695;
                           default:
                              throw null;
                        }
                     case -31146886:
                        switch (var1.equals(_str_c4f6c5(10, 1773486452)) ? -1879495412 : -889710824) {
                           case -1879495412:
                              var2 = 2072182266 ^ 2072182259;
                              switch (1233548855) {
                                 case 1233548855:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -889710824:
                              break label695;
                           default:
                              throw null;
                        }
                     case 12770261:
                        switch (var1.equals(_str_c4f6c5(15, 48138220)) ? -1338277598 : 1934003002) {
                           case -1338277598:
                              var2 = 326177002 ^ 326176996;
                              switch (1190512814) {
                                 case 1190512814:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1934003002:
                              break label695;
                           default:
                              throw null;
                        }
                     case 113195054:
                        switch (var1.equals(_str_c4f6c5(1, -643207180)) ? -1879718526 : -1721461946) {
                           case -1879718526:
                              var2 = -69967634 + 69967634;
                              switch (1685812842) {
                                 case 1685812842:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -1721461946:
                              break label695;
                           default:
                              throw null;
                        }
                     case 369750964:
                        switch (var1.equals(_str_c4f6c5(40, -13241957)) ? -813945605 : -1425895225) {
                           case -1425895225:
                              break label695;
                           case -813945605:
                              var2 = -55448290 + 55448329;
                              break label695;
                           default:
                              throw null;
                        }
                     case 542959168:
                        switch (var1.equals(_str_c4f6c5(20, 466345760)) ? -1545199883 : 1017268893) {
                           case -1545199883:
                              var2 = (2394568 ^ -2394549) + ((2394568 & -2394549) << 1);
                              switch (-702697035) {
                                 case -702697035:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1017268893:
                              break label695;
                           default:
                              throw null;
                        }
                     case 543815647:
                        switch (var1.equals(_str_c4f6c5(24, -1834077066)) ? -2049722845 : -1139856622) {
                           case -2049722845:
                              var2 = (226732873 ^ -226732850) + ((226732873 & -226732850) << 1);
                              switch (664775386) {
                                 case 664775386:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -1139856622:
                              break label695;
                           default:
                              throw null;
                        }
                     case 673838758:
                        switch (var1.equals(_str_c4f6c5(3, -1657240847)) ? -565637861 : -962437149) {
                           case -962437149:
                              break label695;
                           case -565637861:
                              var2 = -108502757 + 108502759;
                              switch (-2089931103) {
                                 case -2089931103:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 679269765:
                        switch (var1.equals(_str_c4f6c5(6, -221033385)) ? -945733827 : -545292146) {
                           case -945733827:
                              var2 = 1021858188 ^ 1021858185;
                              switch (1151390949) {
                                 case 1151390949:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -545292146:
                              break label695;
                           default:
                              throw null;
                        }
                     case 918231346:
                        switch (var1.equals(_str_c4f6c5(28, 160426155)) ? -435914805 : 592561551) {
                           case -435914805:
                              var2 = -1956154265 ^ -1956154244;
                              switch (642686217) {
                                 case 642686217:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 592561551:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1050093825:
                        switch (var1.equals(_str_c4f6c5(13, 1330655592)) ? 1206517466 : -919517065) {
                           case -919517065:
                              break label695;
                           case 1206517466:
                              var2 = -102295009 + 102295021;
                              switch (350866393) {
                                 case 350866393:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1110522631:
                        switch (var1.equals(_str_c4f6c5(4, 1061456814)) ? 1891639244 : 2014162561) {
                           case 1891639244:
                              var2 = 1650516988 ^ 1650516991;
                              switch (-1160291454) {
                                 case -1160291454:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 2014162561:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1381778948:
                        switch (var1.equals(_str_c4f6c5(35, -435432339)) ? -179437984 : 1439443668) {
                           case -179437984:
                              var2 = (157086980 ^ -157086946) + ((157086980 & -157086946) << 1);
                              switch (-1638790982) {
                                 case -1638790982:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1439443668:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1462953581:
                        switch (var1.equals(_str_c4f6c5(21, -1122791081)) ? 1837841501 : 1114427187) {
                           case 1114427187:
                              break label695;
                           case 1837841501:
                              var2 = -76416189 + 76416209;
                              switch (1718136284) {
                                 case 1718136284:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1936261323:
                        switch (var1.equals(_str_c4f6c5(30, -853640129)) ? 1108834641 : -794094730) {
                           case -794094730:
                              break label695;
                           case 1108834641:
                              var2 = (127860665 ^ -127860636) + ((127860665 & -127860636) << 1);
                              switch (-719101586) {
                                 case -719101586:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1937293175:
                        switch (var1.equals(_str_c4f6c5(31, 1865008662)) ? 260155047 : -1875066773) {
                           case -1875066773:
                              break label695;
                           case 260155047:
                              var2 = 924137443 ^ 924137469;
                              switch (-1495353799) {
                                 case -1495353799:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1939121215:
                        switch (var1.equals(_str_c4f6c5(12, 755491719)) ? 560824019 : 1638233514) {
                           case 560824019:
                              var2 = (115508842 ^ -115508831) + ((115508842 & -115508831) << 1);
                              switch (34278651) {
                                 case 34278651:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1638233514:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1943709060:
                        switch (var1.equals(_str_c4f6c5(17, -969856220)) ? 525978357 : -1151639527) {
                           case -1151639527:
                              break label695;
                           case 525978357:
                              var2 = (41723071 ^ -41723055) + ((41723071 & -41723055) << 1);
                              switch (-1594813758) {
                                 case -1594813758:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1946340495:
                        switch (var1.equals(_str_c4f6c5(18, 1484364007)) ? -1572819256 : -268650125) {
                           case -1572819256:
                              var2 = (219070008 ^ -219069991) + ((219070008 & -219069991) << 1);
                              switch (2002403610) {
                                 case 2002403610:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -268650125:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1951458285:
                        switch (var1.equals(_str_c4f6c5(22, -547720120)) ? -1742289518 : 1562206539) {
                           case -1742289518:
                              var2 = -1153101505 ^ -1153101526;
                              switch (-1277084368) {
                                 case -1277084368:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1562206539:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1952940601:
                        switch (var1.equals(_str_c4f6c5(37, -1717914448)) ? 1119659590 : 366827317) {
                           case 366827317:
                              break label695;
                           case 1119659590:
                              var2 = -43207201 ^ -43207173;
                              switch (-1915372264) {
                                 case -1915372264:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1954795125:
                        switch (var1.equals(_str_c4f6c5(38, 1000508058)) ? -1184016244 : -385269937) {
                           case -1184016244:
                              var2 = (179922845 ^ -179922808) + ((179922845 & -179922808) << 1);
                              switch (-1083768585) {
                                 case -1083768585:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -385269937:
                              break label695;
                           default:
                              throw null;
                        }
                     case 2127049741:
                        label583:
                        switch (var1.equals(_str_c4f6c5(19, -109026983)) ? -422648199 : -1122071185) {
                           case -1122071185:
                              break;
                           case -422648199:
                              var2 = -1521499331 ^ -1521499345;
                              switch (-1834189281) {
                                 case -1834189281:
                                    break label583;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                  }
                  return switch (var2) {
                     case 0 -> {
                        yield _str_c4f6c5(41, 293402458);
                        switch (-1638767993) {
                           case -1638767993:
                           default:
                              throw null;
                        }
                     }
                     case 1 -> {
                        yield _str_c4f6c5(42, -1299701240);
                        switch (1129726804) {
                           case 1129726804:
                           default:
                              throw null;
                        }
                     }
                     case 2 -> {
                        yield _str_c4f6c5(43, -724586150);
                        switch (-339371913) {
                           case -339371913:
                           default:
                              throw null;
                        }
                     }
                     case 3 -> {
                        yield _str_c4f6c5(44, 1981233531);
                        switch (415259868) {
                           case 415259868:
                           default:
                              throw null;
                        }
                     }
                     case 4 -> {
                        yield _str_c4f6c5(45, -2007068374);
                        switch (-307140120) {
                           case -307140120:
                           default:
                              throw null;
                        }
                     }
                     case 5 -> {
                        yield _str_c4f6c5(46, 711577558);
                        switch (1666237338) {
                           case 1666237338:
                           default:
                              throw null;
                        }
                     }
                     case 6 -> {
                        yield _str_c4f6c5(47, 1269913056);
                        switch (-264128861) {
                           case -264128861:
                           default:
                              throw null;
                        }
                     }
                     case 7 -> {
                        yield _str_c4f6c5(48, -302423933);
                        switch (1800700200) {
                           case 1800700200:
                           default:
                              throw null;
                        }
                     }
                     case 8 -> {
                        yield _str_c4f6c5(49, 251716524);
                        switch (-726485227) {
                           case -726485227:
                           default:
                              throw null;
                        }
                     }
                     case 9 -> {
                        yield _str_c4f6c5(50, -1588852697);
                        switch (-856288674) {
                           case -856288674:
                           default:
                              throw null;
                        }
                     }
                     case 10 -> {
                        yield _str_c4f6c5(51, -1030484780);
                        switch (-2141827220) {
                           case -2141827220:
                           default:
                              throw null;
                        }
                     }
                     case 11, 12 -> {
                        yield _str_c4f6c5(52, 1692095601);
                        switch (-515629683) {
                           case -515629683:
                           default:
                              throw null;
                        }
                     }
                     case 13 -> {
                        yield _str_c4f6c5(53, -2031977111);
                        switch (201953220) {
                           case 201953220:
                           default:
                              throw null;
                        }
                     }
                     case 14 -> {
                        yield _str_c4f6c5(54, 405662578);
                        switch (426163483) {
                           case 426163483:
                           default:
                              throw null;
                        }
                     }
                     case 15 -> {
                        yield _str_c4f6c5(55, -1166684614);
                        switch (-704730174) {
                           case -704730174:
                           default:
                              throw null;
                        }
                     }
                     case 16 -> {
                        yield _str_c4f6c5(56, -608346194);
                        switch (1107248515) {
                           case 1107248515:
                           default:
                              throw null;
                        }
                     }
                     case 17 -> {
                        yield _str_c4f6c5(57, 2110001941);
                        switch (-1054994949) {
                           case -1054994949:
                           default:
                              throw null;
                        }
                     }
                     case 18 -> {
                        yield _str_c4f6c5(58, -1626344288);
                        switch (819825624) {
                           case 819825624:
                           default:
                              throw null;
                        }
                     }
                     case 19 -> {
                        yield _str_c4f6c5(59, 827839017);
                        switch (-81732244) {
                           case -81732244:
                           default:
                              throw null;
                        }
                     }
                     case 20 -> {
                        yield _str_c4f6c5(60, 1386188186);
                        switch (2072735331) {
                           case 2072735331:
                           default:
                              throw null;
                        }
                     }
                     case 21 -> {
                        yield _str_c4f6c5(61, -190405188);
                        switch (-457505024) {
                           case -457505024:
                           default:
                              throw null;
                        }
                     }
                     case 22 -> {
                        yield _str_c4f6c5(62, 384985035);
                        switch (1043332185) {
                           case 1043332185:
                           default:
                              throw null;
                        }
                     }
                     case 23 -> {
                        yield _str_c4f6c5(63, -1472636438);
                        switch (-612075463) {
                           case -612075463:
                           default:
                              throw null;
                        }
                     }
                     case 24 -> {
                        yield _str_c4f6c5(64, -901739721);
                        switch (1660469376) {
                           case 1660469376:
                           default:
                              throw null;
                        }
                     }
                     case 25 -> {
                        yield _str_c4f6c5(65, 1804368671);
                        switch (-481373568) {
                           case -481373568:
                           default:
                              throw null;
                        }
                     }
                     case 26 -> {
                        yield _str_c4f6c5(66, -1915520135);
                        switch (-739265326) {
                           case -739265326:
                           default:
                              throw null;
                        }
                     }
                     case 27 -> {
                        yield _str_c4f6c5(67, 790307145);
                        switch (222985012) {
                           case 222985012:
                           default:
                              throw null;
                        }
                     }
                     case 28 -> {
                        yield _str_c4f6c5(68, 1092824802);
                        switch (465060423) {
                           case 465060423:
                           default:
                              throw null;
                        }
                     }
                     case 29 -> {
                        yield _str_c4f6c5(69, -479280691);
                        switch (1246950046) {
                           case 1246950046:
                           default:
                              throw null;
                        }
                     }
                     case 30 -> {
                        yield _str_c4f6c5(70, 78996889);
                        switch (1791083814) {
                           case 1791083814:
                           default:
                              throw null;
                        }
                     }
                     case 31 -> {
                        yield _str_c4f6c5(71, -1493336044);
                        switch (1292347481) {
                           case 1292347481:
                           default:
                              throw null;
                        }
                     }
                     case 32 -> {
                        yield _str_c4f6c5(72, 939807819);
                        switch (-1358213190) {
                           case -1358213190:
                           default:
                              throw null;
                        }
                     }
                     case 33 -> {
                        yield _str_c4f6c5(73, 1515177043);
                        switch (-1492893982) {
                           case -1492893982:
                           default:
                              throw null;
                        }
                     }
                     case 34 -> {
                        yield _str_c4f6c5(74, -73948439);
                        switch (1000139739) {
                           case 1000139739:
                           default:
                              throw null;
                        }
                     }
                     case 35 -> {
                        yield _str_c4f6c5(75, 501184227);
                        switch (-219366901) {
                           case -219366901:
                           default:
                              throw null;
                        }
                     }
                     case 36 -> {
                        yield _str_c4f6c5(76, -1075424423);
                        switch (-541184528) {
                           case -541184528:
                           default:
                              throw null;
                        }
                     }
                     case 37 -> {
                        yield _str_c4f6c5(77, -785227401);
                        switch (-1035234443) {
                           case -1035234443:
                           default:
                              throw null;
                        }
                     }
                     case 38 -> {
                        yield _str_c4f6c5(78, 1937373795);
                        switch (170832599) {
                           case 170832599:
                           default:
                              throw null;
                        }
                     }
                     case 39 -> {
                        yield _str_c4f6c5(79, -1803499486);
                        switch (690668194) {
                           case 690668194:
                           default:
                              throw null;
                        }
                     }
                     default -> var0.namespace();
                  };
               default:
                  throw null;
            }
         case -864105360:
            throw null;
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_16(Plugin var0, String var1) {
      switch ((4139 * 4140 & 1) != 0 ? 1805445298 : -1200804008) {
         case -1200804008:
            return new NamespacedKey(_jvm_bridge_20(var0), _jvm_bridge_21(var1));
         case 1805445298:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_17(String var0) {
      switch ((8179 * 8180 & 1) != 0 ? -1615728214 : 132755999) {
         case -1615728214:
            throw null;
         case 132755999:
            switch (var0 == null ? 585962923 : 75222439) {
               case 75222439:
                  return var0.toLowerCase(Locale.ROOT);
               case 585962923:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(27546 ^ 27601),
                           (char)(18827 ^ 18926),
                           (char)(28796 ^ 28677),
                           (char)('띘' ^ '띸'),
                           (char)('뫓' ^ '몰'),
                           (char)(11309 ^ 11340),
                           (char)('\ue030' ^ '\ue05e'),
                           (char)('\ue0fc' ^ '\ue092'),
                           (char)(12835 ^ 12876),
                           (char)(32211 ^ 32167),
                           (char)('\ueaaa' ^ '\uea8a'),
                           (char)(28140 ^ 28046),
                           (char)(25219 ^ 25318),
                           (char)(22695 ^ 22663),
                           (char)(28848 ^ 28894),
                           (char)('띪' ^ '뜟'),
                           (char)('뼪' ^ '뽆'),
                           (char)('믗' ^ '뮻')
                        }
                     )
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_18(String var0, String var1) {
      switch ((2909 * 2910 & 1) != 0 ? 514016780 : 1813823452) {
         case 514016780:
            throw null;
         case 1813823452:
            return new NamespacedKey(var0, var1);
         default:
            throw null;
      }
   }

   private static void _native_clinit_19() {
      _c_157be9 = new String[86];
      _b_b6b75e = new byte[86][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _sec_802070();
   }

   private static String _jvm_bridge_20(Plugin var0) {
      return namespace(var0);
   }

   private static String _jvm_bridge_21(String var0) {
      return normalizeKey(var0);
   }
}
