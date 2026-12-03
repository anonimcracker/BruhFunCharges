package t.me.bruhstudio.bruhfuncharges.settings;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.bukkit.configuration.file.YamlConfiguration;

public final class SettingsMenus {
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
   private static final Map<Path, Path> folders = new LinkedHashMap<>();
   private static String[] _c_1f89a1 = new String[7];
   private static byte[][] _b_9fcb47 = new byte[7][];

   private SettingsMenus() {
   }

   public static File folder(File var0) {
      return _native_api_18(var0);
   }

   public static void refresh() {
      _native_api_19();
   }

   private static void refresh(Path var0, Path var1) {
      _native_api_20(var0, var1);
   }

   private static boolean yaml(Path var0) {
      return _native_api_21(var0);
   }

   public static void close() {
      _native_api_22();
   }

   static {
      _str_chunk_0();
      _sec_ae88ea();
   }

   private static Predicate _lambda_bridge_9() {
      return _jvm_bridge_25();
   }

   private static Predicate _lambda_bridge_10() {
      return _jvm_bridge_26();
   }

   private static void _sec_ae88ea() {
   }

   private static Map _f_8b27c3() {
      return folders;
   }

   private static Map _f_9e8104() {
      return folders;
   }

   private static Map _f_384101() {
      return folders;
   }

