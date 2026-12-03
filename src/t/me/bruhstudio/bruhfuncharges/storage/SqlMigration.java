package t.me.bruhstudio.bruhfuncharges.storage;

import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Driver;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class SqlMigration {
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
   private static final Object lock = new Object();
   private static final Map<String, SqlMigration.H2Source> h2Sources = new ConcurrentHashMap<>();
   private static String[] _c_cf5c8f = new String[120];
   private static byte[][] _b_2b56b5 = new byte[120][];

   private SqlMigration() {
   }

   public static void registerH2(File var0, File var1) {
      _native_api_35(var0, var1);
   }

   public static void registerH2(File var0, File var1, String var2, String var3) {
      _native_api_36(var0, var1, var2, var3);
   }

   static void ensure(SqlSettings var0, File var1, Connection var2) throws SQLException {
      _native_api_37(var0, var1, var2);
   }

   static Connection driver(String var0, String var1) throws SQLException {
      return _native_api_38(var0, var1);
   }

   static Connection driver(String var0, String var1, Properties var2) throws SQLException {
      return _native_api_39(var0, var1, var2);
   }

   static String hex(byte[] var0) {
      return _native_api_40(var0);
   }

   static String quote(String var0) {
      return _native_api_41(var0);
   }

   static long copyTables(Connection var0, Connection var1, boolean var2) throws SQLException {
      return _native_api_42(var0, var1, var2);
   }

   static String type(SqlMigration.Column var0, boolean var1, boolean var2) {
      return _native_api_43(var0, var1, var2);
   }

   static String portableDefault(String var0, boolean var1, boolean var2) throws SQLException {
      return _native_api_44(var0, var1, var2);
   }

   static Object value(ResultSet var0, int var1, SqlMigration.Column var2) throws SQLException {
      return _native_api_45(var0, var1, var2);
   }

   static byte[] rowHash(ResultSet var0, List<SqlMigration.Column> var1) throws SQLException {
      return _native_api_46(var0, var1);
   }

   static void accumulate(byte[] var0, byte[] var1) {
      _native_api_47(var0, var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _str_chunk_7();
      _str_chunk_8();
      _sec_f99ab1();
   }

   private static Function _lambda_bridge_17() {
      return _jvm_bridge_50();
   }

   private static Function _lambda_bridge_18() {
      return _jvm_bridge_51();
   }

   private static Function _lambda_bridge_19() {
      return _jvm_bridge_52();
   }

   private static Function _lambda_bridge_20() {
      return _jvm_bridge_53();
   }

   private static void _sec_f99ab1() {
   }

   private static Map _f_cc6435() {
      return h2Sources;
   }

   private static Map _f_eae059() {
      return h2Sources;
   }

   private static Object _f_813fa8() {
      return lock;
   }

   private static String _str_4e672a(int var0, int var1) {
      String var2 = _c_cf5c8f[var0];
      switch (var2 != null ? -1502749073 : 1770959408) {
         case -1502749073:
            return var2;
         case 1770959408:
            byte[] var3 = _b_2b56b5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -77,
               -39,
               -23,
               -69,
               -94,
               -111,
               -123,
               -35,
               92,
               -13,
               -69,
               -42,
               4,
               38,
               43,
               -48,
               -45,
               77,
               67,
               74,
               54,
               -50,
               -83,
               -36,
               -119,
               27,
               -49,
               100,
               112,
               -120,
               107,
               -15
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 603320212 : 1046625269) {
                  case 603320212:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-307657547) {
                        case -307657547:
                           continue;
                        default:
                           throw null;
                     }
                  case 1046625269:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cf5c8f[var0] = var7;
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
      _b_2b56b5[0] = new byte[]{17, 111, -69, -126, 116, 54, -106, -14, -20, 9, -15, -86, -25, -37, 117, -68, 61, -90, 81, 126};
      _b_2b56b5[1] = new byte[]{-78, -115, -109, 27, -23, -54};
      _b_2b56b5[2] = new byte[]{-9, 2, -48, -56, -4, 86, -96, -98, 25, 45, -79, -112, 92, -7, 12, -110, -123, -117};
      _b_2b56b5[3] = new byte[]{6, -93, 49, 48, 0, -4, 56, 67, -21, -103, 106, 89, -46, 71, -16, 58, 107, 42, -118, -96, -123, -66, 121, 69, 43, 96, 114};
      _b_2b56b5[4] = new byte[]{
         94,
         1,
         96,
         -90,
         21,
         89,
         6,
         -22,
         -16,
         60,
         125,
         -24,
         -128,
         -33,
         -114,
         -16,
         87,
         -76,
         -115,
         20,
         -57,
         76,
         107,
         -28,
         30,
         -7,
         100,
         77,
         -25,
         122,
         -83,
         -46,
         51,
         43,
         35,
         -96,
         8,
         79,
         17,
         -42,
         -4,
         7,
         53,
         -33,
         -78,
         -27,
         -19,
         -18,
         87,
         -76,
         -26,
         106,
         -78,
         55,
         99,
         -126,
         120,
         -103,
         9,
         66,
         -6,
         119,
         -83,
         -41,
         35,
         62,
         67,
         -1,
         21,
         85,
         20,
         -58,
         -58,
         49,
         48,
         -50,
         -82,
         -1,
         -71,
         -35,
         114,
         -58,
         -25,
         107,
         -76,
         44,
         5,
         -32,
         108,
         -2,
         102,
         88,
         -107,
         109,
         -40,
         -43,
         58,
         94,
         108,
         -68,
         10,
         74,
         15,
         -48,
         -19,
         61,
         57,
         -31,
         -96,
         -7,
         -19,
         -6,
         95,
         -95,
         -20,
         108,
         -89,
         69,
         5,
         -5,
         24,
         -112,
         103,
         89,
         -7,
         111,
         -92
      };
      _b_2b56b5[5] = new byte[]{40, 17};
      _b_2b56b5[6] = new byte[]{110, 122, -14, 119, 120, 38};
      _b_2b56b5[7] = new byte[]{-116};
      _b_2b56b5[8] = new byte[]{-126, -93, 36, 31, -125, -6, 36, 79, 81, -71, 72, 84, 3, 70, -61, 85, -111, 52, -112, -28, 25, -47};
      _b_2b56b5[9] = new byte[]{14, -75, 105, 97, 109, -17, 109, 49, -82, -67, 1, 42, -4, 66, -118, 43, 110, 63, -59, -11, -125, -54, 73, 124, 61};
      _b_2b56b5[10] = new byte[]{-112, -74, -88, -64, -102, -28, -73, -86, 120, -122, -26, -56};
   }

   private static void _str_chunk_1() {
      _b_2b56b5[11] = new byte[]{
         -57,
         -116,
         -36,
         18,
         -116,
         -44,
         -70,
         94,
         105,
         -79,
         -51,
         121,
         55,
         117,
         3,
         111,
         -22,
         52,
         113,
         -9,
         25,
         -128,
         -37,
         114,
         -70,
         74,
         -26,
         -25,
         69,
         -61,
         65,
         66,
         -99,
         -117,
         -42,
         3,
         -46,
         -44,
         -80,
         108,
         112,
         -71,
         -124,
         126,
         61,
         100,
         46,
         109,
         -5,
         66,
         57,
         -59,
         47,
         -92,
         -78,
         67,
         -127,
         29,
         -86,
         -108,
         95,
         -63,
         68,
         95,
         -116,
         -102,
         -20,
         15,
         -97,
         -60,
         -73,
         45,
         114,
         -70,
         -106,
         121,
         7,
         105,
         28,
         124,
         -32,
         25,
         109,
         -13,
         14,
         -60,
         -108,
         111,
         -72,
         77,
         -7,
         -35,
         88,
         -53,
         85,
         114,
         -114,
         -117,
         -109,
         33,
         -84,
         -8,
         -110,
         33
      };
      _b_2b56b5[12] = new byte[]{-15, -24, 2, -124, -110, -78, 6, -44, 81, -32, 106, -49, 3, 31, -31, -50, -116, 20};
      _b_2b56b5[13] = new byte[]{
         58,
         2,
         100,
         -62,
         4,
         86,
         79,
         -106,
         -56,
         1,
         113,
         -86,
         -96,
         -20,
         -96,
         -24,
         115,
         -117,
         -64,
         33,
         -121,
         3,
         124,
         -28,
         33,
         -52,
         66,
         14,
         -44,
         66,
         -24,
         -122,
         24,
         73,
         106,
         -50,
         23,
         64,
         29,
         -79,
         -76,
         33,
         52,
         -87,
         -96,
         -5,
         -72,
         -11,
         112,
         -110,
         -59,
         33,
         -106,
         94,
         103,
         -106,
         41,
         -61,
         80,
         15,
         -36,
         88,
         -26,
         -55,
         2,
         8,
         35,
         -54,
         9,
         70,
         27,
         -84,
         -8,
         33,
         56,
         -76,
         -92,
         -72,
         -96,
         -90,
         54,
         -106,
         -60,
         34,
         -121,
         9,
         103,
         -74,
         41,
         -43,
         73,
         29,
         -42,
         83,
         -20,
         -116,
         24,
         19,
         35,
         -57,
         6,
         91,
         14,
         -74,
         -4,
         57,
         127
      };
      _b_2b56b5[14] = new byte[]{-92, -119, -84, 96, -74, -37, -36, 26, 10, -94, -5};
      _b_2b56b5[15] = new byte[]{35, 26, -16};
      _b_2b56b5[16] = new byte[]{100, -82, -61, 102, 105, -27, -92, 71, -112, -109, -40, 111, -8, 97, 37};
      _b_2b56b5[17] = new byte[]{42, 22, 31, 73, 107, 73, 96, 32, -58, 44, 74, 125, -111, -28, -45, 36, 26};
      _b_2b56b5[18] = new byte[]{46, 54, 88, -48, 101, 46, 41, -67};
      _b_2b56b5[19] = new byte[]{4};
      _b_2b56b5[20] = new byte[]{42, 70};
      _b_2b56b5[21] = new byte[]{120, -16, 18, 4, 106, -76, 29, 126, -113, -49, 76, 28, -66};
   }

   private static void _str_chunk_2() {
      _b_2b56b5[22] = new byte[]{39, -47, 123, 69, 54, -103, 30, 55, -80};
      _b_2b56b5[23] = new byte[]{123, -21, 74, -2, 58, -81, 118, -63, -104, -52, 22, -107, -100};
      _b_2b56b5[24] = new byte[]{
         -69,
         -22,
         -94,
         61,
         -44,
         -80,
         -34,
         71,
         34,
         -50,
         -9,
         86,
         104,
         16,
         98,
         65,
         -95,
         2,
         57,
         -76,
         76,
         -6,
         -32,
         65,
         -13,
         58,
         -109,
         -14,
         126,
         -82,
         49,
         97,
         -59,
         -112,
         -91,
         63,
         -59,
         -94,
         -49,
         89,
         60,
         -60,
         -20,
         71,
         120,
         11,
         118,
         69,
         -80,
         122,
         25,
         -78,
         99,
         -35,
         -55,
         106,
         -33
      };
      _b_2b56b5[25] = new byte[]{28, -16, -34, -86};
      _b_2b56b5[26] = new byte[]{123, -120, 3, -55, 109, -50, 110, -72};
      _b_2b56b5[27] = new byte[]{-112, -68, 109, 42, -122, -76, 72, 38, 98, -115, 46, 12, 58};
      _b_2b56b5[28] = new byte[]{
         -55,
         104,
         -84,
         -112,
         -126,
         48,
         -54,
         -36,
         103,
         85,
         -67,
         -5,
         57,
         -111,
         115,
         -19,
         -28,
         -48,
         1,
         117,
         23,
         100,
         -85,
         -16,
         -76,
         -82,
         -106,
         101,
         75,
         39,
         49,
         -64,
         -109,
         111,
         -90,
         -127,
         -36,
         48,
         -64,
         -18,
         126,
         93,
         -12,
         -4,
         51,
         -128,
         94,
         -17,
         -11,
         -90,
         73,
         66,
         37,
         64,
         -46,
         -57,
         -120,
         -15,
         -38,
         22,
         29,
         102,
         126,
         -125,
         -34,
         50
      };
      _b_2b56b5[29] = new byte[]{
         120,
         -13,
         -13,
         41,
         69,
         -82,
         -47,
         66,
         -90,
         -35,
         -82,
         94,
         -23,
         77,
         47,
         94,
         50,
         112,
         86,
         -62,
         -37,
         -91,
         -75,
         69,
         102,
         49,
         -40,
         -31,
         -40,
         -112,
         78,
         65,
         27,
         -5,
         -16,
         55,
         69,
         -88,
         -123,
         1,
         -73,
         -41,
         -65,
         83
      };
      _b_2b56b5[30] = new byte[]{60};
      _b_2b56b5[31] = new byte[]{117, -36, 38, -49, 117};
      _b_2b56b5[32] = new byte[]{20, -53, 127, 33, 20, -99, 2, 72, -25, -27, 34};
      _b_2b56b5[33] = new byte[]{-101, -28, -75, -126, -101, -78, -43, -23, 109, -54};
      _b_2b56b5[34] = new byte[]{-38, 12, -54, -25, -48, 71, -95, -102, 53, 39, -112, -102, 119, -2, 6, -122, -66, -105};
      _b_2b56b5[35] = new byte[]{112, -48, 21};
      _b_2b56b5[36] = new byte[]{-6, 119, 115, -3, -20, 43, 44};
   }

   private static void _str_chunk_3() {
      _b_2b56b5[37] = new byte[]{8, 35, -16, 42, 1, 107, -108};
      _b_2b56b5[38] = new byte[]{67, -38, -83, -126, 92, -109, -46, -1, -82, -14, -10};
      _b_2b56b5[39] = new byte[]{-95, 124};
      _b_2b56b5[40] = new byte[]{
         74,
         -62,
         52,
         86,
         75,
         -101,
         52,
         54,
         -71,
         -31,
         127,
         51,
         -32,
         39,
         -12,
         57,
         52,
         86,
         -2,
         -95,
         -45,
         -36,
         105,
         57,
         109,
         26,
         17,
         -126,
         -123,
         -125,
         -86,
         29,
         88,
         -45,
         61,
         51,
         78,
         -99,
         91,
         56,
         -42,
         -28,
         100,
         56,
         -31,
         42,
         -9,
         57,
         45,
         90,
         -99,
         -84,
         -61,
         -61,
         127,
         60,
         102,
         8,
         31,
         -30,
         -103,
         -103,
         -74,
         12,
         84,
         -55,
         43,
         51,
         95,
         -121,
         81,
         39,
         -77,
         -115,
         126,
         63,
         -20,
         52,
         -1,
         39,
         42,
         80,
         -102,
         -89,
         -47,
         -47,
         1,
         75,
         3,
         4,
         16,
         -120,
         -6,
         -126,
         -69,
         27,
         85,
         -62,
         39,
         93,
         73,
         -126,
         81,
         72,
         -55
      };
      _b_2b56b5[41] = new byte[]{43, 43, 100, -68, 33, 118, 5, -53, -59};
      _b_2b56b5[42] = new byte[]{-93, 83, -101, 27, -71, 12, -26, 117, 93};
      _b_2b56b5[43] = new byte[]{-114, 62, -52, 122};
      _b_2b56b5[44] = new byte[]{18, -31, 19, -37, 19, -71, 17, -80, -2, -48, 72, -78, -57, 24, -35, -69, 117, 127, -93};
      _b_2b56b5[45] = new byte[]{-43, 121, 64, 38, -37, 62, 63, 80, 53};
      _b_2b56b5[46] = new byte[]{-5, 42, 107, -121, -6, 114, 105, -10, 23, 27, 46, -30, 64, -37};
      _b_2b56b5[47] = new byte[]{-30, 80, -77, -26, -29, 8};
      _b_2b56b5[48] = new byte[]{103, 5, -8, 67};
      _b_2b56b5[49] = new byte[]{6, 60, 20, -73};
      _b_2b56b5[50] = new byte[]{94, 121, 75, 24, 65, 48, 52, 120, -69, 70, 16};
      _b_2b56b5[51] = new byte[]{17, -68, -99, 103, 9, -16, -2, 23, -2, -102, -53, 10, -74, 85};
   }

   private static void _str_chunk_4() {
      _b_2b56b5[52] = new byte[]{88, -86, 37, -60, 70, -11, 73, -85};
      _b_2b56b5[53] = new byte[]{44, 26, -3};
      _b_2b56b5[54] = new byte[]{-47, 48, 63, -75, -36, 127, 67, -37, 57, 10, 96, -36, 98, -39, -20, -53};
      _b_2b56b5[55] = new byte[]{-63, 105, 117, 3, -34, 32, 10, 116, 40, 74};
      _b_2b56b5[56] = new byte[]{32, 26, -73, 114, 32, 67, -47, 16, -53, 59};
      _b_2b56b5[57] = new byte[]{-122, 41, -52, -40, -106, 114, -88, -88, 118, 30, -119, -75, 42, -51, 5, -76};
      _b_2b56b5[58] = new byte[]{96, 29, 12, 44, 106, 84, 103, 68, -108, 61};
      _b_2b56b5[59] = new byte[]{-103, 35, 92, -108, -124, 118, 87, -6, 97, 20, 6, -17, 37, -37, -102, -28, -2, -77, -12, 98, 10};
      _b_2b56b5[60] = new byte[]{
         6,
         125,
         -127,
         -5,
         25,
         62,
         -21,
         -8,
         -16,
         75,
         -50,
         -98,
         -71,
         -98,
         78,
         -11,
         100,
         -30,
         38,
         111,
         -117,
         113,
         -59,
         -106,
         60,
         -65,
         -80,
         51,
         -55,
         47,
         18,
         -70,
         27
      };
      _b_2b56b5[61] = new byte[]{-124, 123, -91, 76, -107, 51, -45, 50, 7};
      _b_2b56b5[62] = new byte[]{87};
      _b_2b56b5[63] = new byte[]{-95};
      _b_2b56b5[64] = new byte[]{-126, -4, 69, 107, -126, -76, 57, 96, 118, -63, 7, 99};
      _b_2b56b5[65] = new byte[]{123};
      _b_2b56b5[66] = new byte[]{11};
   }

   private static void _str_chunk_5() {
      _b_2b56b5[67] = new byte[]{78, 30, 101, -122, 79, 71, 101, -26, -67, 36, 53, -6, -126, -114, -62, -120, 59, -99, -52, 127, -72};
      _b_2b56b5[68] = new byte[]{
         5,
         124,
         9,
         -52,
         59,
         40,
         34,
         -94,
         -53,
         67,
         83,
         -78,
         -118,
         -58,
         -40,
         -89,
         91,
         -22,
         -95,
         40,
         -20,
         103,
         89,
         -22,
         29,
         -76,
         60,
         82,
         -17,
         37,
         -100,
         -109,
         48,
         35,
         78
      };
      _b_2b56b5[69] = new byte[]{
         121,
         6,
         108,
         110,
         40,
         27,
         44,
         5,
         -104,
         97,
         22,
         16,
         -121,
         -68,
         -61,
         13,
         68,
         -110,
         -7,
         -101,
         -93,
         68,
         12,
         26,
         8,
         -128,
         60,
         -16,
         -6,
         24,
         -125,
         55,
         56,
         81,
         82,
         47,
         41,
         24,
         40,
         27,
         -49,
         126,
         26,
         22,
         -108,
         -68,
         -115,
         74
      };
      _b_2b56b5[70] = new byte[]{-119, 65, -119, -73};
      _b_2b56b5[71] = new byte[]{-67, 61, -6, 27, -84, 126, -1};
      _b_2b56b5[72] = new byte[]{-30, 108, 13, -107, -28, 51, 4};
      _b_2b56b5[73] = new byte[]{-38, 88, 71, -13, -38, 126, 38, -106, 92, 114, 30, -113, 4, -84, -103, -108, -96, -42, -6, 103};
      _b_2b56b5[74] = new byte[]{66, 98, -107, 55};
      _b_2b56b5[75] = new byte[]{
         -124, 119, -14, -112, -70, 35, -39, -2, 73, 92, -94, -28, 95, -124, 58, -22, -57, -12, 75, 32, 43, 100, -72, -6, -105, -76, -119, 14
      };
      _b_2b56b5[76] = new byte[]{-121, -64, -115};
      _b_2b56b5[77] = new byte[]{32, 88, 48, 120, 33, 1, 48};
      _b_2b56b5[78] = new byte[]{42, 27, 103, -48, 86, 53};
      _b_2b56b5[79] = new byte[]{36};
      _b_2b56b5[80] = new byte[]{-56, -15, -47, -101, -68, -52, -82, -17, 38};
      _b_2b56b5[81] = new byte[]{
         86,
         58,
         57,
         -59,
         104,
         110,
         18,
         -85,
         -104,
         5,
         99,
         -69,
         -39,
         -128,
         -22,
         -82,
         22,
         -94,
         -112,
         52,
         -21,
         33,
         117,
         -83,
         0,
         -5,
         25,
         18,
         -75,
         107,
         -72,
         -50,
         124,
         48,
         44,
         -124
      };
   }

   private static void _str_chunk_6() {
      _b_2b56b5[82] = new byte[]{
         68, -79, -118, 106, 26, -73, -15, 76, -25, -38, -41, 29, -84, 78, 72, 6, 123, 102, 40, -121, -114, -21, -115, 15, 45, 32, -94, -69, -55, -93, 3
      };
      _b_2b56b5[83] = new byte[]{-24, 58, 97, -84, -2, 124, 12};
      _b_2b56b5[84] = new byte[]{-52, 89, -75, 4, -45, 26, -33};
      _b_2b56b5[85] = new byte[]{81, 23, -2, 106, 76, 66};
      _b_2b56b5[86] = new byte[]{126, -122, 38, -49, 103, -60};
      _b_2b56b5[87] = new byte[]{56, -125, 72, 38, 32, -49, 43, 33};
      _b_2b56b5[88] = new byte[]{75, 62, -111, -118, 69, 121, -18, -4, -85, 125};
      _b_2b56b5[89] = new byte[]{-16, 115, -55, -24, -2, 52, -74, -98, 16, 48, -8, -2, 32, -28};
      _b_2b56b5[90] = new byte[]{61, 4, 27, 115, 34, 79, 118, 16};
      _b_2b56b5[91] = new byte[]{107, -58, 62, -45};
      _b_2b56b5[92] = new byte[]{-94, -18, 113, 53, -49, -39, 121};
      _b_2b56b5[93] = new byte[]{-50, -92, -71, -108};
      _b_2b56b5[94] = new byte[]{46, 69, -40, -10, 47, 5, -83, -112, -83, 24, -9};
      _b_2b56b5[95] = new byte[]{-93, -99, 10, 88, -75, -56, 106, 54, 72};
      _b_2b56b5[96] = new byte[]{77, -124, 76, -68, 66, -52, 32, -79};
   }

   private static void _str_chunk_7() {
      _b_2b56b5[97] = new byte[]{111, -12, -124, 27, 96, -68, -24, 22, -25, -90, -75, 28};
      _b_2b56b5[98] = new byte[]{-76, 2, -81, 125, -67, 64, -43, 8};
      _b_2b56b5[99] = new byte[]{
         -27,
         -10,
         -48,
         -83,
         -97,
         -44,
         -121,
         -80,
         103,
         -83,
         -65,
         -74,
         46,
         127,
         54,
         -86,
         -2,
         9,
         82,
         56,
         24,
         -10,
         -62,
         -39,
         -85,
         120,
         -75,
         7,
         38,
         -60,
         72,
         -28,
         -111,
         -83,
         -109,
         -40,
         -81,
         -85,
         -119,
         -53,
         11,
         -36
      };
      _b_2b56b5[100] = new byte[]{
         -93,
         -20,
         11,
         19,
         -105,
         -70,
         123,
         114,
         109,
         -51,
         78,
         43,
         34,
         18,
         -41,
         125,
         -29,
         98,
         -73,
         -13,
         83,
         -38,
         114,
         33,
         -103,
         16,
         26,
         -8,
         97,
         -106,
         -38,
         73,
         -114,
         -14,
         10,
         3,
         -108,
         -71,
         125,
         111,
         119,
         -120,
         67,
         101,
         97,
         17,
         -33,
         106,
         -9,
         117,
         -85,
         -73,
         0,
         -10,
         84,
         100,
         -95,
         33
      };
      _b_2b56b5[101] = new byte[]{21, 51, 127, -32, 113, 100, 25, -25, -114, 19, 67};
      _b_2b56b5[102] = new byte[]{-49, 94, -102, -13, -40, 13, -16, -104, 55, 104, -41, -119, 104, -96, 75, -121, -68};
      _b_2b56b5[103] = new byte[]{-45, 26, -57, 69, -93, 67, -94, 49, 60};
      _b_2b56b5[104] = new byte[]{39, -104, 50, -60, 93, -70, 101, -39, -91, -61, 93, -33, -112, 103, -93, -62, 46, 103, -76, 96, -34, -7, 82, -49, 28};
      _b_2b56b5[105] = new byte[]{-115, -87, 124, 102, -6, -117, 53, 101, 54, -24, 21, 119, 87, 21, -111, 101, -119, 81, -6};
      _b_2b56b5[106] = new byte[]{
         -108,
         -103,
         7,
         116,
         -31,
         -46,
         121,
         117,
         124,
         -4,
         83,
         108,
         71,
         119,
         -76,
         108,
         -13,
         66,
         -86,
         -15,
         117,
         -39,
         50,
         96,
         -87,
         20,
         39,
         -33,
         36,
         -36,
         -110,
         56,
         -86,
         -9,
         119,
         114,
         -11,
         -41,
         27,
         112,
         124,
         -4,
         83,
         109,
         71
      };
      _b_2b56b5[107] = new byte[]{-53, -47, -61, -80, -38, -106, -20, -73, 93, -12, -13, -50, 113, 33};
      _b_2b56b5[108] = new byte[]{28, 45, -118, 46, 13, 111, -91, 41, -113, 13, -70, 80, -93, -40};
      _b_2b56b5[109] = new byte[]{-23, -125};
      _b_2b56b5[110] = new byte[]{67};
      _b_2b56b5[111] = new byte[]{-92, -62, -101, 119, -44, -101, -2, 3, 75, -117};
   }

   private static void _str_chunk_8() {
      _b_2b56b5[112] = new byte[]{83, 126, -2, -70, 50, 46, -96, -59, -71, 82, -92, -45, -86, -29, 127, -33};
      _b_2b56b5[113] = new byte[]{
         -93,
         -20,
         -46,
         8,
         -105,
         -70,
         -94,
         105,
         109,
         -51,
         -105,
         48,
         34,
         18,
         14,
         102,
         -29,
         98,
         110,
         -24,
         83,
         -15,
         -128,
         124,
         -83,
         53,
         -21,
         -42,
         21,
         -70,
         77,
         23,
         -102,
         -25,
         -58,
         28,
         -124,
         -77,
         -19,
         104,
         122,
         -64,
         -106,
         125,
         32,
         70,
         67,
         120,
         -7,
         54,
         111,
         -19,
         7,
         -12,
         -59,
         115,
         -95,
         48,
         -24,
         -48,
         65,
         -74,
         71
      };
      _b_2b56b5[114] = new byte[]{-12, 44, 1, -70, -90, 113, 102, -48, 84, 93, 94, -42, 25, -62};
      _b_2b56b5[115] = new byte[]{-39, 45, 76, -48, -48, 97, 116, -74, 54, 18, 15, -77, 114, -38, -114, -85, -9, -66, -13, 33, 94, 46, 14, -69};
      _b_2b56b5[116] = new byte[]{-89, -51, -125, 111, -11, -105, -7, 11, 21};
      _b_2b56b5[117] = new byte[]{121, -124, -17, -127, 39, -63, -128};
      _b_2b56b5[118] = new byte[]{-94, -63, 35, 39, -89};
      _b_2b56b5[119] = new byte[]{-34, -40, 110, 72, -49, -111};
   }

   private static void _native_api_35(File var0, File var1) {
      switch ((199 * 200 & 1) != 0 ? -246197481 : 311433505) {
         case -246197481:
            throw null;
         case 311433505:
            _jvm_bridge_54(var0, var1, "", "");
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_36(File var0, File var1, String var2, String var3) {
      switch ((9155 * 9156 & 1) != 0 ? 366433699 : -1610709927) {
         case -1610709927:
            _jvm_bridge_55()
               .put(
                  var0.toPath().toAbsolutePath().normalize().toString(),
                  new SqlMigration.H2Source(var1, Objects.toString(var2, ""), Objects.toString(var3, ""))
               );
            return;
         case 366433699:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_37(SqlSettings var0, File var1, Connection var2) {
      if ((8753 * 8754 & 1) != 0) {
         throw null;
      } else {
         Path var3 = _jvm_bridge_56(var0, var1);
         SqlMigration.H2Source var4 = (SqlMigration.H2Source)_jvm_bridge_57().get(var1.toPath().toAbsolutePath().normalize().toString());
         File var5 = var4 == null ? null : _jvm_bridge_58(var4);
         if (var5 == null) {
            String var6 = var1.getName();
            File var10002 = var1.getParentFile();
            String var28 = var6.replaceFirst(_str_4e672a(0, 272337290), "");
            var5 = new File(var10002, var28 + _str_4e672a(1, -1911801553));
         }

         Path var50 = _jvm_bridge_59(var0) && Files.isRegularFile(var3) ? var3 : var5.toPath();
         if (Files.isRegularFile(var50) && (_jvm_bridge_60(var0) || !var50.equals(var3))) {
            synchronized (_jvm_bridge_61()) {
               SqlDialect var8 = _jvm_bridge_62(var0, var1);
               Connection var9 = _jvm_bridge_63(var8, var2);
               String var10 = _str_4e672a(2, 743811639);

               try (Statement var11 = var9.createStatement()) {
                  var11.execute(_str_4e672a(3, -895670026) + var10 + _str_4e672a(4, 1759947717));
               }

               String var10000 = _jvm_bridge_64(var0, var1);
               String var29 = var50.getFileName().toString().endsWith(_str_4e672a(1, -1911801553)) ? _str_4e672a(5, 120519411) : _str_4e672a(6, -1518873938);
               String var57 = var10000;
               String var51 = var57 + _str_4e672a(7, 1136630032) + var29;
               String var12 = _jvm_bridge_65(var51.getBytes(StandardCharsets.UTF_8));
               String var13 = _jvm_bridge_66(
                  var50.toAbsolutePath()
                     .normalize()
                     .toString()
                     .replace((char)(-119870932 + 119871024), (char)((25941087 ^ -25941040) + ((25941087 & -25941040) << 1)))
                     .getBytes(StandardCharsets.UTF_8)
               );
               int var14 = -756377175 ^ -756377175;

               try (PreparedStatement var15 = var9.prepareStatement(_str_4e672a(8, -511623326) + var10 + _str_4e672a(9, -1614267491))) {
                  var15.setString((56395795 ^ -56395794) + ((56395795 & -56395794) << 1), var12);
                  var15.setString(-22605425 + 22605427, var13);

                  try (ResultSet var16 = var15.executeQuery()) {
                     while (var16.next()) {
                        if (var12.equals(var16.getString((254969691 ^ -254969690) + ((254969691 & -254969690) << 1)))) {
                           return;
                        }

                        var14 = -90564661 + 90564662;
                     }
                  }
               }

               if (var14 != 0) {
                  try (PreparedStatement var53 = var9.prepareStatement(
                        _str_4e672a(10, 1041375594) + var10 + _str_4e672a(11, -598071716) + var10 + _str_4e672a(12, 2057528930)
                     )) {
                     var53.setString((120805281 ^ -120805280) + ((120805281 & -120805280) << 1), var12);
                     var53.setString((33865515 ^ -33865513) + ((33865515 & -33865513) << 1), var13);
                     var53.executeUpdate();
                  }
               } else if (!_jvm_bridge_67(var0)) {
                  throw new SQLException(_str_4e672a(13, 418037445));
               } else {
                  try {
                     Path var52 = _jvm_bridge_68(var0).resolve(_str_4e672a(14, -1221319879));
                     Files.createDirectories(var52);
                     boolean var54 = var50.getFileName().toString().endsWith(_str_4e672a(1, -1911801553));
                     String var10001 = var12.substring(-116868822 + 116868822, (31103266 ^ -31103250) + ((31103266 & -31103250) << 1));
                     var29 = var54 ? _str_4e672a(1, -1911801553) : _str_4e672a(15, 1434167230);
                     var57 = var10001;
                     Path var17 = var52.resolve(var57 + var29);
                     Files.deleteIfExists(var17);
                     if (var54) {
                        Files.copy(var50, var17);
                     } else {
                        var10000 = _str_4e672a(16, -213056072);
                        var57 = var50.toAbsolutePath()
                           .toString()
                           .replace((char)(235089751 ^ 235089675), (char)((223099457 ^ -223099410) + ((223099457 & -223099410) << 1)));

                        try (
                           Connection var18 = _jvm_bridge_69(var10000, _str_4e672a(17, -1852527629) + var57 + _str_4e672a(18, 266240674));
                           Statement var19 = var18.createStatement();
                        ) {
                           var57 = var17.toAbsolutePath()
                              .toString()
                              .replace((char)((192676145 ^ -192676053) + ((192676145 & -192676053) << 1)), (char)(-21971798 + 21971845))
                              .replace(_str_4e672a(19, -1373233520), _str_4e672a(20, 1282390206));
                           var19.execute(_str_4e672a(21, -357013347) + var57 + _str_4e672a(19, -1373233520));
                        }
                     }

                     String var55 = _jvm_bridge_70(Files.readAllBytes(var17));
                     if (var54) {
                        var57 = var17.toAbsolutePath()
                           .toString()
                           .replace((char)(285581484 ^ 285581552), (char)(-227625047 + 227625094))
                           .replaceFirst(_str_4e672a(22, -1996544312), "");
                        var10000 = _str_4e672a(23, 650204834) + var57 + _str_4e672a(24, -989302221);
                     } else {
                        var57 = var17.toAbsolutePath()
                           .toString()
                           .replace((char)(-149412487 ^ -149412571), (char)((129800794 ^ -129800747) + ((129800794 & -129800747) << 1)));
                        var10000 = _str_4e672a(17, -1852527629) + var57 + _str_4e672a(18, 266240674);
                     }

                     String var56 = var10000;
                     Properties var20 = new Properties();
                     if (var54 && var4 != null) {
                        var20.setProperty(_str_4e672a(25, 1666341594), _jvm_bridge_71(var4));
                        var20.setProperty(_str_4e672a(26, 26816696), _jvm_bridge_72(var4));
                     }

                     try (Connection var21 = _jvm_bridge_73(var54 ? _str_4e672a(27, -1075636404) : _str_4e672a(16, -213056072), var56, var20)) {
                        long var22 = _jvm_bridge_75(var21, var9, _jvm_bridge_74(var0));

                        try (PreparedStatement var24 = var9.prepareStatement(_str_4e672a(10, 1041375594) + var10 + _str_4e672a(28, 1579860562))) {
                           var24.setString((265438040 ^ -265438039) + ((265438040 & -265438039) << 1), var12);
                           var24.setString(950398842 ^ 950398840, var55);
                           var24.setLong(-229796571 + 229796574, var22);
                           var24.setLong(-15003509 + 15003513, System.currentTimeMillis());
                           var24.executeUpdate();
                        }

                        var9.commit();
                        var9.setAutoCommit(((-79725751 + 79725752) != 0));
                     } catch (RuntimeException | SQLException var45) {
                        try {
                           var9.rollback();
                           var9.setAutoCommit(((-1985086068 ^ -1985086067) != 0));
                        } catch (SQLException var30) {
                           var45.addSuppressed(var30);
                        }

                        throw var45;
                     }
                  } catch (IOException var46) {
                     throw new SQLException(_str_4e672a(29, -59487352), var46);
                  }
               }
            }
         }
      }
   }

   private static Connection _native_api_38(String var0, String var1) {
      switch ((3083 * 3084 & 1) != 0 ? 1011413665 : 1500060977) {
         case 1011413665:
            throw null;
         case 1500060977:
            return _jvm_bridge_76(var0, var1, new Properties());
         default:
            throw null;
      }
   }

   private static Connection _native_api_39(String var0, String var1, Properties var2) {
      if ((8205 * 8206 & 1) != 0) {
         throw null;
      } else {
         try {
            Driver var3 = (Driver)Class.forName(var0, ((122073759 ^ 122073758) != 0), SqlMigration.class.getClassLoader())
               .getDeclaredConstructor()
               .newInstance();
            Connection var4 = var3.connect(var1, var2);
            if (var4 == null) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)('벾' ^ '볷'),
                        (char)(27929 ^ 28020),
                        (char)('\ua634' ^ 'Ꙅ'),
                        (char)(19303 ^ 19208),
                        (char)('輡' ^ '轓'),
                        (char)('뽓' ^ '뼧'),
                        (char)(19678 ^ 19710),
                        (char)(28091 ^ 28127),
                        (char)('빂' ^ '븰'),
                        (char)('鸥' ^ '鹌'),
                        (char)(22262 ^ 22144),
                        (char)('굫' ^ '괎'),
                        (char)(28948 ^ 29030),
                        (char)('됗' ^ '됷'),
                        (char)('\udb72' ^ '\udb00'),
                        (char)(6282 ^ 6383),
                        (char)('뫹' ^ '몓'),
                        (char)('錳' ^ '鍖'),
                        (char)('ꌀ' ^ 'ꍣ'),
                        (char)('\ue719' ^ '\ue76d'),
                        (char)(20902 ^ 20931),
                        (char)(18739 ^ 18775),
                        (char)('퀨' ^ '퀈'),
                        (char)('蝔' ^ '蜁'),
                        (char)(23217 ^ 23267),
                        (char)('ꊤ' ^ 'ꋨ')
                     }
                  )
               );
            } else {
               return var4;
            }
         } catch (SQLException var6) {
            throw var6;
         } catch (Exception var7) {
            throw new SQLException(
               new String(
                     new char[]{
                        (char)('\ud9ea' ^ '\ud9a6'),
                        (char)('퉱' ^ '툔'),
                        (char)(4140 ^ 4171),
                        (char)(4804 ^ 4773),
                        (char)('ꂗ' ^ 'ꃴ'),
                        (char)(5652 ^ 5741),
                        (char)(23246 ^ 23278),
                        (char)('푏' ^ '퐦'),
                        (char)(19478 ^ 19579),
                        (char)(16573 ^ 16589),
                        (char)(26890 ^ 26981),
                        (char)('ꧬ' ^ 'ꦞ'),
                        (char)('臥' ^ '膑'),
                        (char)(25764 ^ 25732),
                        (char)(10412 ^ 10462),
                        (char)('뉾' ^ '눛'),
                        (char)('ꟻ' ^ '꞊'),
                        (char)(23865 ^ 23884),
                        (char)(26552 ^ 26577),
                        (char)(8589 ^ 8703),
                        (char)(19239 ^ 19266),
                        (char)('鍼' ^ '錏'),
                        (char)('霮' ^ '霎'),
                        (char)('鏬' ^ '鎦'),
                        (char)(16201 ^ 16141),
                        (char)('荨' ^ '茪'),
                        (char)('뗲' ^ '떱'),
                        (char)('\ue0c3' ^ '\ue0e3'),
                        (char)('뛼' ^ '뚘'),
                        (char)(31765 ^ 31847),
                        (char)('얥' ^ '엌'),
                        (char)('辣' ^ '迕'),
                        (char)('蠦' ^ '衃'),
                        (char)(7800 ^ 7690),
                        (char)(10001 ^ 10033)
                     }
                  )
                  + var0,
               var7
            );
         }
      }
   }

   private static String _native_api_40(byte[] var0) {
      if ((4786 * 4787 & 1) != 0) {
         throw null;
      } else {
         try {
            return HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)(8971 ^ 9048),
                              (char)(23933 ^ 23861),
                              (char)(8319 ^ 8254),
                              (char)('ퟰ' ^ 'ퟝ'),
                              (char)(14987 ^ 15033),
                              (char)('觴' ^ '见'),
                              (char)('\uea90' ^ '\ueaa6')
                           }
                        )
                     )
                     .digest(var0)
               );
         } catch (NoSuchAlgorithmException var2) {
            throw new AssertionError(var2);
         }
      }
   }

   private static String _native_api_41(String var0) {
      switch ((2972 * 2973 & 1) != 0 ? -15362879 : -74141628) {
         case -74141628:
            String var1 = var0.replace(new String(new char[]{(char)('鎅' ^ '鏥')}), new String(new char[]{(char)('艊' ^ '航'), (char)('퀱' ^ '큑')}));
            return new String(new char[]{(char)('頜' ^ '顼')}) + var1 + new String(new char[]{(char)(16747 ^ 16651)});
         case -15362879:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_42(Connection var0, Connection var1, boolean var2) {
      if ((5026 * 5027 & 1) != 0) {
         throw null;
      } else {
         DatabaseMetaData var3 = var0.getMetaData();
         ArrayList var4 = new ArrayList();
         String var10003 = _str_4e672a(30, -1698975574);
         String[] var10004 = new String[(194705006 ^ -194705005) + ((194705006 & -194705005) << 1)];
         var10004[(214839415 ^ -214839415) + ((214839415 & -214839415) << 1)] = _str_4e672a(31, 948782226);

         try (ResultSet var5 = var3.getTables(null, null, var10003, var10004)) {
            while (var5.next()) {
               String var6 = var5.getString(_str_4e672a(32, -690727949));
               String var7 = var5.getString(_str_4e672a(33, 1964932220));
               if ((var6 == null || !var6.equalsIgnoreCase(_str_4e672a(34, 325425952)) && !var6.equalsIgnoreCase(_str_4e672a(35, -1313910640)))
                  && !var7.startsWith(_str_4e672a(36, 804708154))
                  && !var7.equalsIgnoreCase(_str_4e672a(2, 743811639))) {
                  ArrayList var8 = new ArrayList();
                  ArrayList var9 = new ArrayList();

                  try (ResultSet var10 = var3.getPrimaryKeys(null, var6, var7)) {
                     TreeMap var11 = new TreeMap();

                     while (var10.next()) {
                        var11.put(var10.getShort(_str_4e672a(37, -834617360)), var10.getString(_str_4e672a(38, 1812483251)));
                     }

                     var9.addAll(var11.values());
                  }

                  HashMap var66 = new HashMap();
                  if (var3.getDatabaseProductName().equalsIgnoreCase(_str_4e672a(39, 172595034))) {
                     try (PreparedStatement var72 = var0.prepareStatement(_str_4e672a(40, -1466868054))) {
                        var72.setString(-79151253 + 79151254, var6);
                        var72.setString((51505885 ^ -51505883) + ((51505885 & -51505883) << 1), var7);

                        try (ResultSet var12 = var72.executeQuery()) {
                           while (var12.next()) {
                              var66.put(var12.getString(-65304409 + 65304410), var12.getString(-1311566330 ^ -1311566332));
                           }
                        }
                     }
                  }

                  try (ResultSet var73 = var3.getColumns(null, var6, var7, _str_4e672a(30, -1698975574))) {
                     while (var73.next()) {
                        int var80 = var73.getInt(_str_4e672a(41, 1188672476));
                        String var13 = Objects.toString(var73.getString(_str_4e672a(42, -450702524)), "").toUpperCase(Locale.ROOT);
                        if (var13.contains(_str_4e672a(43, -2090161281)) || var13.contains(_str_4e672a(44, 565473763))) {
                           var80 = -252724088 ^ -252724388;
                        } else if (var13.startsWith(_str_4e672a(45, -537140944)) || var13.startsWith(_str_4e672a(46, 2110568970))) {
                           var80 = -164184183 + 164184180;
                        } else if (var13.startsWith(_str_4e672a(47, 471121939))) {
                           var80 = 1054571844 ^ -1054571846;
                        } else if (var13.contains(_str_4e672a(48, -1168207721)) || var13.equals(_str_4e672a(49, 1487249633))) {
                           var80 = -126796287 + 126798292;
                        }

                        var8.add(
                           new SqlMigration.Column(
                              var73.getString(_str_4e672a(38, 1812483251)),
                              var80,
                              var73.getInt(_str_4e672a(50, -152113234)),
                              var73.getInt(_str_4e672a(51, -1791549210)),
                              ((var73.getInt(_str_4e672a(52, 864036517)) != 0 ? -1893092025 ^ -1893092026 : -158226623 + 158226623) != 0),
                              _str_4e672a(53, -783841594).equalsIgnoreCase(var73.getString(_str_4e672a(54, 1334426155))),
                              var73.getString(_str_4e672a(55, -305070287)),
                              (String)var66.get(var73.getString(_str_4e672a(38, 1812483251)))
                           )
                        );
                     }
                  }

                  LinkedHashMap var74 = new LinkedHashMap();
                  HashMap var81 = new HashMap();

                  try (ResultSet var85 = var3.getIndexInfo(null, var6, var7, ((-50284816 + 50284816) != 0), ((-507864583 ^ -507864583) != 0))) {
                     while (var85.next()) {
                        String var14 = var85.getString(_str_4e672a(56, -1944416806));
                        String var15 = var85.getString(_str_4e672a(38, 1812483251));
                        if (var14 != null && var15 != null) {
                           ((TreeMap)var74.computeIfAbsent(var14, _jvm_bridge_77())).put(var85.getShort(_str_4e672a(57, 711041658)), var15);
                           var81.put(
                              var14,
                              Boolean.valueOf(
                                 ((!var85.getBoolean(_str_4e672a(58, -928281699))
                                    ? -163103276 + 163103277
                                    : (231133276 ^ -231133276) + ((231133276 & -231133276) << 1)) != 0)
                              )
                           );
                        }
                     }
                  }

                  ArrayList var86 = new ArrayList();

                  for (Entry var93 : var74.entrySet()) {
                     List var16 = List.copyOf(((TreeMap)var93.getValue()).values());
                     boolean var17 = (Boolean)var81.get(var93.getKey());
                     if (!var17 || !var16.equals(var9)) {
                        var86.add(new SqlMigration.Index((String)var93.getKey(), var16, var17));
                     }
                  }

                  var4.add(new SqlMigration.Table(var6, var7, var8, var9, var86));
               }
            }
         }

         for (SqlMigration.Table var59 : var4) {
            ArrayList var60 = new ArrayList();
            int var62 = -1579429654 ^ -1579429654;
            HashSet var64 = new HashSet(_jvm_bridge_78(var59));

            for (SqlMigration.Index var75 : _jvm_bridge_79(var59)) {
               var64.addAll(_jvm_bridge_80(var75));
            }

            for (SqlMigration.Column var76 : _jvm_bridge_81(var59)) {
               int var82 = _jvm_bridge_82(var76)
                     && _jvm_bridge_83(var59).size() == (1605088273 ^ 1605088272)
                     && _jvm_bridge_84(var59).contains(_jvm_bridge_85(var76))
                  ? -234251049 + 234251050
                  : (13259450 ^ -13259450) + ((13259450 & -13259450) << 1);
               String var87 = _jvm_bridge_87(var76, var2, var64.contains(_jvm_bridge_86(var76)));
               if (var82 != 0) {
                  var87 = var2 ? _str_4e672a(59, 1727181672) : _str_4e672a(60, 87878396);
                  var62 = !var2 ? -742260097 ^ -742260098 : (121768870 ^ -121768870) + ((121768870 & -121768870) << 1);
               }

               String var90 = var82 != 0
                  ? ""
                  : _jvm_bridge_89(_jvm_bridge_88(var76), var2, (((167792160 ^ -167792160) + ((167792160 & -167792160) << 1)) != 0));
               String var94 = _jvm_bridge_90(var76) == null ? "" : _jvm_bridge_92(_jvm_bridge_91(var76), var2, ((-210662114 ^ -210662113) != 0));
               String var10001 = _jvm_bridge_94(_jvm_bridge_93(var76));
               String var25 = _jvm_bridge_95(var76) ? "" : _str_4e672a(61, -1560024041);
               String var23 = var10001;
               var60.add(var23 + _str_4e672a(62, 1096043716) + var87 + var25 + var90 + var94);
            }

            if (var62 == 0 && !_jvm_bridge_96(var59).isEmpty()) {
               String var102 = String.join(_str_4e672a(63, -6427842), _jvm_bridge_97(var59).stream().map(_jvm_bridge_98()).toList());
               var60.add(_str_4e672a(64, -1645906079) + var102 + _str_4e672a(65, 1009748193));
            }

            try (Statement var69 = var1.createStatement()) {
               String var120 = _jvm_bridge_100(_jvm_bridge_99(var59));
               String var24 = String.join(_str_4e672a(63, -6427842), var60);
               String var103 = var120;
               var69.execute(_str_4e672a(3, -895670026) + var103 + _str_4e672a(66, -629732976) + var24 + _str_4e672a(65, 1009748193));
               var103 = _jvm_bridge_102(_jvm_bridge_101(var59));

               try (ResultSet var77 = var69.executeQuery(_str_4e672a(67, 2025882286) + var103)) {
                  if (var77.next() && var77.getLong((183587434 ^ -183587433) + ((183587434 & -183587433) << 1)) != 0L) {
                     var103 = _jvm_bridge_103(var59);
                     throw new SQLException(_str_4e672a(68, 377995514) + var103 + _str_4e672a(69, -1261895708));
                  }
               }
            }

            for (SqlMigration.Index var78 : _jvm_bridge_104(var59)) {
               String var10000 = _jvm_bridge_105(var59);
               String var112 = _jvm_bridge_106(var78);
               String var105 = var10000;
               var105 = _jvm_bridge_107((var105 + _str_4e672a(7, 1136630032) + var112).getBytes(StandardCharsets.UTF_8))
                  .substring((186284810 ^ -186284810) + ((186284810 & -186284810) << 1), (79685986 ^ -79685962) + ((79685986 & -79685962) << 1));
               String var83 = _str_4e672a(70, 1393620307) + var105;
               var10000 = _jvm_bridge_108(var78) ? _str_4e672a(71, -245716389) : "";
               String var121 = _jvm_bridge_109(var83);
               String var10002 = _jvm_bridge_111(_jvm_bridge_110(var59));
               String var26 = String.join(_str_4e672a(63, -6427842), _jvm_bridge_112(var78).stream().map(_jvm_bridge_113()).toList());
               String var116 = var10002;
               var112 = var121;
               var105 = var10000;
               String var88 = _str_4e672a(72, 1872881426)
                  + var105
                  + _str_4e672a(73, 233492256)
                  + var112
                  + _str_4e672a(74, -1405946671)
                  + var116
                  + _str_4e672a(66, -629732976)
                  + var26
                  + _str_4e672a(65, 1009748193);

               try (Statement var91 = var1.createStatement()) {
                  var91.execute(var88);
               } catch (SQLException var43) {
                  var10002 = _jvm_bridge_114(var59);
                  var116 = String.valueOf(_jvm_bridge_116(var78));
                  var112 = _jvm_bridge_115(var78);
                  var105 = var10002;
                  throw new SQLException(
                     _str_4e672a(75, 1249692539) + var105 + _str_4e672a(76, -398182892) + var112 + _str_4e672a(76, -398182892) + var116, var43
                  );
               }
            }
         }

         var1.setAutoCommit(((1582613324 ^ 1582613324) != 0));
         long var58 = 0L;

         for (SqlMigration.Table var63 : var4) {
            String var65 = String.join(_str_4e672a(63, -6427842), _jvm_bridge_117(var63).stream().map(_jvm_bridge_118()).toList());
            String var115 = _jvm_bridge_120(_jvm_bridge_119(var63));
            String var71 = _str_4e672a(77, -2037005120) + var65 + _str_4e672a(78, 618431673) + var115;
            String var118 = String.join(_str_4e672a(63, -6427842), Collections.nCopies(_jvm_bridge_123(var63).size(), _str_4e672a(79, -1020925016)));
            String var110 = _jvm_bridge_122(_jvm_bridge_121(var63));
            String var79 = _str_4e672a(10, 1041375594)
               + var110
               + _str_4e672a(66, -629732976)
               + var65
               + _str_4e672a(80, 1634601042)
               + var118
               + _str_4e672a(65, 1009748193);
            long var84 = 0L;
            byte[] var92 = new byte[-91744169 + 91744201];

            try (
               Statement var95 = var0.createStatement();
               ResultSet var97 = var95.executeQuery(var71);
               PreparedStatement var98 = var1.prepareStatement(var79);
            ) {
               while (var97.next()) {
                  for (int var18 = -200849703 + 200849703; var18 < _jvm_bridge_124(var63).size(); var18++) {
                     SqlMigration.Column var19 = (SqlMigration.Column)_jvm_bridge_125(var63).get(var18);
                     Object var20 = _jvm_bridge_126(var97, var18 + -170676979 + 170676980, var19);
                     if (var20 == null) {
                        var98.setNull(var18 + (159564665 ^ -159564664) + ((159564665 & -159564664) << 1), _jvm_bridge_127(var19));
                     } else if (var20 instanceof byte[] var21) {
                        var98.setBytes(var18 + (-1063567165 ^ -1063567166), var21);
                     } else if (var20 instanceof Timestamp var22) {
                        var98.setString(var18 + (23745047 ^ -23745046) + ((23745047 & -23745046) << 1), var22.toString());
                     } else {
                        var98.setObject(var18 + (63427353 ^ -63427352) + ((63427353 & -63427352) << 1), var20);
                     }
                  }

                  var98.executeUpdate();
                  _jvm_bridge_130(var92, _jvm_bridge_129(var97, _jvm_bridge_128(var63)));
                  var84++;
               }
            }

            long var96 = 0L;
            byte[] var99 = new byte[(235823452 ^ -235823420) + ((235823452 & -235823420) << 1)];

            try (
               Statement var100 = var1.createStatement();
               ResultSet var101 = var100.executeQuery(var71);
            ) {
               while (var101.next()) {
                  _jvm_bridge_133(var99, _jvm_bridge_132(var101, _jvm_bridge_131(var63)));
                  var96++;
               }
            }

            if (var96 != var84 || !Arrays.equals(var92, var99)) {
               var110 = _jvm_bridge_134(var63);
               throw new SQLException(_str_4e672a(81, 532121257) + var110 + _str_4e672a(82, -1107277619));
            }

            var58 += var84;
         }

         return var58;
      }
   }

   private static String _native_api_43(SqlMigration.Column var0, boolean var1, boolean var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.lang.ThreadLocal$ThreadLocalMap.getEntry(ThreadLocal.java:504)
      //   at java.base/java.lang.ThreadLocal.get(ThreadLocal.java:187)
      //   at java.base/java.lang.ThreadLocal.get(ThreadLocal.java:172)
      //   at org.jetbrains.java.decompiler.main.DecompilerContext.getCurrentContext(DecompilerContext.java:67)
      //   at org.jetbrains.java.decompiler.main.DecompilerContext.getProperty(DecompilerContext.java:112)
      //   at org.jetbrains.java.decompiler.main.DecompilerContext.getOption(DecompilerContext.java:116)
      //   at org.jetbrains.java.decompiler.main.DecompilerContext.getNewLineSeparator(DecompilerContext.java:128)
      //   at org.jetbrains.java.decompiler.util.TextBuffer.<init>(TextBuffer.java:40)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.VarExprent.toJava(VarExprent.java:118)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1153)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:902)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:745)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.toJava(FunctionExprent.java:587)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:745)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:714)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.toJava(FunctionExprent.java:623)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.toJava(SwitchHeadExprent.java:95)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:128)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //
      // Bytecode:
      // 000: ldc_w 8567
      // 003: ldc_w 8568
      // 006: imul
      // 007: ldc_w 1
      // 00a: iand
      // 00b: ifeq 014
      // 00e: ldc_w -920266658
      // 011: goto 017
      // 014: ldc_w -691392259
      // 017: lookupswitch 25 2 -920266658 27 -691392259 29
      // 030: aconst_null
      // 031: athrow
      // 032: aconst_null
      // 033: athrow
      // 034: aload 0
      // 035: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_135 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 038: lookupswitch 1838 23 -15 1458 -9 1458 -7 196 -6 230 -5 366 -4 1002 -3 582 -2 582 1 1458 2 430 3 430 4 262 5 230 6 398 7 398 8 398 12 1458 16 196 91 1218 92 1250 93 1354 2004 1002 2014 1354
      // 0fc: ldc_w 83
      // 0ff: ldc_w 1539812377
      // 102: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 105: ldc_w -184796682
      // 108: lookupswitch 20 1 -184796682 1839
      // 11c: aconst_null
      // 11d: athrow
      // 11e: ldc_w 84
      // 121: ldc_w -100086218
      // 124: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 127: ldc_w -1126813496
      // 12a: lookupswitch 18 1 -1126813496 1805
      // 13c: aconst_null
      // 13d: athrow
      // 13e: iload 1
      // 13f: ifeq 148
      // 142: ldc_w -893306285
      // 145: goto 14b
      // 148: ldc_w -1344878396
      // 14b: lookupswitch 25 2 -1344878396 59 -893306285 27
      // 164: aconst_null
      // 165: athrow
      // 166: ldc_w 85
      // 169: ldc_w -1739552864
      // 16c: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 16f: ldc_w 1779662813
      // 172: lookupswitch 18 1 1779662813 1733
      // 184: aconst_null
      // 185: athrow
      // 186: ldc_w 84
      // 189: ldc_w -100086218
      // 18c: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 18f: ldc_w 1325637380
      // 192: lookupswitch 18 1 1325637380 1701
      // 1a4: aconst_null
      // 1a5: athrow
      // 1a6: ldc_w 85
      // 1a9: ldc_w -1739552864
      // 1ac: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 1af: ldc_w -167375390
      // 1b2: lookupswitch 18 1 -167375390 1669
      // 1c4: aconst_null
      // 1c5: athrow
      // 1c6: ldc_w 86
      // 1c9: ldc_w 916066441
      // 1cc: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 1cf: ldc_w -575181711
      // 1d2: lookupswitch 18 1 -575181711 1637
      // 1e4: aconst_null
      // 1e5: athrow
      // 1e6: ldc_w 86123690
      // 1e9: ldc_w -86123689
      // 1ec: ixor
      // 1ed: ldc_w 86123690
      // 1f0: ldc_w -86123689
      // 1f3: iand
      // 1f4: ldc_w 1
      // 1f7: ishl
      // 1f8: iadd
      // 1f9: ldc_w 18091358
      // 1fc: ldc_w -18091293
      // 1ff: ixor
      // 200: ldc_w 18091358
      // 203: ldc_w -18091293
      // 206: iand
      // 207: ldc_w 1
      // 20a: ishl
      // 20b: iadd
      // 20c: aload 0
      // 20d: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_136 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 210: invokestatic java/lang/Math.min (II)I
      // 213: invokestatic java/lang/Math.max (II)I
      // 216: ldc_w -195782612
      // 219: ldc_w 195782612
      // 21c: iadd
      // 21d: ldc_w -214508109
      // 220: ldc_w 214508139
      // 223: iadd
      // 224: aload 0
      // 225: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_137 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 228: invokestatic java/lang/Math.min (II)I
      // 22b: invokestatic java/lang/Math.max (II)I
      // 22e: istore 4
      // 230: istore 3
      // 231: new java/lang/StringBuilder
      // 234: dup
      // 235: invokespecial java/lang/StringBuilder.<init> ()V
      // 238: ldc_w 87
      // 23b: ldc_w -723378225
      // 23e: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 241: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 244: iload 3
      // 245: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 248: ldc_w 63
      // 24b: ldc_w -6427842
      // 24e: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 251: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 254: iload 4
      // 256: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 259: ldc_w 65
      // 25c: ldc_w 1009748193
      // 25f: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 262: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 265: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 268: ldc_w -1421019186
      // 26b: lookupswitch 17 1 -1421019186 1484
      // 27c: aconst_null
      // 27d: athrow
      // 27e: iload 1
      // 27f: ifeq 288
      // 282: ldc_w 1779106377
      // 285: goto 28b
      // 288: ldc_w 1811082757
      // 28b: lookupswitch 25 2 1779106377 27 1811082757 191
      // 2a4: aconst_null
      // 2a5: athrow
      // 2a6: aload 0
      // 2a7: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_138 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 2aa: ifle 2b3
      // 2ad: ldc_w -130892699
      // 2b0: goto 2b6
      // 2b3: ldc_w 281872662
      // 2b6: lookupswitch 26 2 -130892699 28 281872662 148
      // 2d0: aconst_null
      // 2d1: athrow
      // 2d2: aload 0
      // 2d3: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_139 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 2d6: ldc_w -194346285
      // 2d9: ldc_w 194362668
      // 2dc: iadd
      // 2dd: if_icmpgt 2e6
      // 2e0: ldc_w 780592428
      // 2e3: goto 2e9
      // 2e6: ldc_w 1751119907
      // 2e9: lookupswitch 27 2 780592428 29 1751119907 97
      // 304: aconst_null
      // 305: athrow
      // 306: aload 0
      // 307: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_140 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 30a: istore 3
      // 30b: new java/lang/StringBuilder
      // 30e: dup
      // 30f: invokespecial java/lang/StringBuilder.<init> ()V
      // 312: ldc_w 88
      // 315: ldc_w 1932175022
      // 318: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 31b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 31e: iload 3
      // 31f: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 322: ldc_w 65
      // 325: ldc_w 1009748193
      // 328: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 32b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 32e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 331: ldc_w -1400303699
      // 334: lookupswitch 20 1 -1400303699 1283
      // 348: aconst_null
      // 349: athrow
      // 34a: iload 1
      // 34b: ifeq 354
      // 34e: ldc_w -176998947
      // 351: goto 357
      // 354: ldc_w 240396755
      // 357: lookupswitch 25 2 -176998947 27 240396755 99
      // 370: aconst_null
      // 371: athrow
      // 372: iload 2
      // 373: ifeq 37c
      // 376: ldc_w -235913065
      // 379: goto 37f
      // 37c: ldc_w -758340327
      // 37f: lookupswitch 25 2 -758340327 59 -235913065 27
      // 398: aconst_null
      // 399: athrow
      // 39a: ldc_w 89
      // 39d: ldc_w 292743957
      // 3a0: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 3a3: ldc_w 92026215
      // 3a6: lookupswitch 18 1 92026215 1169
      // 3b8: aconst_null
      // 3b9: athrow
      // 3ba: iload 1
      // 3bb: ifeq 3c4
      // 3be: ldc_w 178515848
      // 3c1: goto 3c7
      // 3c4: ldc_w -407944597
      // 3c7: lookupswitch 25 2 -407944597 59 178515848 27
      // 3e0: aconst_null
      // 3e1: athrow
      // 3e2: ldc_w 90
      // 3e5: ldc_w -1883467070
      // 3e8: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 3eb: ldc_w -845145579
      // 3ee: lookupswitch 18 1 -845145579 1097
      // 400: aconst_null
      // 401: athrow
      // 402: ldc_w 43
      // 405: ldc_w -2090161281
      // 408: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 40b: ldc_w 1933708971
      // 40e: lookupswitch 18 1 1933708971 1065
      // 420: aconst_null
      // 421: athrow
      // 422: iload 1
      // 423: ifeq 42c
      // 426: ldc_w 1487731763
      // 429: goto 42f
      // 42c: ldc_w -1845093285
      // 42f: lookupswitch 25 2 -1845093285 99 1487731763 27
      // 448: aconst_null
      // 449: athrow
      // 44a: iload 2
      // 44b: ifeq 454
      // 44e: ldc_w 356311870
      // 451: goto 457
      // 454: ldc_w -1883226582
      // 457: lookupswitch 25 2 -1883226582 59 356311870 27
      // 470: aconst_null
      // 471: athrow
      // 472: ldc_w 89
      // 475: ldc_w 292743957
      // 478: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 47b: ldc_w -1502537168
      // 47e: lookupswitch 18 1 -1502537168 953
      // 490: aconst_null
      // 491: athrow
      // 492: iload 1
      // 493: ifeq 49c
      // 496: ldc_w 1983806050
      // 499: goto 49f
      // 49c: ldc_w -593370266
      // 49f: lookupswitch 25 2 -593370266 59 1983806050 27
      // 4b8: aconst_null
      // 4b9: athrow
      // 4ba: ldc_w 90
      // 4bd: ldc_w -1883467070
      // 4c0: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 4c3: ldc_w -171886903
      // 4c6: lookupswitch 18 1 -171886903 881
      // 4d8: aconst_null
      // 4d9: athrow
      // 4da: ldc_w 43
      // 4dd: ldc_w -2090161281
      // 4e0: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 4e3: ldc_w -1844449815
      // 4e6: lookupswitch 18 1 -1844449815 849
      // 4f8: aconst_null
      // 4f9: athrow
      // 4fa: ldc_w 91
      // 4fd: ldc_w 763584156
      // 500: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 503: ldc_w -1042137435
      // 506: lookupswitch 18 1 -1042137435 817
      // 518: aconst_null
      // 519: athrow
      // 51a: iload 1
      // 51b: ifeq 524
      // 51e: ldc_w 952986452
      // 521: goto 527
      // 524: ldc_w -1421004114
      // 527: lookupswitch 25 2 -1421004114 59 952986452 27
      // 540: aconst_null
      // 541: athrow
      // 542: ldc_w 92
      // 545: ldc_w -875200955
      // 548: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 54b: ldc_w -1161917308
      // 54e: lookupswitch 18 1 -1161917308 745
      // 560: aconst_null
      // 561: athrow
      // 562: ldc_w 93
      // 565: ldc_w 1780298793
      // 568: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 56b: ldc_w -1368149763
      // 56e: lookupswitch 18 1 -1368149763 713
      // 580: aconst_null
      // 581: athrow
      // 582: iload 1
      // 583: ifeq 58c
      // 586: ldc_w -1425620557
      // 589: goto 58f
      // 58c: ldc_w -91217798
      // 58f: lookupswitch 25 2 -1425620557 27 -91217798 59
      // 5a8: aconst_null
      // 5a9: athrow
      // 5aa: ldc_w 94
      // 5ad: ldc_w 140893657
      // 5b0: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 5b3: ldc_w -3337764
      // 5b6: lookupswitch 18 1 -3337764 641
      // 5c8: aconst_null
      // 5c9: athrow
      // 5ca: ldc_w 95
      // 5cd: ldc_w -1498542780
      // 5d0: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 5d3: ldc_w -1915080819
      // 5d6: lookupswitch 18 1 -1915080819 609
      // 5e8: aconst_null
      // 5e9: athrow
      // 5ea: iload 1
      // 5eb: ifeq 5f4
      // 5ee: ldc_w -104414175
      // 5f1: goto 5f7
      // 5f4: ldc_w -1111451318
      // 5f7: lookupswitch 25 2 -1111451318 191 -104414175 27
      // 610: aconst_null
      // 611: athrow
      // 612: aload 0
      // 613: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_141 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 616: ifle 61f
      // 619: ldc_w -1778014043
      // 61c: goto 622
      // 61f: ldc_w -1926928247
      // 622: lookupswitch 26 2 -1926928247 148 -1778014043 28
      // 63c: aconst_null
      // 63d: athrow
      // 63e: aload 0
      // 63f: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_142 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 642: ldc_w -9668288
      // 645: ldc_w 9684671
      // 648: iadd
      // 649: if_icmpgt 652
      // 64c: ldc_w 2068055270
      // 64f: goto 655
      // 652: ldc_w 986751220
      // 655: lookupswitch 27 2 986751220 97 2068055270 29
      // 670: aconst_null
      // 671: athrow
      // 672: aload 0
      // 673: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_143 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 676: istore 3
      // 677: new java/lang/StringBuilder
      // 67a: dup
      // 67b: invokespecial java/lang/StringBuilder.<init> ()V
      // 67e: ldc_w 96
      // 681: ldc_w 1157045416
      // 684: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 687: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 68a: iload 3
      // 68b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 68e: ldc_w 65
      // 691: ldc_w 1009748193
      // 694: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 697: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 69a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 69d: ldc_w 1050523972
      // 6a0: lookupswitch 20 1 1050523972 407
      // 6b4: aconst_null
      // 6b5: athrow
      // 6b6: iload 2
      // 6b7: ifeq 6c0
      // 6ba: ldc_w -27710834
      // 6bd: goto 6c3
      // 6c0: ldc_w 1391638362
      // 6c3: lookupswitch 25 2 -27710834 27 1391638362 59
      // 6dc: aconst_null
      // 6dd: athrow
      // 6de: ldc_w 97
      // 6e1: ldc_w -482382710
      // 6e4: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 6e7: ldc_w -1092592996
      // 6ea: lookupswitch 18 1 -1092592996 333
      // 6fc: aconst_null
      // 6fd: athrow
      // 6fe: iload 1
      // 6ff: ifeq 708
      // 702: ldc_w -1446427018
      // 705: goto 70b
      // 708: ldc_w 179223817
      // 70b: lookupswitch 25 2 -1446427018 27 179223817 59
      // 724: aconst_null
      // 725: athrow
      // 726: ldc_w 98
      // 729: ldc_w -2130144181
      // 72c: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 72f: ldc_w 1608014843
      // 732: lookupswitch 18 1 1608014843 261
      // 744: aconst_null
      // 745: athrow
      // 746: ldc_w 49
      // 749: ldc_w 1487249633
      // 74c: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 74f: ldc_w 47675567
      // 752: lookupswitch 18 1 47675567 229
      // 764: aconst_null
      // 765: athrow
      // 766: iload 2
      // 767: ifeq 770
      // 76a: ldc_w 897705341
      // 76d: goto 773
      // 770: ldc_w -2005189135
      // 773: lookupswitch 25 2 -2005189135 115 897705341 27
      // 78c: aconst_null
      // 78d: athrow
      // 78e: ldc_w -685758608
      // 791: ldc_w -685758607
      // 794: ixor
      // 795: ldc_w 1889055177
      // 798: ldc_w 1889055094
      // 79b: ixor
      // 79c: aload 0
      // 79d: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._jvm_bridge_144 (Lt/me/bruhstudio/bruhfuncharges/storage/SqlMigration$Column;)I
      // 7a0: invokestatic java/lang/Math.min (II)I
      // 7a3: invokestatic java/lang/Math.max (II)I
      // 7a6: istore 3
      // 7a7: new java/lang/StringBuilder
      // 7aa: dup
      // 7ab: invokespecial java/lang/StringBuilder.<init> ()V
      // 7ae: ldc_w 96
      // 7b1: ldc_w 1157045416
      // 7b4: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 7b7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7ba: iload 3
      // 7bb: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 7be: ldc_w 65
      // 7c1: ldc_w 1009748193
      // 7c4: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 7c7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7ca: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 7cd: ldc_w -47674870
      // 7d0: lookupswitch 20 1 -47674870 103
      // 7e4: aconst_null
      // 7e5: athrow
      // 7e6: iload 1
      // 7e7: ifeq 7f0
      // 7ea: ldc_w 2072738407
      // 7ed: goto 7f3
      // 7f0: ldc_w -1804794269
      // 7f3: lookupswitch 25 2 -1804794269 59 2072738407 27
      // 80c: aconst_null
      // 80d: athrow
      // 80e: ldc_w 98
      // 811: ldc_w -2130144181
      // 814: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 817: ldc_w 1363777314
      // 81a: lookupswitch 18 1 1363777314 29
      // 82c: aconst_null
      // 82d: athrow
      // 82e: ldc_w 49
      // 831: ldc_w 1487249633
      // 834: invokestatic t/me/bruhstudio/bruhfuncharges/storage/SqlMigration._str_4e672a (II)Ljava/lang/String;
      // 837: areturn
   }

   private static String _native_api_44(String var0, boolean var1, boolean var2) {
      switch ((4548 * 4549 & 1) != 0 ? 50690817 : 1791376584) {
         case 50690817:
            throw null;
         case 1791376584:
            switch (var0 != null ? -1709361494 : -2023074344) {
               case -1709361494:
                  switch (var0.isBlank() ? -937859057 : -1238800190) {
                     case -1238800190:
                        String var3 = var0.trim();

                        while (true) {
                           switch (var3.startsWith(_str_4e672a(66, -629732976)) ? 1175579382 : 597152901) {
                              case 1175579382:
                                 switch (var3.endsWith(_str_4e672a(65, 1009748193)) ? -911230046 : 2114018454) {
                                    case -911230046:
                                       var3 = var3.substring(
                                             (105432152 ^ -105432151) + ((105432152 & -105432151) << 1), var3.length() - (-215378175 + 215378176)
                                          )
                                          .trim();
                                       switch (-1957170108) {
                                          case -1957170108:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 2114018454:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 597152901:
                                 boolean var4 = var3.matches(_str_4e672a(99, 1062211710));
                                 switch (var2 ? 1586607951 : 1795170046) {
                                    case 1586607951:
                                       switch (!var4 ? 1427193350 : -39485009) {
                                          case -39485009:
                                             return switch (var1 ? -746094668 : 643357551) {
                                                case -746094668 -> {
                                                   yield _str_4e672a(101, 2077795718) + var3;
                                                   switch (1410953487) {
                                                      case 1410953487:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                case 643357551 -> "";
                                                default -> throw null;
                                             };
                                          case 1427193350:
                                             throw new SQLException(_str_4e672a(100, -577676475));
                                          default:
                                             throw null;
                                       }
                                    case 1795170046:
                                       switch (var4 ? 2105285614 : -1313993115) {
                                          case -1313993115:
                                             switch (var3.matches(_str_4e672a(104, 1454538428)) ? 28596573 : -1908136671) {
                                                case -1908136671:
                                                   switch (!var3.matches(_str_4e672a(105, -184791274)) ? -1845201737 : 465007868) {
                                                      case -1845201737:
                                                         switch (var3.matches(_str_4e672a(106, -1832686724)) ? 1852022786 : 936856695) {
                                                            case 936856695:
                                                               switch (var3.matches(_str_4e672a(107, 823468127)) ? 806245179 : -886437939) {
                                                                  case -886437939:
                                                                     switch (var3.matches(_str_4e672a(108, -1352868723)) ? 493815596 : 508444859) {
                                                                        case 493815596:
                                                                           String var8 = var3.substring(
                                                                                 1360585069 ^ 1360585068, var3.length() - (1687668550 ^ 1687668551)
                                                                              )
                                                                              .replace(_str_4e672a(109, 1302755448), _str_4e672a(110, -336747822))
                                                                              .replace(_str_4e672a(19, -1373233520), _str_4e672a(20, 1282390206));
                                                                           return _str_4e672a(111, -1976082633) + var8 + _str_4e672a(19, -1373233520);
                                                                        case 508444859:
                                                                           switch (var3.matches(_str_4e672a(112, 679385288)) ? 1085322349 : 1189666077) {
                                                                              case 1085322349:
                                                                                 String var7 = switch (var1 ? 1895203715 : -2060804237) {
                                                                                    case -2060804237 -> var3;
                                                                                    case 1895203715 -> {
                                                                                       yield _str_4e672a(66, -629732976) + var3 + _str_4e672a(65, 1009748193);
                                                                                       switch (270973429) {
                                                                                          case 270973429:
                                                                                          default:
                                                                                             throw null;
                                                                                       }
                                                                                    }
                                                                                    default -> throw null;
                                                                                 };
                                                                                 return _str_4e672a(103, -1200912576) + var7;
                                                                              case 1189666077:
                                                                                 throw new SQLException(_str_4e672a(113, -968336571));
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  case 806245179:
                                                                     return _str_4e672a(103, -1200912576) + var3;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1852022786:
                                                               break;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 465007868:
                                                         return _str_4e672a(103, -1200912576) + var3;
                                                      default:
                                                         throw null;
                                                   }
                                                case 28596573:
                                                   String var6 = switch (var1 ? 1539616413 : 1642854247) {
                                                      case 1539616413 -> {
                                                         yield _str_4e672a(66, -629732976) + var3 + _str_4e672a(65, 1009748193);
                                                         switch (-1089202918) {
                                                            case -1089202918:
                                                            default:
                                                               throw null;
                                                         }
                                                      }
                                                      case 1642854247 -> var3;
                                                      default -> throw null;
                                                   };
                                                   return _str_4e672a(103, -1200912576) + var6;
                                                default:
                                                   throw null;
                                             }
                                          case 2105285614:
                                             String var5 = switch (var1 ? -1628942069 : 870401052) {
                                                case -1628942069 -> {
                                                   yield var3;
                                                   switch (-367419603) {
                                                      case -367419603:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                case 870401052 -> _str_4e672a(102, 438424127);
                                                default -> throw null;
                                             };
                                             return _str_4e672a(103, -1200912576) + var5;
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
                     case -937859057:
                        break;
                     default:
                        throw null;
                  }
               case -2023074344:
                  return "";
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Object _native_api_45(ResultSet var0, int var1, SqlMigration.Column var2) {
      if ((9786 * 9787 & 1) != 0) {
         throw null;
      } else if (var0.getObject(var1) == null) {
         return null;
      } else {
         return switch (_jvm_bridge_145(var2)) {
            case -16, -1, 2005, 2011 -> {
               String var11 = var0.getString(var1);
               yield var11;
            }
            case -7, 16 -> {
               Boolean var10 = var0.getBoolean(var1);
               yield var10;
            }
            case -4, -3, -2, 2004 -> {
               byte[] var9 = var0.getBytes(var1);
               yield var9;
            }
            case 6, 7, 8 -> {
               Double var8 = var0.getDouble(var1);
               yield var8;
            }
            case 93, 2014 -> {
               Timestamp var7;
               try {
                  var7 = Timestamp.valueOf(var0.getString(var1).replace((char)(659782363 ^ 659782287), (char)(-6658295 + 6658327)));
               } catch (IllegalArgumentException var5) {
                  var7 = var0.getTimestamp(var1);
                  yield var7;
               }

               yield var7;
            }
            default -> {
               Object var3 = var0.getObject(var1);
               yield var3;
            }
         };
      }
   }

   private static byte[] _native_api_46(ResultSet var0, List<SqlMigration.Column> var1) {
      if ((3320 * 3321 & 1) != 0) {
         throw null;
      } else {
         try {
            MessageDigest var2 = MessageDigest.getInstance(
               new String(
                  new char[]{
                     (char)('ꇇ' ^ 'ꆔ'),
                     (char)('\uec0e' ^ '\uec46'),
                     (char)(11896 ^ 11833),
                     (char)(25489 ^ 25532),
                     (char)(19001 ^ 18955),
                     (char)(22341 ^ 22384),
                     (char)(20127 ^ 20137)
                  }
               )
            );

            for (int var3 = 572607820 ^ 572607820; var3 < var1.size(); var3++) {
               SqlMigration.Column var4 = (SqlMigration.Column)var1.get(var3);
               Object var5 = _jvm_bridge_146(var0, var3 + (170525938 ^ -170525937) + ((170525938 & -170525937) << 1), var4);
               if (var5 == null) {
                  var2.update((byte)((161579405 ^ -161579405) + ((161579405 & -161579405) << 1)));
               } else {
                  var2.update((byte)(-1393699891 ^ -1393699892));
                  byte[] var6;
                  if (var5 instanceof byte[] var7) {
                     var6 = var7;
                  } else if (!(var5 instanceof Number)
                     || _jvm_bridge_147(var4) != (1182779981 ^ 1182779979)
                        && _jvm_bridge_148(var4) != -262974821 + 262974829
                        && _jvm_bridge_149(var4) != -84790938 + 84790945) {
                     if (var5 instanceof Number) {
                        var6 = var0.getBigDecimal(var3 + -205023085 + 205023086).stripTrailingZeros().toPlainString().getBytes(StandardCharsets.UTF_8);
                     } else {
                        var6 = var5.toString().getBytes(StandardCharsets.UTF_8);
                     }
                  } else {
                     var6 = ByteBuffer.allocate(-127503280 + 127503288).putLong(Double.doubleToLongBits(var0.getDouble(var3 + -180346254 + 180346255))).array();
                  }

                  var2.update(ByteBuffer.allocate(702224233 ^ 702224237).putInt(var6.length).array());
                  var2.update(var6);
               }
            }

            return var2.digest();
         } catch (NoSuchAlgorithmException var8) {
            throw new AssertionError(var8);
         }
      }
   }

   private static void _native_api_47(byte[] var0, byte[] var1) {
      switch ((7441 * 7442 & 1) != 0 ? 952086977 : 1307491490) {
         case 952086977:
            throw null;
         case 1307491490:
            int var2 = (202156037 ^ -202156037) + ((202156037 & -202156037) << 1);
            int var3 = (249557378 ^ -249557378) + ((249557378 & -249557378) << 1);

            while (true) {
               switch (var3 < var0.length ? 1585222472 : 86552115) {
                  case 86552115:
                     return;
                  case 1585222472:
                     int var4 = (var0[var3] & (-1945825620 ^ -1945825709)) + (var1[var3] & (156371188 ^ -156370933) + ((156371188 & -156370933) << 1)) + var2;
                     var0[var3] = (byte)var4;
                     var2 = var4 >>> (432903383 ^ 432903391);
                     var3++;
                     switch (-2014294354) {
                        case -2014294354:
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

   private static String _native_api_48(SqlMigration.Column var0) {
      switch ((5038 * 5039 & 1) != 0 ? -452504384 : -883507162) {
         case -883507162:
            return _jvm_bridge_151(_jvm_bridge_150(var0));
         case -452504384:
            throw null;
         default:
            throw null;
      }
   }

   private static TreeMap _native_api_49(String var0) {
      switch ((736 * 737 & 1) != 0 ? -1374643206 : -421301632) {
         case -1374643206:
            throw null;
         case -421301632:
            return new TreeMap();
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_50() {
      return var0 -> _native_api_49(var0);
   }

   private static Function _jvm_bridge_51() {
      return SqlMigration::quote;
   }

   private static Function _jvm_bridge_52() {
      return SqlMigration::quote;
   }

   private static Function _jvm_bridge_53() {
      return var0 -> _native_api_48(var0);
   }

   private static void _jvm_bridge_54(File var0, File var1, String var2, String var3) {
      registerH2(var0, var1, var2, var3);
   }

   private static Map _jvm_bridge_55() {
      return _f_cc6435();
   }

   private static Path _jvm_bridge_56(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static Map _jvm_bridge_57() {
      return _f_eae059();
   }

   private static File _jvm_bridge_58(SqlMigration.H2Source var0) {
      return var0.file();
   }

   private static boolean _jvm_bridge_59(SqlSettings var0) {
      return var0.mysql();
   }

   private static boolean _jvm_bridge_60(SqlSettings var0) {
      return var0.mysql();
   }

   private static Object _jvm_bridge_61() {
      return _f_813fa8();
   }

   private static SqlDialect _jvm_bridge_62(SqlSettings var0, File var1) {
      return SqlStorage.dialect(var0, var1);
   }

   private static Connection _jvm_bridge_63(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static String _jvm_bridge_64(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_65(byte[] var0) {
      return hex(var0);
   }

   private static String _jvm_bridge_66(byte[] var0) {
      return hex(var0);
   }

   private static boolean _jvm_bridge_67(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static Path _jvm_bridge_68(SqlSettings var0) {
      return var0.root();
   }

   private static Connection _jvm_bridge_69(String var0, String var1) {
      return driver(var0, var1);
   }

   private static String _jvm_bridge_70(byte[] var0) {
      return hex(var0);
   }

   private static String _jvm_bridge_71(SqlMigration.H2Source var0) {
      return var0.username();
   }

   private static String _jvm_bridge_72(SqlMigration.H2Source var0) {
      return var0.password();
   }

   private static Connection _jvm_bridge_73(String var0, String var1, Properties var2) {
      return driver(var0, var1, var2);
   }

   private static boolean _jvm_bridge_74(SqlSettings var0) {
      return var0.mysql();
   }

   private static long _jvm_bridge_75(Connection var0, Connection var1, boolean var2) {
      return copyTables(var0, var1, var2);
   }

   private static Connection _jvm_bridge_76(String var0, String var1, Properties var2) {
      return driver(var0, var1, var2);
   }

   private static Function _jvm_bridge_77() {
      return _lambda_bridge_17();
   }

   private static List _jvm_bridge_78(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_79(SqlMigration.Table var0) {
      return var0.indexes();
   }

   private static List _jvm_bridge_80(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_81(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static boolean _jvm_bridge_82(SqlMigration.Column var0) {
      return var0.generated();
   }

   private static List _jvm_bridge_83(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_84(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_85(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_86(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_87(SqlMigration.Column var0, boolean var1, boolean var2) {
      return type(var0, var1, var2);
   }

   private static String _jvm_bridge_88(SqlMigration.Column var0) {
      return var0.defaultValue();
   }

   private static String _jvm_bridge_89(String var0, boolean var1, boolean var2) {
      return portableDefault(var0, var1, var2);
   }

   private static String _jvm_bridge_90(SqlMigration.Column var0) {
      return var0.onUpdate();
   }

   private static String _jvm_bridge_91(SqlMigration.Column var0) {
      return var0.onUpdate();
   }

   private static String _jvm_bridge_92(String var0, boolean var1, boolean var2) {
      return portableDefault(var0, var1, var2);
   }

   private static String _jvm_bridge_93(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_94(String var0) {
      return quote(var0);
   }

   private static boolean _jvm_bridge_95(SqlMigration.Column var0) {
      return var0.nullable();
   }

   private static List _jvm_bridge_96(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_97(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static Function _jvm_bridge_98() {
      return _lambda_bridge_18();
   }

   private static String _jvm_bridge_99(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_100(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_101(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_102(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_103(SqlMigration.Table var0) {
      return var0.name();
   }

   private static List _jvm_bridge_104(SqlMigration.Table var0) {
      return var0.indexes();
   }

   private static String _jvm_bridge_105(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_106(SqlMigration.Index var0) {
      return var0.name();
   }

   private static String _jvm_bridge_107(byte[] var0) {
      return hex(var0);
   }

   private static boolean _jvm_bridge_108(SqlMigration.Index var0) {
      return var0.unique();
   }

   private static String _jvm_bridge_109(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_110(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_111(String var0) {
      return quote(var0);
   }

   private static List _jvm_bridge_112(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static Function _jvm_bridge_113() {
      return _lambda_bridge_19();
   }

   private static String _jvm_bridge_114(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_115(SqlMigration.Index var0) {
      return var0.name();
   }

   private static List _jvm_bridge_116(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_117(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static Function _jvm_bridge_118() {
      return _lambda_bridge_20();
   }

   private static String _jvm_bridge_119(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_120(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_121(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_122(String var0) {
      return quote(var0);
   }

   private static List _jvm_bridge_123(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_124(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_125(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static Object _jvm_bridge_126(ResultSet var0, int var1, SqlMigration.Column var2) {
      return value(var0, var1, var2);
   }

   private static int _jvm_bridge_127(SqlMigration.Column var0) {
      return var0.type();
   }

   private static List _jvm_bridge_128(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static byte[] _jvm_bridge_129(ResultSet var0, List var1) {
      return rowHash(var0, var1);
   }

   private static void _jvm_bridge_130(byte[] var0, byte[] var1) {
      accumulate(var0, var1);
   }

   private static List _jvm_bridge_131(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static byte[] _jvm_bridge_132(ResultSet var0, List var1) {
      return rowHash(var0, var1);
   }

   private static void _jvm_bridge_133(byte[] var0, byte[] var1) {
      accumulate(var0, var1);
   }

   private static String _jvm_bridge_134(SqlMigration.Table var0) {
      return var0.name();
   }

   private static int _jvm_bridge_135(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_136(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_137(SqlMigration.Column var0) {
      return var0.scale();
   }

   private static int _jvm_bridge_138(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_139(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_140(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_141(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_142(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_143(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_144(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_145(SqlMigration.Column var0) {
      return var0.type();
   }

   private static Object _jvm_bridge_146(ResultSet var0, int var1, SqlMigration.Column var2) {
      return value(var0, var1, var2);
   }

   private static int _jvm_bridge_147(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_148(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_149(SqlMigration.Column var0) {
      return var0.type();
   }

   private static String _jvm_bridge_150(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_151(String var0) {
      return quote(var0);
   }

   private static record Column(String name, int type, int size, int scale, boolean nullable, boolean generated, String defaultValue, String onUpdate) {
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
      private static String[] _c_1a1ee9;
      private static byte[][] _b_79e415;

      @Override
      public final String toString() {
         return this._native_api_16();
      }

      @Override
      public final int hashCode() {
         return this._native_api_17();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_18(var1);
      }

      public String name() {
         return this._native_api_19();
      }

      public int type() {
         return this._native_api_20();
      }

      public int size() {
         return this._native_api_21();
      }

      public int scale() {
         return this._native_api_22();
      }

      public boolean nullable() {
         return this._native_api_23();
      }

      public boolean generated() {
         return this._native_api_24();
      }

      public String defaultValue() {
         return this._native_api_25();
      }

      public String onUpdate() {
         return this._native_api_26();
      }

      private static void _sec_44425a() {
      }

      static {
         _native_clinit_27();
      }

      private static String _str_4d4a33(int var0, int var1) {
         String var2 = _c_1a1ee9[var0];
         switch (var2 != null ? -1782266191 : 676106728) {
            case -1782266191:
               return var2;
            case 676106728:
               byte[] var3 = _b_79e415[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -7,
                  -75,
                  -118,
                  -13,
                  37,
                  -103,
                  120,
                  35,
                  70,
                  114,
                  -62,
                  79,
                  -82,
                  96,
                  31,
                  14,
                  92,
                  -76,
                  3,
                  15,
                  95,
                  -34,
                  114,
                  67,
                  -73,
                  -62,
                  -126,
                  -4,
                  5,
                  55,
                  116,
                  57
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -633889756 : -592161811) {
                     case -633889756:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-531001241) {
                           case -531001241:
                              continue;
                           default:
                              throw null;
                        }
                     case -592161811:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_1a1ee9[var0] = var7;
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
         _b_79e415[0] = new byte[]{-103, -77, -118, -48, 6, -118, 115, 12, 105, 47, -49, 109, -108, 119};
         _b_79e415[1] = new byte[]{12, -96, -84, 66, -56, -120, 10, -110, -77, 114, -11, -16, 71, 125, 57, -81, -25, -90, 48, -66, -88, -33, 82, -2};
         _b_79e415[2] = new byte[]{-65, 67, -16, -4, 32, 125, 20, 46, 93};
         _b_79e415[3] = new byte[]{45, 23, 47, 10, -66, 54, -34};
         _b_79e415[4] = new byte[]{106, -71, 85, -84, -94};
         _b_79e415[5] = new byte[]{-51, -17, -118, -54, 17, -62};
      }

      private String _native_api_16() {
         switch ((8312 * 8313 & 1) != 0 ? 470683856 : -198150708) {
            case -198150708:
               return _jvm_bridge_28(this);
            case 470683856:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_17() {
         switch ((4538 * 4539 & 1) != 0 ? -670328732 : 283031986) {
            case -670328732:
               throw null;
            case 283031986:
               return _jvm_bridge_29(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_18(Object var1) {
         switch ((6176 * 6177 & 1) != 0 ? -832557655 : -247024315) {
            case -832557655:
               throw null;
            case -247024315:
               return _jvm_bridge_30(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_19() {
         switch ((2810 * 2811 & 1) != 0 ? 1784700650 : -589596328) {
            case -589596328:
               return this.name;
            case 1784700650:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_20() {
         switch ((5839 * 5840 & 1) != 0 ? -799546154 : 167409345) {
            case -799546154:
               throw null;
            case 167409345:
               return this.type;
            default:
               throw null;
         }
      }

      private int _native_api_21() {
         switch ((1687 * 1688 & 1) != 0 ? -626277352 : 1816605658) {
            case -626277352:
               throw null;
            case 1816605658:
               return this.size;
            default:
               throw null;
         }
      }

      private int _native_api_22() {
         switch ((1805 * 1806 & 1) != 0 ? -612347721 : 1341134650) {
            case -612347721:
               throw null;
            case 1341134650:
               return this.scale;
            default:
               throw null;
         }
      }

      private boolean _native_api_23() {
         switch ((6952 * 6953 & 1) != 0 ? -954221093 : 652770724) {
            case -954221093:
               throw null;
            case 652770724:
               return this.nullable;
            default:
               throw null;
         }
      }

      private boolean _native_api_24() {
         switch ((9767 * 9768 & 1) != 0 ? 1015816678 : -1459927074) {
            case -1459927074:
               return this.generated;
            case 1015816678:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_25() {
         switch ((3171 * 3172 & 1) != 0 ? -966620019 : 2004672061) {
            case -966620019:
               throw null;
            case 2004672061:
               return this.defaultValue;
            default:
               throw null;
         }
      }

      private String _native_api_26() {
         switch ((7162 * 7163 & 1) != 0 ? 101041552 : -708683372) {
            case -708683372:
               return this.onUpdate;
            case 101041552:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_27() {
         _c_1a1ee9 = new String[6];
         _b_79e415 = new byte[6][];
         _str_chunk_0();
         _sec_44425a();
      }

      private static String _jvm_bridge_28(SqlMigration.Column var0) {
         return ("SqlMigration.Column[name=" + (var0).name() + ", type=" + (var0).type() + ", size=" + (var0).size() + ", scale=" + (var0).scale() + ", nullable=" + (var0).nullable() + ", generated=" + (var0).generated() + ", defaultValue=" + (var0).defaultValue() + ", onUpdate=" + (var0).onUpdate() + "]");
      }

      private static int _jvm_bridge_29(SqlMigration.Column var0) {
         return java.util.Objects.hash((var0).name(), (var0).type(), (var0).size(), (var0).scale(), (var0).nullable(), (var0).generated(), (var0).defaultValue(), (var0).onUpdate());
      }

      private static boolean _jvm_bridge_30(SqlMigration.Column var0, Object var1) {
         return ((var1) instanceof SqlMigration.Column _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).type(), _o.type()) && java.util.Objects.equals((var0).size(), _o.size()) && java.util.Objects.equals((var0).scale(), _o.scale()) && java.util.Objects.equals((var0).nullable(), _o.nullable()) && java.util.Objects.equals((var0).generated(), _o.generated()) && java.util.Objects.equals((var0).defaultValue(), _o.defaultValue()) && java.util.Objects.equals((var0).onUpdate(), _o.onUpdate()));
      }
   }

   private static record H2Source(File file, String username, String password) {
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
      private static String[] _c_3b07fc;
      private static byte[][] _b_44a5f8;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public File file() {
         return this._native_api_14();
      }

      public String username() {
         return this._native_api_15();
      }

      public String password() {
         return this._native_api_16();
      }

      private static void _sec_8d1dc7() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_b21235(int var0, int var1) {
         String var2 = _c_3b07fc[var0];
         switch (var2 != null ? 1088598748 : 332448676) {
            case 332448676:
               byte[] var3 = _b_44a5f8[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  62,
                  -120,
                  -105,
                  126,
                  76,
                  -76,
                  74,
                  -114,
                  -10,
                  15,
                  -38,
                  98,
                  -83,
                  -48,
                  -98,
                  -48,
                  15,
                  -120,
                  118,
                  -30,
                  -12,
                  -31,
                  69,
                  -10,
                  -21,
                  34,
                  109,
                  88,
                  122,
                  -61,
                  87,
                  83
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -2069188118 : -540603432) {
                     case -2069188118:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1001054166) {
                           case -1001054166:
                              continue;
                           default:
                              throw null;
                        }
                     case -540603432:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_3b07fc[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1088598748:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_44a5f8[0] = new byte[]{-105, -53, -29, 61, -90, -30, 53, -63, 16, 23, -93, 32, 94, -126};
         _b_44a5f8[1] = new byte[]{105, 99, -57, -81, 3, 91, 78, 95, -95, -15, -101, -67, -26, 51, -50, 17, 22, 100, 51, 51, -95, 30, 19, 43};
         _b_44a5f8[2] = new byte[]{28, 100, -101, 17, 45, 74, 80, -29, -119};
         _b_44a5f8[3] = new byte[]{25, 14, 70, -25, 36, 63, -104};
         _b_44a5f8[4] = new byte[]{-13, -13, 59, 65, -107};
         _b_44a5f8[5] = new byte[]{-97, -32, -28, 39, -19, -35};
      }

      private String _native_api_11() {
         switch ((4065 * 4066 & 1) != 0 ? -535344162 : 836052754) {
            case -535344162:
               throw null;
            case 836052754:
               return _jvm_bridge_18(this);
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((7156 * 7157 & 1) != 0 ? 1480125741 : 884941496) {
            case 884941496:
               return _jvm_bridge_19(this);
            case 1480125741:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((4363 * 4364 & 1) != 0 ? 1884794124 : 1855574772) {
            case 1855574772:
               return _jvm_bridge_20(this, var1);
            case 1884794124:
               throw null;
            default:
               throw null;
         }
      }

      private File _native_api_14() {
         switch ((9912 * 9913 & 1) != 0 ? 648304745 : -2069954386) {
            case -2069954386:
               return this.file;
            case 648304745:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_15() {
         switch ((8830 * 8831 & 1) != 0 ? -313215782 : 1356293139) {
            case -313215782:
               throw null;
            case 1356293139:
               return this.username;
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((8822 * 8823 & 1) != 0 ? 296624194 : -747988144) {
            case -747988144:
               return this.password;
            case 296624194:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_3b07fc = new String[6];
         _b_44a5f8 = new byte[6][];
         _str_chunk_0();
         _sec_8d1dc7();
      }

      private static String _jvm_bridge_18(SqlMigration.H2Source var0) {
         return ("SqlMigration.H2Source[file=" + (var0).file() + ", username=" + (var0).username() + ", password=" + (var0).password() + "]");
      }

      private static int _jvm_bridge_19(SqlMigration.H2Source var0) {
         return java.util.Objects.hash((var0).file(), (var0).username(), (var0).password());
      }

      private static boolean _jvm_bridge_20(SqlMigration.H2Source var0, Object var1) {
         return ((var1) instanceof SqlMigration.H2Source _o && java.util.Objects.equals((var0).file(), _o.file()) && java.util.Objects.equals((var0).username(), _o.username()) && java.util.Objects.equals((var0).password(), _o.password()));
      }
   }

   private static record Index(String name, List<String> columns, boolean unique) {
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
      private static String[] _c_13ec5f;
      private static byte[][] _b_7c398e;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public String name() {
         return this._native_api_14();
      }

      public List<String> columns() {
         return this._native_api_15();
      }

      public boolean unique() {
         return this._native_api_16();
      }

      private static void _sec_6a7b77() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_df3ed8(int var0, int var1) {
         String var2 = _c_13ec5f[var0];
         switch (var2 != null ? 1677364055 : 1098915515) {
            case 1098915515:
               byte[] var3 = _b_7c398e[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  111,
                  -89,
                  89,
                  -66,
                  -112,
                  111,
                  6,
                  -53,
                  121,
                  119,
                  -99,
                  96,
                  38,
                  -25,
                  89,
                  -39,
                  -39,
                  18,
                  75,
                  -27,
                  2,
                  -77,
                  116,
                  19,
                  -42,
                  -44,
                  -22,
                  88,
                  97,
                  99,
                  -50,
                  -1
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1610500922 : 1806613118) {
                     case 1610500922:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-2146158830) {
                           case -2146158830:
                              continue;
                           default:
                              throw null;
                        }
                     case 1806613118:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_13ec5f[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1677364055:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_7c398e[0] = new byte[]{-53, -77, 58, -74, 119, 110, 110, -49, -110, 56, -13, 105, -40, -30};
         _b_7c398e[1] = new byte[]{58, -41, 25, 36, -35, 27, 18, 81, 44, 18, -52, -12, 111, -97, 25, 83, -62, 101, 30, 127, 85, -41, 50, -123};
         _b_7c398e[2] = new byte[]{113, 39, 65, -102, -51, -3, 8, -19, 58};
         _b_7c398e[3] = new byte[]{106, -62, -97, 108, -38, 7, -61};
         _b_7c398e[4] = new byte[]{43, 60, -29, -54, -64};
         _b_7c398e[5] = new byte[]{96, -21, 60, -84, -97, 34};
      }

      private String _native_api_11() {
         switch ((9448 * 9449 & 1) != 0 ? 1029849880 : 628988215) {
            case 628988215:
               return _jvm_bridge_18(this);
            case 1029849880:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((9175 * 9176 & 1) != 0 ? 1687680703 : 599902598) {
            case 599902598:
               return _jvm_bridge_19(this);
            case 1687680703:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((5151 * 5152 & 1) != 0 ? -1574845300 : 1802317793) {
            case -1574845300:
               throw null;
            case 1802317793:
               return _jvm_bridge_20(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((7511 * 7512 & 1) != 0 ? 955623955 : 180534018) {
            case 180534018:
               return this.name;
            case 955623955:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_15() {
         switch ((8179 * 8180 & 1) != 0 ? 1816979843 : 1421750294) {
            case 1421750294:
               return this.columns;
            case 1816979843:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_16() {
         switch ((5938 * 5939 & 1) != 0 ? -692707073 : -56601686) {
            case -692707073:
               throw null;
            case -56601686:
               return this.unique;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_13ec5f = new String[6];
         _b_7c398e = new byte[6][];
         _str_chunk_0();
         _sec_6a7b77();
      }

      private static String _jvm_bridge_18(SqlMigration.Index var0) {
         return ("SqlMigration.Index[name=" + (var0).name() + ", columns=" + (var0).columns() + ", unique=" + (var0).unique() + "]");
      }

      private static int _jvm_bridge_19(SqlMigration.Index var0) {
         return java.util.Objects.hash((var0).name(), (var0).columns(), (var0).unique());
      }

      private static boolean _jvm_bridge_20(SqlMigration.Index var0, Object var1) {
         return ((var1) instanceof SqlMigration.Index _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).columns(), _o.columns()) && java.util.Objects.equals((var0).unique(), _o.unique()));
      }
   }

   private static record Table(String schema, String name, List<SqlMigration.Column> columns, List<String> primary, List<SqlMigration.Index> indexes) {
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
      private static String[] _c_3af3bf;
      private static byte[][] _b_b35f3b;

      @Override
      public final String toString() {
         return this._native_api_13();
      }

      @Override
      public final int hashCode() {
         return this._native_api_14();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_15(var1);
      }

      public String schema() {
         return this._native_api_16();
      }

      public String name() {
         return this._native_api_17();
      }

      public List<SqlMigration.Column> columns() {
         return this._native_api_18();
      }

      public List<String> primary() {
         return this._native_api_19();
      }

      public List<SqlMigration.Index> indexes() {
         return this._native_api_20();
      }

      private static void _sec_b06673() {
      }

      static {
         _native_clinit_21();
      }

      private static String _str_164894(int var0, int var1) {
         String var2 = _c_3af3bf[var0];
         switch (var2 != null ? -465403533 : -1177282671) {
            case -1177282671:
               byte[] var3 = _b_b35f3b[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  29,
                  -77,
                  99,
                  111,
                  35,
                  99,
                  -18,
                  118,
                  -116,
                  87,
                  -92,
                  82,
                  -108,
                  23,
                  36,
                  -6,
                  -2,
                  54,
                  96,
                  -116,
                  -35,
                  98,
                  75,
                  -119,
                  72,
                  75,
                  121,
                  67,
                  46,
                  -59,
                  54,
                  -105
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -806523386 : -420204761) {
                     case -806523386:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1458544839) {
                           case -1458544839:
                              continue;
                           default:
                              throw null;
                        }
                     case -420204761:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_3af3bf[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case -465403533:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_b35f3b[0] = new byte[]{-73, 80, 59, 34, -54, -107, -67, 55, 105, -17, -15, 30, 100, -27};
         _b_b35f3b[1] = new byte[]{-86, -19, 29, -80, -116, 57, -60, -87, 59, 28, -53, -125, 63, 65, 90, 53, 7, 111, 11, 83, 104, 40, 51, 90};
         _b_b35f3b[2] = new byte[]{-75, 22, 65, 14, -56, -44, -38, 21, 121};
         _b_b35f3b[3] = new byte[]{23, -52, -98, -8, 102, 17, 16};
         _b_b35f3b[4] = new byte[]{-27, 8, -29, 94, -49};
         _b_b35f3b[5] = new byte[]{-18, 23, 60, 56, -48, -58};
      }

      private String _native_api_13() {
         switch ((587 * 588 & 1) != 0 ? 322089810 : 1320663410) {
            case 322089810:
               throw null;
            case 1320663410:
               return _jvm_bridge_22(this);
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((2188 * 2189 & 1) != 0 ? -580021931 : 488463003) {
            case -580021931:
               throw null;
            case 488463003:
               return _jvm_bridge_23(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_15(Object var1) {
         switch ((8190 * 8191 & 1) != 0 ? 459584175 : 1331683830) {
            case 459584175:
               throw null;
            case 1331683830:
               return _jvm_bridge_24(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((9103 * 9104 & 1) != 0 ? -949410813 : -1782134256) {
            case -1782134256:
               return this.schema;
            case -949410813:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_17() {
         switch ((2011 * 2012 & 1) != 0 ? 119034552 : 682767456) {
            case 119034552:
               throw null;
            case 682767456:
               return this.name;
            default:
               throw null;
         }
      }

      private List<SqlMigration.Column> _native_api_18() {
         switch ((3722 * 3723 & 1) != 0 ? 357068443 : -754381096) {
            case -754381096:
               return this.columns;
            case 357068443:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_19() {
         switch ((5136 * 5137 & 1) != 0 ? -890302428 : -1977168614) {
            case -1977168614:
               return this.primary;
            case -890302428:
               throw null;
            default:
               throw null;
         }
      }

      private List<SqlMigration.Index> _native_api_20() {
         switch ((1017 * 1018 & 1) != 0 ? -730582279 : 1028304250) {
            case -730582279:
               throw null;
            case 1028304250:
               return this.indexes;
            default:
               throw null;
         }
      }

      private static void _native_clinit_21() {
         _c_3af3bf = new String[6];
         _b_b35f3b = new byte[6][];
         _str_chunk_0();
         _sec_b06673();
      }

      private static String _jvm_bridge_22(SqlMigration.Table var0) {
         return ("SqlMigration.Table[schema=" + (var0).schema() + ", name=" + (var0).name() + ", columns=" + (var0).columns() + ", primary=" + (var0).primary() + ", indexes=" + (var0).indexes() + "]");
      }

      private static int _jvm_bridge_23(SqlMigration.Table var0) {
         return java.util.Objects.hash((var0).schema(), (var0).name(), (var0).columns(), (var0).primary(), (var0).indexes());
      }

      private static boolean _jvm_bridge_24(SqlMigration.Table var0, Object var1) {
         return ((var1) instanceof SqlMigration.Table _o && java.util.Objects.equals((var0).schema(), _o.schema()) && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).columns(), _o.columns()) && java.util.Objects.equals((var0).primary(), _o.primary()) && java.util.Objects.equals((var0).indexes(), _o.indexes()));
      }
   }
}
