package t.me.bruhstudio.bruhfuncharges.storage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Properties;

final class SqlBackendState {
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
   private static String[] _c_506a19;
   private static byte[][] _b_b66c5e;

   private SqlBackendState() {
   }

   static Path file(SqlSettings var0) {
      return _native_api_12(var0);
   }

   static String value(SqlSettings var0, File var1) {
      return _native_api_13(var0, var1);
   }

   static Properties read(SqlSettings var0) throws IOException {
      return _native_api_14(var0);
   }

   static synchronized void check(SqlSettings var0, File var1) throws SQLException {
      _native_api_15(var0, var1);
   }

   static synchronized void record(SqlSettings var0, File var1) throws SQLException {
      _native_api_16(var0, var1);
   }

   private static void _sec_f61afd() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_cd5b73(int var0, int var1) {
      String var2 = _c_506a19[var0];
      switch (var2 != null ? -1882498444 : 369005608) {
         case -1882498444:
            return var2;
         case 369005608:
            byte[] var3 = _b_b66c5e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               13, -59, -2, -41, -115, 6, -44, 48, 56, 7, 66, -29, 22, 12, 111, 94, -112, -90, 100, 8, -39, 120, 53, -34, 54, -26, 27, 82, 17, -112, 72, -72
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1924964474 : -836677868) {
                  case -1924964474:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (453007071) {
                        case 453007071:
                           continue;
                        default:
                           throw null;
                     }
                  case -836677868:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_506a19[var0] = var7;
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
      _b_b66c5e[0] = new byte[]{
         7,
         25,
         88,
         -91,
         -60,
         -118,
         93,
         72,
         104,
         -98,
         -121,
         -97,
         18,
         -122,
         -17,
         49,
         -35,
         60,
         -24,
         112,
         -103,
         -92,
         -65,
         -91,
         116,
         118,
         -105,
         33,
         80,
         76,
         -64,
         -52,
         78,
         75,
         122,
         -66,
         -64,
         -107,
         95,
         13,
         126,
         -98,
         -63,
         -111,
         64,
         -107,
         -86,
         48,
         -61,
         51,
         -11,
         118,
         -107,
         -19,
         -66,
         -92,
         50,
         110,
         -106,
         38,
         70,
         76,
         -39,
         -60,
         91,
         94,
         126,
         -66,
         -110,
         -38,
         67,
         72,
         122,
         -114,
         -44,
         -105,
         92,
         -105,
         -86,
         55,
         -37,
         122,
         -13,
         112,
         -100,
         -25,
         -92,
         -86,
         100,
         123,
         -118,
         42,
         21,
         31,
         -39,
         -60,
         69,
         92,
         59,
         -91,
         -37,
         -38,
         84,
         64,
         108,
         -113,
         -34,
         -34,
         86,
         -111,
         -2,
         34,
         -102
      };
      _b_b66c5e[1] = new byte[]{
         -55, 90, 66, 58, 101, -116, 38, -63, -38, -104, -12, 64, -62, -93, -15, -3, 99, 57, -60, -20, 59, -14, -57, 48, -44, 108, -88, -75, -9, 26, -5
      };
      _b_b66c5e[2] = new byte[]{
         111,
         -37,
         62,
         -42,
         -33,
         38,
         54,
         127,
         108,
         43,
         -70,
         -85,
         72,
         45,
         -61,
         11,
         -64,
         -101,
         -113,
         76,
         -100,
         68,
         -103,
         -112,
         105,
         -59,
         -18,
         72,
         0,
         -79,
         -85,
         -71,
         76,
         -26,
         19,
         -113,
         -39,
         59,
         120,
         117,
         104,
         60,
         -81,
         -30,
         72,
         49,
         -61,
         28,
         -45,
         -116,
         -116,
         76,
         -122,
         67,
         -48,
         -98,
         107,
         -38
      };
      _b_b66c5e[3] = new byte[]{
         -1,
         106,
         -45,
         126,
         83,
         -68,
         -73,
         -123,
         -20,
         -86,
         110,
         86,
         -61,
         -30,
         127,
         -56,
         109,
         72,
         83,
         -82,
         26,
         -47,
         19,
         109,
         -89,
         69,
         61,
         -31,
         -63,
         58,
         106,
         11,
         -35
      };
      _b_b66c5e[4] = new byte[]{-32, 44, -95, -41, 35, -6, -128, 60, -102, -75, 16, -30, -95, -12};
      _b_b66c5e[5] = new byte[]{3, -96, 122, -76, -101, 103, 4, 83, 54, 119, -41, -114, 4, 97, -21, 45, -48, -60, -11, 107, -43, 9, -73, -79};
      _b_b66c5e[6] = new byte[]{-21, 101, 37, 10, 40, -76, 25, -17, -125};
      _b_b66c5e[7] = new byte[]{65, -69, -8, -4, -114, 117, -47};
      _b_b66c5e[8] = new byte[]{-101, -16, -62, 90, 15};
      _b_b66c5e[9] = new byte[]{16, 9, -100, 45, -112, -53};
   }

   private static Path _native_api_12(SqlSettings var0) {
      switch ((4603 * 4604 & 1) != 0 ? 527292763 : 876163387) {
         case 527292763:
            throw null;
         case 876163387:
            return _jvm_bridge_18(var0)
               .resolve(
                  new String(
                     new char[]{
                        (char)(16971 ^ 16997),
                        (char)(23126 ^ 23077),
                        (char)(28542 ^ 28431),
                        (char)('ꯨ' ^ 'ꮄ'),
                        (char)('쫠' ^ '쫍'),
                        (char)(15736 ^ 15642),
                        (char)('쾠' ^ '쿁'),
                        (char)('쥥' ^ '줆'),
                        (char)(8164 ^ 8079),
                        (char)('뱺' ^ '밟'),
                        (char)(20041 ^ 20007),
                        (char)(13513 ^ 13485),
                        (char)('ꛅ' ^ 'ꛨ'),
                        (char)(30881 ^ 30930),
                        (char)(19969 ^ 20085),
                        (char)(24813 ^ 24716),
                        (char)(14888 ^ 14940),
                        (char)(10438 ^ 10403),
                        (char)('襭' ^ '襃'),
                        (char)(9045 ^ 8997),
                        (char)(23131 ^ 23081),
                        (char)(30090 ^ 30181),
                        (char)('\ue5be' ^ '\ue5ce'),
                        (char)('赁' ^ '贤'),
                        (char)(29913 ^ 29867),
                        (char)(31402 ^ 31454),
                        (char)('\ue5f2' ^ '\ue59b'),
                        (char)('\uded9' ^ '\udebc'),
                        (char)(30202 ^ 30089)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private static String _native_api_13(SqlSettings var0, File var1) {
      if ((879 * 880 & 1) != 0) {
         throw null;
      } else {
         Path var2 = _jvm_bridge_19(var0, var1).toAbsolutePath().normalize();
         String var3 = (var2.startsWith(_jvm_bridge_20(var0)) ? _jvm_bridge_21(var0).relativize(var2) : var2)
            .toString()
            .replace((char)(1156837028 ^ 1156837112), (char)((35277996 ^ -35277949) + ((35277996 & -35277949) << 1)))
            .toLowerCase(Locale.ROOT);
         String var13;
         if (_jvm_bridge_22(var0)) {
            var13 = _jvm_bridge_23(var0).toLowerCase(Locale.ROOT);
            int var10001 = _jvm_bridge_24(var0);
            String var9 = _jvm_bridge_26(var0);
            String var8 = _jvm_bridge_25(var0);
            int var7 = var10001;
            String var6 = var13;
            var13 = var6
               + new String(new char[]{(char)(27794 ^ 27816)})
               + var7
               + new String(new char[]{(char)(8382 ^ 8337)})
               + var8
               + new String(new char[]{(char)('를' ^ '륓')})
               + var9;
         } else {
            var13 = var3;
         }

         String var4 = var13;

         try {
            var13 = _jvm_bridge_27(var0);
            String var12 = HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)('둹' ^ '됪'),
                              (char)(21608 ^ 21536),
                              (char)(17595 ^ 17658),
                              (char)('\uefc8' ^ '\uefe5'),
                              (char)('잜' ^ '잮'),
                              (char)(17854 ^ 17803),
                              (char)(25915 ^ 25869)
                           }
                        )
                     )
                     .digest(var4.getBytes(StandardCharsets.UTF_8))
               );
            String var11 = var13;
            return var11 + new String(new char[]{(char)('铁' ^ '铻')}) + var12;
         } catch (NoSuchAlgorithmException var10) {
            throw new AssertionError(var10);
         }
      }
   }

   private static Properties _native_api_14(SqlSettings var0) {
      if ((7512 * 7513 & 1) != 0) {
         throw null;
      } else {
         Properties var1 = new Properties();
         Path var2 = _jvm_bridge_28(var0);
         if (Files.isRegularFile(var2)) {
            try (BufferedReader var3 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
               var1.load(var3);
            }
         }

         return var1;
      }
   }

   private static void _native_api_15(SqlSettings var0, File var1) {
      if ((2495 * 2496 & 1) != 0) {
         throw null;
      } else {
         try {
            String var2 = _jvm_bridge_29(var0).getProperty(_jvm_bridge_30(var0, var1));
            String var3 = _jvm_bridge_31(var0, var1);
            if (var2 != null && !var2.equals(var3)) {
               if (!var2.startsWith(
                     new String(
                        new char[]{
                           (char)(17893 ^ 17814),
                           (char)(27008 ^ 27121),
                           (char)(28272 ^ 28188),
                           (char)('웜' ^ '욵'),
                           (char)('뷄' ^ '붰'),
                           (char)(30598 ^ 30691),
                           (char)(28732 ^ 28678)
                        }
                     )
                  )
                  || !_jvm_bridge_32(var0)) {
                  String var4 = _jvm_bridge_33(var0, var1);
                  throw new SQLException(
                     new String(
                           new char[]{
                              (char)(22262 ^ 22181),
                              (char)(15548 ^ 15597),
                              (char)(4524 ^ 4576),
                              (char)('\ue418' ^ '\ue438'),
                              (char)('顧' ^ '頓'),
                              (char)('륦' ^ '뤇'),
                              (char)('\uef80' ^ '\ueff2'),
                              (char)('\ud926' ^ '\ud941'),
                              (char)('겈' ^ '곭'),
                              (char)(19799 ^ 19747),
                              (char)('킴' ^ '킔'),
                              (char)('쎝' ^ '쏾'),
                              (char)(25725 ^ 25621),
                              (char)('\ue08c' ^ '\ue0ed'),
                              (char)('ꉯ' ^ 'ꈁ'),
                              (char)(10917 ^ 10946),
                              (char)('펚' ^ '폿'),
                              (char)(24477 ^ 24569),
                              (char)('鍤' ^ '鍄'),
                              (char)('ꪀ' ^ 'ꫦ'),
                              (char)(11100 ^ 11059),
                              (char)(20343 ^ 20229),
                              (char)('\ue024' ^ '\ue004'),
                              (char)('왍' ^ '옩'),
                              (char)('\ude32' ^ '\ude53'),
                              (char)(8508 ^ 8520),
                              (char)(14456 ^ 14361),
                              (char)('걲' ^ '각'),
                              (char)('轋' ^ '輮'),
                              (char)(26538 ^ 26590),
                              (char)(24964 ^ 24996)
                           }
                        )
                        + var4
                        + _str_cd5b73(0, 501611556)
                  );
               }
            }
         } catch (IOException var5) {
            throw new SQLException(_str_cd5b73(1, -2083324281), var5);
         }
      }
   }

   private static void _native_api_16(SqlSettings var0, File var1) {
      if ((4212 * 4213 & 1) != 0) {
         throw null;
      } else {
         try {
            Properties var2 = _jvm_bridge_34(var0);
            String var3 = _jvm_bridge_35(var0, var1);
            String var4 = _jvm_bridge_36(var0, var1);
            if (!var4.equals(var2.getProperty(var3))) {
               var2.setProperty(var3, var4);
               Files.createDirectories(_jvm_bridge_37(var0));
               Path var5 = _jvm_bridge_38(var0)
                  .resolveSibling(
                     new String(
                        new char[]{
                           (char)(22422 ^ 22456),
                           (char)(31484 ^ 31375),
                           (char)(16711 ^ 16694),
                           (char)('넋' ^ '녧'),
                           (char)('횚' ^ '횷'),
                           (char)('뷮' ^ '붌'),
                           (char)('轄' ^ '輥'),
                           (char)('ꑶ' ^ 'ꐕ'),
                           (char)('\udae5' ^ '\uda8e'),
                           (char)('閧' ^ '闂'),
                           (char)('蔹' ^ '蕗'),
                           (char)('餳' ^ '饗'),
                           (char)('\uea5e' ^ '\uea73'),
                           (char)('뙤' ^ '똗'),
                           (char)(20022 ^ 20034),
                           (char)(24595 ^ 24690),
                           (char)('폲' ^ '펆'),
                           (char)(4853 ^ 4752),
                           (char)('茦' ^ '茈'),
                           (char)('\udcc2' ^ '\udcb2'),
                           (char)('쥪' ^ '줘'),
                           (char)('臤' ^ '膋'),
                           (char)('졧' ^ '젗'),
                           (char)('븬' ^ '빉'),
                           (char)(5549 ^ 5599),
                           (char)('뛻' ^ '뚏'),
                           (char)(19744 ^ 19785),
                           (char)(29312 ^ 29413),
                           (char)(31063 ^ 31012),
                           (char)(19243 ^ 19205),
                           (char)('겋' ^ '곿'),
                           (char)('鶂' ^ '鷯'),
                           (char)(12270 ^ 12190)
                        }
                     )
                  );

               try (BufferedWriter var6 = Files.newBufferedWriter(var5, StandardCharsets.UTF_8)) {
                  var2.store(var6, _str_cd5b73(2, 562843441));
               }

               try {
                  Path var13 = _jvm_bridge_39(var0);
                  CopyOption[] var14 = new CopyOption[(226266021 ^ -226266019) + ((226266021 & -226266019) << 1)];
                  var14[-264151533 + 264151533] = StandardCopyOption.ATOMIC_MOVE;
                  var14[-99477995 + 99477996] = StandardCopyOption.REPLACE_EXISTING;
                  Files.move(var5, var13, var14);
               } catch (AtomicMoveNotSupportedException var10) {
                  Path var10001 = _jvm_bridge_40(var0);
                  CopyOption[] var10002 = new CopyOption[-1492219401 ^ -1492219402];
                  var10002[-247218036 + 247218036] = StandardCopyOption.REPLACE_EXISTING;
                  Files.move(var5, var10001, var10002);
               }
            }
         } catch (IOException var12) {
            throw new SQLException(_str_cd5b73(3, -951857487), var12);
         }
      }
   }

   private static void _native_clinit_17() {
      _c_506a19 = new String[10];
      _b_b66c5e = new byte[10][];
      _str_chunk_0();
      _sec_f61afd();
   }

   private static Path _jvm_bridge_18(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_19(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static Path _jvm_bridge_20(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_21(SqlSettings var0) {
      return var0.root();
   }

   private static boolean _jvm_bridge_22(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_23(SqlSettings var0) {
      return var0.host();
   }

   private static int _jvm_bridge_24(SqlSettings var0) {
      return var0.port();
   }

   private static String _jvm_bridge_25(SqlSettings var0) {
      return var0.database();
   }

   private static String _jvm_bridge_26(SqlSettings var0) {
      return var0.tablePrefix();
   }

   private static String _jvm_bridge_27(SqlSettings var0) {
      return var0.backend();
   }

   private static Path _jvm_bridge_28(SqlSettings var0) {
      return file(var0);
   }

   private static Properties _jvm_bridge_29(SqlSettings var0) {
      return read(var0);
   }

   private static String _jvm_bridge_30(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_31(SqlSettings var0, File var1) {
      return value(var0, var1);
   }

   private static boolean _jvm_bridge_32(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_33(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static Properties _jvm_bridge_34(SqlSettings var0) {
      return read(var0);
   }

   private static String _jvm_bridge_35(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_36(SqlSettings var0, File var1) {
      return value(var0, var1);
   }

   private static Path _jvm_bridge_37(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_38(SqlSettings var0) {
      return file(var0);
   }

   private static Path _jvm_bridge_39(SqlSettings var0) {
      return file(var0);
   }

   private static Path _jvm_bridge_40(SqlSettings var0) {
      return file(var0);
   }
}