   private static String _str_591070(int var0, int var1) {
      String var2 = _c_1f89a1[var0];
      switch (var2 != null ? -1259521458 : -359356085) {
         case -1259521458:
            return var2;
         case -359356085:
            byte[] var3 = _b_9fcb47[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               73,
               -63,
               -19,
               -70,
               86,
               -45,
               -117,
               103,
               -21,
               -10,
               -48,
               81,
               -89,
               47,
               -31,
               95,
               112,
               -66,
               31,
               -89,
               -71,
               69,
               14,
               -30,
               -128,
               121,
               -14,
               107,
               -2,
               -75,
               -111,
               117
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 40657828 : -1466867313) {
                  case -1466867313:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1f89a1[var0] = var7;
                     return var7;
                  case 40657828:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-395373976) {
                        case -395373976:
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
      _b_9fcb47[0] = new byte[]{
         -57,
         -35,
         -38,
         115,
         40,
         -94,
         -45,
         -53,
         11,
         -121,
         -125,
         -3,
         74,
         94,
         -72,
         -14,
         -84,
         -49,
         70,
         11,
         85,
         52,
         82,
         78,
         107,
         8,
         -88,
         -58,
         43,
         52,
         -90,
         -75,
         -57,
         -43,
         -38,
         123,
         -39,
         -4,
         76
      };
      _b_9fcb47[1] = new byte[]{7, 45, 90, 61, 91, 42, 55, -20, -22, 65, 106, -41, -77, -46};
      _b_9fcb47[2] = new byte[]{-67, 75, 16, -109, -70, 93, 34, 78, 31, 105, 60, 118, 79, -83, 28, 102, -54, 51, -9, -114, 79, -37, -11, -57};
      _b_9fcb47[3] = new byte[]{24, -22, -34, 105, 68, -22, -82, -74, -25};
      _b_9fcb47[4] = new byte[]{-16, 30, -78, -37, -96, 1, -41};
      _b_9fcb47[5] = new byte[]{-83, 46, 124, -80, -90};
      _b_9fcb47[6] = new byte[]{97, 48, 53, 27, 126, 35};
   }

   private static File _native_api_18(File var0) {
      switch ((4755 * 4756 & 1) != 0 ? -1583307730 : 1664172486) {
         case -1583307730:
            throw null;
         case 1664172486:
            Path var1 = var0.toPath().toAbsolutePath().normalize();
            String var3 = String.valueOf(var1.getFileName());
            Path var2 = var1.resolveSibling(
               new String(new char[]{(char)('즥' ^ '즋')})
                  + var3
                  + new String(
                     new char[]{
                        (char)(19289 ^ 19316),
                        (char)(31899 ^ 31976),
                        (char)(29395 ^ 29366),
                        (char)('먥' ^ '멑'),
                        (char)(22791 ^ 22899),
                        (char)('ꑳ' ^ 'ꐚ'),
                        (char)('꤀' ^ 'ꥮ'),
                        (char)(10558 ^ 10585),
                        (char)(30325 ^ 30214),
                        (char)(21170 ^ 21151),
                        (char)(27077 ^ 27046),
                        (char)('髈' ^ '骩'),
                        (char)(23999 ^ 24028),
                        (char)(21512 ^ 21600),
                        (char)(11554 ^ 11591)
                     }
                  )
            );
            _jvm_bridge_27().put(var1, var2);
            return var2.toFile();
         default:
            throw null;
      }
   }

   private static void _native_api_19() {
      switch ((4644 * 4645 & 1) != 0 ? -937815501 : -190424734) {
         case -937815501:
            throw null;
         case -190424734:
            Iterator var0 = _jvm_bridge_28().entrySet().iterator();

            while (true) {
               switch (var0.hasNext() ? 1805582837 : 1500794218) {
                  case 1500794218:
                     return;
                  case 1805582837:
                     Entry var1 = (Entry)var0.next();
                     _jvm_bridge_29((Path)var1.getKey(), (Path)var1.getValue());
                     switch (758692598) {
                        case 758692598:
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

   private static void _native_api_20(Path var0, Path var1) {
      if ((3896 * 3897 & 1) != 0) {
         throw null;
      } else {
         try {
            Files.createDirectories(var1);
            HashSet var3 = new HashSet();
            if (Files.isDirectory(var0)) {
               Stream var2 = Files.walk(var0);

               try {
                  for (Path var5 : var2.filter(_jvm_bridge_30()).toList()) {
                     if (_jvm_bridge_31(var5)) {
                        Path var6 = var1.resolve(var0.relativize(var5)).normalize();
                        if (!var6.startsWith(var1)) {
                           throw new IOException(
                              new String(
                                 new char[]{
                                    (char)(10246 ^ 11322),
                                    (char)(30512 ^ 29445),
                                    (char)('\ud9e0' ^ '\udddd'),
                                    (char)(21926 ^ 20968),
                                    (char)('踷' ^ '踗'),
                                    (char)(15893 ^ 14887),
                                    (char)(9891 ^ 8862),
                                    (char)(12372 ^ 13409),
                                    (char)(24010 ^ 24042),
                                    (char)('욗' ^ '슨'),
                                    (char)('\uea00' ^ '\uee30'),
                                    (char)('폻' ^ 'ퟄ'),
                                    (char)('졋' ^ '챱'),
                                    (char)('ꦩ' ^ '궑'),
                                    (char)(24388 ^ 24420),
                                    (char)('鞱' ^ '鎋'),
                                    (char)(12173 ^ 11192),
                                    (char)('ꒃ' ^ 'ꃋ'),
                                    (char)('\ud8be' ^ '\udc8e')
                                 }
                              )
                           );
                        }

                        Files.createDirectories(var6.getParent());
                        _jvm_bridge_32(var5.toFile()).save(var6.toFile());
                        var3.add(var6);
                     }
                  }
               } finally {
                  if (var2 != null) {
                     var2.close();
                  }
               }
            }

            Stream var19 = Files.walk(var1);

            try {
               for (Path var21 : var19.filter(_jvm_bridge_33()).toList()) {
                  if (_jvm_bridge_34(var21) && !var3.contains(var21)) {
                     Files.delete(var21);
                  }
               }
            } finally {
               if (var19 != null) {
                  var19.close();
               }
            }
         } catch (IOException var18) {
            String var9 = String.valueOf(var0.getFileName());
            throw new IllegalArgumentException(_str_591070(0, 2095554910) + var9, var18);
         }
      }
   }

   private static boolean _native_api_21(Path var0) {
      switch ((816 * 817 & 1) != 0 ? 1396647427 : 1420588754) {
         case 1396647427:
            throw null;
         case 1420588754:
            return ((switch (!var0.toString()
                  .endsWith(new String(new char[]{(char)(9598 ^ 9552), (char)(28586 ^ 28627), (char)('ꁻ' ^ 'ꀖ'), (char)(15713 ^ 15629)}))
               ? 2000721858
               : 180213236) {
               case 2000721858 -> {
                  switch (var0.toString()
                        .endsWith(
                           new String(
                              new char[]{(char)(24401 ^ 24447), (char)('턶' ^ '텏'), (char)('臈' ^ '膩'), (char)('\udede' ^ '\udeb3'), (char)('\ueb02' ^ '\ueb6e')}
                           )
                        )
                     ? -738782989
                     : -766180347) {
                     case -766180347:
                        yield 1525375250 ^ 1525375250;
                     case -738782989:
                        break;
                     default:
                        throw null;
                  }
               }
               case 180213236 -> {
                  yield (18059691 ^ -18059690) + ((18059691 & -18059690) << 1);
                  switch (663877776) {
                     case 663877776:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private static void _native_api_22() {
      switch ((7862 * 7863 & 1) != 0 ? 1649091435 : 1407084983) {
         case 1407084983:
            _jvm_bridge_35().clear();
            return;
         case 1649091435:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_23(Path var0) {
      switch ((2811 * 2812 & 1) != 0 ? 1062327420 : -1692074741) {
         case -1692074741:
            return Files.isRegularFile(var0);
         case 1062327420:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_24(Path var0) {
      switch ((8722 * 8723 & 1) != 0 ? -509352846 : -1777884471) {
         case -1777884471:
            return Files.isRegularFile(var0);
         case -509352846:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_25() {
      return var0 -> _native_api_24(var0);
   }

   private static Predicate _jvm_bridge_26() {
      return var0 -> _native_api_23(var0);
   }

   private static Map _jvm_bridge_27() {
      return _f_8b27c3();
   }

   private static Map _jvm_bridge_28() {
      return _f_9e8104();
   }

   private static void _jvm_bridge_29(Path var0, Path var1) {
      refresh(var0, var1);
   }

   private static Predicate _jvm_bridge_30() {
      return _lambda_bridge_9();
   }

   private static boolean _jvm_bridge_31(Path var0) {
      return yaml(var0);
   }

   private static YamlConfiguration _jvm_bridge_32(File var0) {
      return SettingsAccess.yaml(var0);
   }

   private static Predicate _jvm_bridge_33() {
      return _lambda_bridge_10();
   }

   private static boolean _jvm_bridge_34(Path var0) {
      return yaml(var0);
   }

   private static Map _jvm_bridge_35() {
      return _f_384101();
   }
}
