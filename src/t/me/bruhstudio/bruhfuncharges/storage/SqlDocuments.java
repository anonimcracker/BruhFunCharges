package t.me.bruhstudio.bruhfuncharges.storage;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.UnaryOperator;

public final class SqlDocuments {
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
   private static final Object schemaLock = new Object();
   private static volatile boolean ready;
   private static final String TABLE = "sql_documents";
   private static String[] _c_60c43d = new String[32];
   private static byte[][] _b_95f51e = new byte[32][];

   private SqlDocuments() {
   }

   static void reset() {
      _native_api_41();
   }

   static Connection connection() throws SQLException {
      return _native_api_42();
   }

   static String hash(String var0) {
      return _native_api_43(var0);
   }

   public static String read(String var0) {
      return _native_api_44(var0);
   }

   public static byte[] readBytes(String var0) {
      return _native_api_45(var0);
   }

   static Boolean state(String var0) {
      return _native_api_46(var0);
   }

   public static boolean exists(String var0) {
      return _native_api_47(var0);
   }

   public static boolean known(String var0) {
      return _native_api_48(var0);
   }

   public static void write(String var0, String var1) {
      _native_api_49(var0, var1);
   }

   public static void writeBytes(String var0, byte[] var1) {
      _native_api_50(var0, var1);
   }

   static boolean writeRecord(String var0, byte[] var1, boolean var2, boolean var3) {
      return _native_api_51(var0, var1, var2, var3);
   }

   public static boolean importBytes(String var0, byte[] var1) {
      return _native_api_52(var0, var1);
   }

   public static void delete(String var0) {
      _native_api_53(var0);
   }

   public static void move(String var0, String var1, byte[] var2, boolean var3) {
      _native_api_54(var0, var1, var2, var3);
   }

   public static Set<String> list(String var0) {
      return _native_api_55(var0);
   }

   public static String update(String var0, UnaryOperator<String> var1) {
      return _native_api_56(var0, var1);
   }

   public static String key(File var0) {
      return _native_api_57(var0);
   }

   public static boolean fileExists(File var0) {
      return _native_api_58(var0);
   }

   public static byte[] readFile(File var0) throws IOException {
      return _native_api_59(var0);
   }

   public static String readText(File var0) throws IOException {
      return _native_api_60(var0);
   }

   public static void writeFile(File var0, byte[] var1) {
      _native_api_61(var0, var1);
   }

   public static void writeText(File var0, String var1) {
      _native_api_62(var0, var1);
   }

   public static void appendText(File var0, String var1) throws IOException {
      _native_api_63(var0, var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _sec_d0e742();
   }

   private static UnaryOperator _lambda_bridge_26(String var0) {
      return _jvm_bridge_65(var0);
   }

   private static void _sec_d0e742() {
   }

   private static boolean _f_13f102() {
      return ready;
   }

   private static Object _f_bfd9fa() {
      return schemaLock;
   }

   private static boolean _f_a6d9c7() {
      return ready;
   }

   private static Object _f_8ac55e() {
      return lock;
   }

   private static Object _f_e91554() {
      return lock;
   }

   private static String _str_29ad06(int var0, int var1) {
      String var2 = _c_60c43d[var0];
      switch (var2 != null ? -1041844633 : -860528378) {
         case -1041844633:
            return var2;
         case -860528378:
            byte[] var3 = _b_95f51e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -8,
               88,
               30,
               -126,
               -116,
               -102,
               -21,
               -92,
               -30,
               84,
               57,
               -18,
               55,
               12,
               -113,
               118,
               -28,
               -50,
               93,
               -57,
               21,
               -52,
               23,
               -11,
               -83,
               78,
               -102,
               -122,
               -4,
               -22,
               86,
               103
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1367623343 : 1815287620) {
                  case -1367623343:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1326880982) {
                        case 1326880982:
                           continue;
                        default:
                           throw null;
                     }
                  case 1815287620:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_60c43d[var0] = var7;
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
      _b_95f51e[0] = new byte[]{
         51,
         -79,
         -2,
         -17,
         80,
         100,
         110,
         -36,
         43,
         -83,
         -48,
         -121,
         -97,
         -2,
         108,
         122,
         34,
         58,
         -84,
         -53,
         -40,
         47,
         -5,
         -118,
         113,
         -90,
         31,
         -39,
         5,
         61,
         -84,
         47,
         31,
         -128,
         -50,
         -61,
         97,
         79,
         58,
         -5,
         66,
         -117,
         -13,
         -95,
         -54,
         -38,
         79,
         52,
         24,
         42,
         -112,
         -118,
         -18,
         31,
         -110,
         -113,
         100,
         -89,
         124,
         -30,
         53,
         3,
         -37,
         125,
         68,
         -54,
         -101,
         -32,
         75,
         117,
         110,
         -58,
         63,
         -93,
         -48,
         -30,
         -17,
         -27,
         99,
         23,
         45,
         39,
         -95,
         -53,
         -42,
         50,
         -21,
         -11,
         65,
         -102,
         92,
         -33,
         25,
         52,
         -99,
         63,
         47,
         -120,
         -34,
         -41,
         36,
         117,
         11,
         -48,
         62,
         -49,
         -46,
         -115,
         -21,
         -105,
         100,
         15,
         32,
         57,
         -44,
         -101,
         -4,
         14,
         -34,
         -74,
         68,
         -111,
         31,
         -24,
         56,
         30,
         -79,
         107,
         62,
         -84,
         -17,
         -114,
         74,
         116,
         2,
         -60,
         70,
         -117,
         -7,
         -82,
         -38,
         -61,
         79,
         62,
         76,
         60,
         -74,
         -65,
         -40,
         48,
         -9,
         -117,
         5,
         -69,
         112,
         -2,
         84,
         31,
         -90,
         7,
         60,
         -49,
         -50,
         -34,
         96,
         64,
         58,
         -19,
         14,
         -80,
         -3,
         -74,
         -97,
         -11,
         99,
         29,
         37,
         59,
         -84,
         -53,
         -45,
         56,
         -26,
         -7,
         107,
         -96,
         115,
         -26,
         93
      };
      _b_95f51e[1] = new byte[]{
         118,
         123,
         -64,
         117,
         18,
         -88,
         89,
         114,
         80,
         81,
         -34,
         49,
         -113,
         4,
         105,
         -101,
         82,
         -51,
         -74,
         89,
         -72,
         -53,
         -4,
         43,
         31,
         73,
         108,
         24,
         69,
         -23,
         -88,
         -80,
         81,
         91,
         -24,
         16,
         23,
         -82,
         54,
         91,
         31,
         65,
         -38,
         48,
         -75,
         14,
         114,
         -89,
         76,
         -59,
         -86,
         27,
         -68,
         -39,
         -91,
         16,
         56,
         109,
         90,
         113,
         1,
         -24,
         -85,
         -74,
         80,
         83,
         -23,
         94,
         37,
         -93,
         17,
         119,
         76,
         90,
         -106,
         99
      };
      _b_95f51e[2] = new byte[]{-119, -87, -68, -4, -47, 126, 7, -58, -75, -91, -111, -34, 86, -51, 15, 70, -78, 49, -14, -94, 74, 57, -75, -111, -65};
   }

   private static void _str_chunk_1() {
      _b_95f51e[3] = new byte[]{
         -47,
         114,
         81,
         49,
         -75,
         -95,
         -56,
         54,
         -9,
         88,
         79,
         117,
         40,
         13,
         -8,
         -33,
         -11,
         -60,
         39,
         29,
         11,
         -58,
         120,
         102,
         -93,
         68,
         -3,
         80,
         -64,
         -41,
         26,
         -36,
         -94,
         68,
         108,
         24,
         -87,
         -111,
         -121,
         49,
         -19,
         86,
         95,
         118,
         57,
         16,
         -84,
         -41,
         -42,
         -28,
         12,
         116,
         79,
         -57,
         123,
         96,
         -94,
         76,
         -4,
         30,
         -14,
         -38,
         61,
         -16,
         -15,
         95,
         32,
         75
      };
      _b_95f51e[4] = new byte[]{58, -120, 9, -72, 98, 95, -78, -127, 22, -128, 50, -61, -106, -18, -89, 110, 69, 27, 75, -16, -31, 16, 11, -49, 88, -33};
      _b_95f51e[5] = new byte[]{
         -101,
         8,
         -113,
         -3,
         -11,
         -44,
         22,
         -42,
         -115,
         11,
         -36,
         -112,
         59,
         89,
         123,
         20,
         -24,
         -123,
         -68,
         -72,
         120,
         -122,
         -29,
         -18,
         -27,
         63,
         72,
         -56,
         -67,
         -111,
         -119,
         40,
         -117,
         46,
         -50,
         -54,
         -56,
         -71,
         62,
         -16,
         -83,
         63,
         -27,
         -80,
         117,
         102,
         97,
         37,
         -87,
         -93,
         -124
      };
      _b_95f51e[6] = new byte[]{
         103,
         -55,
         -89,
         94,
         8,
         17,
         33,
         116,
         122,
         -33,
         -100,
         87,
         -110,
         -94,
         9,
         -80,
         86,
         126,
         -44,
         43,
         -82,
         118,
         -109,
         24,
         8,
         -71,
         20,
         112,
         73,
         64,
         -47,
         -101,
         64,
         -13,
         -85,
         115,
         59,
         54,
         105,
         17,
         80,
         -28,
         -80,
         2,
         -116,
         -74,
         11,
         -101,
         109,
         122,
         -46,
         39,
         -17,
         99,
         -100,
         21,
         23,
         -2,
         17,
         123,
         6,
         81,
         -39,
         -110,
         75,
         -13,
         -111,
         127,
         118,
         48,
         113,
         89,
         85,
         -1,
         -74,
         19,
         -66,
         -78,
         17,
         -58,
         18,
         71,
         -10,
         18,
         -106,
         86,
         -82,
         68,
         68,
         -67,
         79,
         51,
         21,
         25,
         -125,
         -46,
         17,
         -82,
         -44
      };
   }

   private static void _str_chunk_2() {
      _b_95f51e[7] = new byte[]{
         67,
         -41,
         108,
         -72,
         44,
         15,
         -22,
         -110,
         94,
         -63,
         87,
         -79,
         -74,
         -68,
         -62,
         86,
         114,
         96,
         31,
         -51,
         -118,
         104,
         88,
         -2,
         44,
         -89,
         -33,
         -106,
         109,
         94,
         26,
         125,
         100,
         -19,
         96,
         -107,
         31,
         40,
         -94,
         -9,
         116,
         -6,
         123,
         -28,
         -88,
         -88,
         -64,
         125,
         73,
         100,
         25,
         -63,
         -53,
         125,
         87,
         -13,
         51,
         -32,
         -38,
         -99,
         34,
         79,
         18,
         116,
         111,
         -19,
         90,
         -103,
         82,
         46,
         -70,
         -65,
         113,
         -31,
         125,
         -11,
         -102,
         -84,
         -38,
         32,
         54,
         89,
         61,
         -12,
         -78,
         72,
         101,
         -94,
         96,
         -93,
         -124,
         -43,
         49,
         7,
         72,
         52,
         53,
         -80,
         31,
         -78,
         48,
         123,
         -119,
         -108,
         94,
         -45,
         84,
         -40,
         -122,
         -103,
         -122,
         109,
         121,
         108,
         9,
         -43,
         -126,
         99,
         66,
         -43,
         55,
         -18,
         -56,
         -111,
         39,
         11,
         51,
         87,
         42,
         -52,
         111,
         -71,
         63,
         15,
         -113,
         -5,
         67,
         -48,
         76,
         -79,
         -95,
         -94,
         -51,
         124,
         123,
         106,
         18,
         -52,
         -72,
         102,
         83,
         -13,
         98,
         -22,
         -61,
         -102,
         98,
         94,
         19,
         125,
         110,
         -73,
         91,
         -110,
         29,
         46,
         -89,
         -66,
         126,
         -31,
         71,
         -6,
         -96,
         -76,
         -126,
         121,
         119,
         118,
         16,
         -41,
         -122,
         105,
         11,
         -17,
         39,
         -20,
         -41,
         -116,
         106,
         78,
         19,
         54,
         122,
         -8,
         70,
         -111,
         17,
         58,
         -82,
         -9,
         116,
         -16,
         116,
         -12,
         -79,
         -88,
         -54,
         52,
         115,
         119,
         31,
         -44,
         -110,
         105,
         83,
         -18,
         113,
         -21,
         -34,
         -107,
         107,
         95,
         18,
         124,
         38,
         -20,
         79,
         -103,
         31,
         47,
         -81,
         -65,
         79,
         -12,
         108,
         -84,
         -96,
         -75,
         -51,
         101,
         99,
         107,
         25,
         -36,
         -55,
         120,
         70,
         -18,
         62,
         -5,
         -34,
         -99,
         81,
         74,
         3
      };
      _b_95f51e[8] = new byte[]{6, 106, 111, 49, 94, -67, -44, 14, 45, 110, 82, 86, -86, 12, -63, -25, 121, -7, 45, 121, -35, -14, 109, 70, 100, 61};
      _b_95f51e[9] = new byte[]{67, -73, 7, 115, 55, 102, -19, 67, 56, -87, 42};
   }

   private static void _str_chunk_3() {
      _b_95f51e[10] = new byte[]{
         -10,
         -35,
         -62,
         -59,
         -110,
         14,
         91,
         -62,
         -38,
         -8,
         -52,
         -104,
         15,
         -88,
         63,
         50,
         -21,
         65,
         -128,
         -27,
         59,
         125,
         -21,
         -88,
         -108,
         -31,
         105,
         -15,
         -52,
         79,
         -88,
         17,
         -42,
         -72,
         -39,
         -56,
         -108,
         8,
         62,
         -122,
         -37,
         -5,
         -54,
         -103,
         7,
         -87,
         113,
         0,
         -26,
         102,
         -84,
         -74,
         32,
         49,
         -72
      };
      _b_95f51e[11] = new byte[]{-85, 56, -92, 5, -18, -17, 3, 32, -118, 54, -124, 99, 85, 99, 51, -74, -122, -73, -4, 84, 102, -66};
      _b_95f51e[12] = new byte[]{
         37, -127, 76, -86, 125, 86, -9, -113, 19, -102, 96, -120, -6, -27, -1, 16, 30, 23, 21, -32, -85, 16, 68, -48, 70, -101, -61, -82, 22
      };
      _b_95f51e[13] = new byte[]{
         -97,
         -82,
         38,
         -29,
         -5,
         125,
         -65,
         -28,
         -71,
         -124,
         56,
         -89,
         102,
         -47,
         -113,
         13,
         -69,
         24,
         80,
         -61,
         103,
         45,
         44,
         -100,
         -71,
         -114,
         -97,
         -50,
         -105,
         61,
         77,
         32,
         -71,
         -122,
         15,
         -56,
         -52,
         90,
         -65,
         -41,
         -98,
         -94,
         31,
         -113,
         35,
         -37,
         -98,
         62,
         -75,
         9,
         76,
         -121,
         28,
         79,
         67,
         -112,
         -41,
         -71,
         -50,
         -58,
         -89,
         58,
         87,
         46,
         -87,
         -123,
         30,
         -7,
         -45,
         76,
         -26,
         -96,
         -102,
         -82,
         6,
         -113,
         35,
         -128,
         -37,
         23,
         -125,
         62,
         104,
         -77,
         100,
         95,
         68,
         -16,
         -66,
         -35,
         -95,
         -16,
         -116,
         28,
         112,
         99,
         -114,
         -78,
         74,
         -62,
         -41,
         74,
         -22,
         -19,
         -77,
         -119,
         57,
         -107,
         104,
         -38,
         -126
      };
      _b_95f51e[14] = new byte[]{18};
      _b_95f51e[15] = new byte[]{13, -77};
      _b_95f51e[16] = new byte[]{59};
      _b_95f51e[17] = new byte[]{-9, 120};
      _b_95f51e[18] = new byte[]{-57};
      _b_95f51e[19] = new byte[]{-120, -123};
      _b_95f51e[20] = new byte[]{-41, -77, -127, -100, -113, 100, 58, -72, -25, -83, -68, -66, 8, -41, 50, 38, -20, 43, -49, -62, 20, 35, -120, -15, -78};
      _b_95f51e[21] = new byte[]{
         -122,
         51,
         20,
         23,
         -14,
         -15,
         -121,
         62,
         -102,
         50,
         71,
         16,
         98,
         70,
         -58,
         -43,
         -72,
         -114,
         25,
         101,
         123,
         -127,
         92,
         80,
         -12,
         66,
         -112,
         20,
         -126,
         -17,
         50,
         -2,
         -99,
         53,
         125,
         26,
         -6
      };
   }

   private static void _str_chunk_4() {
      _b_95f51e[22] = new byte[]{
         44, 67, 48, 22, 111, -65, -22, 101, 8, 123, 53, 46, -112, 47, -119, -89, 13, -16, 86, 7, -21, -90, 24, 40, 89, 105, -103, 70, 24, -56
      };
      _b_95f51e[23] = new byte[]{
         7,
         10,
         5,
         -39,
         114,
         -35,
         -108,
         -51,
         57,
         58,
         57,
         -112,
         -14,
         109,
         -91,
         1,
         43,
         -94,
         118,
         -82,
         -97,
         -99,
         13,
         -69,
         39,
         60,
         -92,
         -27,
         58,
         -121,
         104,
         25,
         111,
         101,
         109,
         -4,
         67,
         -12,
         -47,
         -54,
         45,
         50,
         91,
         -53,
         -79,
         123,
         -96,
         8,
         47,
         -72,
         103,
         -71,
         -32,
         -81,
         60,
         -46,
         56,
         108,
         -110,
         -44,
         19,
         -70,
         76,
         93,
         54,
         53,
         34,
         -19,
         75,
         -3,
         -38,
         -54,
         23,
         62,
         7,
         -121,
         -11,
         51,
         -17
      };
      _b_95f51e[24] = new byte[]{72, 38, -25, 21, 16, -15, 92, 40, 97, 47, -49, 99, -95, 51, 75, -34, 91, -15, -82, 81, -123, -90, -19, 105, 48, 37, 45};
      _b_95f51e[25] = new byte[]{79, -12, -94, -72, 46, 112};
      _b_95f51e[26] = new byte[]{121, -121, 126, -38, 78, 80, -128, -16, 44, -48, 84, -73, -20, -62};
      _b_95f51e[27] = new byte[]{-3, -124, 23, 104, -111, 66, -74, 78, -25, -99, 33, 10, 46, -40, -122, -116, -81, 21, 65, 45, 18, 4, 24, 19};
      _b_95f51e[28] = new byte[]{-47, 122, -39, -107, -26, -86, 58, -79, -106};
      _b_95f51e[29] = new byte[]{93, -88, -108, 39, 102, 103, 98};
      _b_95f51e[30] = new byte[]{78, 40, 91, 69, 46};
      _b_95f51e[31] = new byte[]{52, 100, 121, -18, 64, -89};
   }

   private static void _native_api_41() {
      switch ((2686 * 2687 & 1) != 0 ? -1400366127 : -1866418084) {
         case -1866418084:
            ready = ((-1401098456 ^ -1401098456) != 0);
            return;
         case -1400366127:
            throw null;
         default:
            throw null;
      }
   }

   private static Connection _native_api_42() {
      if ((2910 * 2911 & 1) != 0) {
         throw null;
      } else {
         Connection var0 = _jvm_bridge_66(
            new String(
               new char[]{
                  (char)('ꃫ' ^ 'ꂘ'),
                  (char)(22614 ^ 22562),
                  (char)('\uda3c' ^ '\uda53'),
                  (char)(15970 ^ 15888),
                  (char)(15833 ^ 15800),
                  (char)('ꒆ' ^ 'ꓡ'),
                  (char)('\ud859' ^ '\ud83c'),
                  (char)(26420 ^ 26393),
                  (char)(27083 ^ 27055),
                  (char)('\udc87' ^ '\udce8'),
                  (char)('\udfed' ^ '\udf8e'),
                  (char)(4254 ^ 4331),
                  (char)(9625 ^ 9716),
                  (char)(20176 ^ 20149),
                  (char)('鲬' ^ '鳂'),
                  (char)('裆' ^ '袲'),
                  (char)(10201 ^ 10154),
                  (char)(31532 ^ 31490),
                  (char)('訫' ^ '詏'),
                  (char)('閷' ^ '闕')
               }
            )
         );

         try {
            if (!_jvm_bridge_67()) {
               synchronized (_jvm_bridge_68()) {
                  if (!_jvm_bridge_69()) {
                     try (Statement var2 = var0.createStatement()) {
                        var2.execute(_str_29ad06(0, 749058952));
                     }

                     ready = ((639336767 ^ 639336766) != 0);
                  }
               }
            }

            return var0;
         } catch (RuntimeException | Error | SQLException var9) {
            var0.close();
            throw var9;
         }
      }
   }

   private static String _native_api_43(String var0) {
      if ((2642 * 2643 & 1) != 0) {
         throw null;
      } else if (var0 != null
         && !var0.isEmpty()
         && var0.length() <= (263386476 ^ -263378284) + ((263386476 & -263378284) << 1)
         && var0.indexOf(684290864 ^ 684290864) < 0) {
         try {
            return HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)('\uec3b' ^ '\uec68'),
                              (char)(15166 ^ 15222),
                              (char)('蘝' ^ '虜'),
                              (char)('ꚮ' ^ 'ꚃ'),
                              (char)(24649 ^ 24699),
                              (char)('黬' ^ '黙'),
                              (char)('꒦' ^ '꒐')
                           }
                        )
                     )
                     .digest(var0.getBytes(StandardCharsets.UTF_8))
               );
         } catch (NoSuchAlgorithmException var2) {
            throw new AssertionError(var2);
         }
      } else {
         throw new IllegalArgumentException(
            new String(
               new char[]{
                  (char)(20755 ^ 20826),
                  (char)('ꐞ' ^ 'ꑰ'),
                  (char)('詌' ^ '診'),
                  (char)(26543 ^ 26574),
                  (char)(8966 ^ 9066),
                  (char)(5701 ^ 5676),
                  (char)(30864 ^ 30964),
                  (char)(27117 ^ 27085),
                  (char)('\udabc' ^ '\udaef'),
                  (char)(28628 ^ 28549),
                  (char)(15449 ^ 15381),
                  (char)(26744 ^ 26712),
                  (char)('ꂈ' ^ 'ꃬ'),
                  (char)(26745 ^ 26646),
                  (char)('댢' ^ '덁'),
                  (char)(32315 ^ 32334),
                  (char)(29936 ^ 29853),
                  (char)('댲' ^ '덗'),
                  (char)(27977 ^ 27943),
                  (char)(31108 ^ 31216),
                  (char)(5622 ^ 5590),
                  (char)(25514 ^ 25537),
                  (char)('\ude06' ^ '\ude63'),
                  (char)('붔' ^ '뷭')
               }
            )
         );
      }
   }

   private static String _native_api_44(String var0) {
      switch ((6187 * 6188 & 1) != 0 ? -681584679 : 985010892) {
         case -681584679:
            throw null;
         case 985010892:
            byte[] var1 = _jvm_bridge_70(var0);

            return switch (var1 == null ? -1894563847 : 2100989057) {
               case -1894563847 -> {
                  yield null;
                  switch (233515113) {
                     case 233515113:
                     default:
                        throw null;
                  }
               }
               case 2100989057 -> new String(var1, StandardCharsets.UTF_8);
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static byte[] _native_api_45(String var0) {
      if ((3102 * 3103 & 1) != 0) {
         throw null;
      } else {
         try {
            Object var4;
            try (
               Connection var1 = _jvm_bridge_71();
               PreparedStatement var2 = var1.prepareStatement(_str_29ad06(1, -1299028259));
            ) {
               var2.setString(-181200874 + 181200875, _jvm_bridge_72(var0));

               try (ResultSet var3 = var2.executeQuery()) {
                  if (var3.next() && var3.getInt(1088438194 ^ 1088438193) == 0) {
                     if (!var0.equals(var3.getString((188605736 ^ -188605735) + ((188605736 & -188605735) << 1)))) {
                        throw new SQLException(
                           new String(
                              new char[]{
                                 (char)('餒' ^ '饁'),
                                 (char)(4526 ^ 4607),
                                 (char)('쭁' ^ '쬍'),
                                 (char)('軈' ^ '軨'),
                                 (char)('ꍟ' ^ 'ꌻ'),
                                 (char)(21576 ^ 21543),
                                 (char)(19765 ^ 19798),
                                 (char)('\uecd7' ^ '\ueca2'),
                                 (char)(9424 ^ 9405),
                                 (char)(5158 ^ 5187),
                                 (char)('鳩' ^ '鲇'),
                                 (char)('\uddd3' ^ '\udda7'),
                                 (char)('萛' ^ '萻'),
                                 (char)('\ueb14' ^ '\ueb7c'),
                                 (char)('Ꜩ' ^ 'ꝉ'),
                                 (char)('켑' ^ '콢'),
                                 (char)('蒳' ^ '蓛'),
                                 (char)(20856 ^ 20824),
                                 (char)('퀢' ^ '큁'),
                                 (char)(5762 ^ 5869),
                                 (char)(25884 ^ 25968),
                                 (char)(23532 ^ 23424),
                                 (char)(14522 ^ 14547),
                                 (char)(24996 ^ 25047),
                                 (char)('뫢' ^ '몋'),
                                 (char)('떍' ^ '뗢'),
                                 (char)(20582 ^ 20488)
                              }
                           )
                        );
                     }

                     return var3.getBytes(243698814 ^ 243698812);
                  }

                  var4 = null;
               }
            }

            return (byte[])var4;
         } catch (SQLException var13) {
            throw new SqlStorageException(_str_29ad06(2, 281841714) + var0, var13);
         }
      }
   }

   private static Boolean _native_api_46(String var0) {
      if ((3576 * 3577 & 1) != 0) {
         throw null;
      } else {
         try {
            Boolean var4;
            try (
               Connection var1 = _jvm_bridge_73();
               PreparedStatement var2 = var1.prepareStatement(_str_29ad06(3, -167547014));
            ) {
               var2.setString(343060760 ^ 343060761, _jvm_bridge_74(var0));

               try (ResultSet var3 = var2.executeQuery()) {
                  if (!var3.next()) {
                     return null;
                  }

                  if (!var0.equals(var3.getString(-91902484 + 91902485))) {
                     throw new SQLException(
                        new String(
                           new char[]{
                              (char)('蹩' ^ '踺'),
                              (char)(14565 ^ 14516),
                              (char)(11972 ^ 11912),
                              (char)(28811 ^ 28843),
                              (char)(10635 ^ 10735),
                              (char)('틘' ^ '튷'),
                              (char)(18975 ^ 19068),
                              (char)('\ue981' ^ '\ue9f4'),
                              (char)('鲄' ^ '鳩'),
                              (char)('\uef89' ^ '\uefec'),
                              (char)('\uec08' ^ '\uec66'),
                              (char)(7015 ^ 6931),
                              (char)(27853 ^ 27885),
                              (char)('\ueff3' ^ '\uef9b'),
                              (char)(7218 ^ 7251),
                              (char)('\udcb2' ^ '\udcc1'),
                              (char)(10300 ^ 10324),
                              (char)(21480 ^ 21448),
                              (char)(7284 ^ 7191),
                              (char)(9189 ^ 9098),
                              (char)('맬' ^ '릀'),
                              (char)('酺' ^ '鄖'),
                              (char)(8672 ^ 8585),
                              (char)('\udfdf' ^ '\udfac'),
                              (char)(22040 ^ 22129),
                              (char)(6949 ^ 6986),
                              (char)(6682 ^ 6772)
                           }
                        )
                     );
                  }

                  var4 = Boolean.valueOf(
                     ((var3.getInt(1006913651 ^ 1006913649) == 0 ? (233471126 ^ -233471125) + ((233471126 & -233471125) << 1) : -811066092 ^ -811066092) != 0)
                  );
               }
            }

            return var4;
         } catch (SQLException var13) {
            throw new SqlStorageException(_str_29ad06(4, 1417261441) + var0, var13);
         }
      }
   }

   private static boolean _native_api_47(String var0) {
      switch ((8829 * 8830 & 1) != 0 ? 355149651 : 426550829) {
         case 355149651:
            throw null;
         case 426550829:
            return Boolean.TRUE.equals(_jvm_bridge_75(var0));
         default:
            throw null;
      }
   }

   private static boolean _native_api_48(String var0) {
      switch ((8395 * 8396 & 1) != 0 ? 1184190500 : 1961163506) {
         case 1184190500:
            throw null;
         case 1961163506:
            return ((switch (_jvm_bridge_76(var0) != null ? 1230755726 : 1196018951) {
               case 1196018951 -> 1645765682 ^ 1645765682;
               case 1230755726 -> {
                  yield (196381195 ^ -196381194) + ((196381195 & -196381194) << 1);
                  switch (35091717) {
                     case 35091717:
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

   private static void _native_api_49(String var0, String var1) {
      switch ((8948 * 8949 & 1) != 0 ? 1559602173 : 803149840) {
         case 803149840:
            switch (var1 == null ? 1173075869 : 134781576) {
               case 134781576:
                  _jvm_bridge_78(var0, var1.getBytes(StandardCharsets.UTF_8));
                  return;
               case 1173075869:
                  _jvm_bridge_77(var0);
                  return;
               default:
                  throw null;
            }
         case 1559602173:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_50(String var0, byte[] var1) {
      switch ((4718 * 4719 & 1) != 0 ? -746079539 : -831295764) {
         case -831295764:
            _jvm_bridge_79(var0, Objects.requireNonNull(var1), ((-242666972 + 242666972) != 0), ((-262569550 ^ -262569550) != 0));
            return;
         case -746079539:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_51(String var0, byte[] var1, boolean var2, boolean var3) {
      if ((1934 * 1935 & 1) != 0) {
         throw null;
      } else {
         String var10000;
         if (var3) {
            String var9 = _jvm_bridge_80()
               ? _str_29ad06(5, 1001463340)
               : new String(
                  new char[]{
                     (char)('쐒' ^ '쑝'),
                     (char)('鞞' ^ '韐'),
                     (char)(8471 ^ 8503),
                     (char)(10330 ^ 10265),
                     (char)('큲' ^ '퀽'),
                     (char)(18829 ^ 18883),
                     (char)('蜠' ^ '蝦'),
                     (char)(25296 ^ 25244),
                     (char)('菽' ^ '莴'),
                     (char)(9655 ^ 9716),
                     (char)('\ue931' ^ '\ue965'),
                     (char)('쎹' ^ '쎑'),
                     (char)(10564 ^ 10528),
                     (char)('겿' ^ '곐'),
                     (char)(13340 ^ 13439),
                     (char)('\ue1ba' ^ '\ue1cf'),
                     (char)('鬑' ^ '魼'),
                     (char)('삂' ^ '샧'),
                     (char)('굖' ^ '괸'),
                     (char)(24244 ^ 24256),
                     (char)('\uda46' ^ '\uda19'),
                     (char)('\ue6f2' ^ '\ue69a'),
                     (char)(13046 ^ 12951),
                     (char)(31604 ^ 31495),
                     (char)('藀' ^ '薨'),
                     (char)('\ue131' ^ '\ue118'),
                     (char)('팲' ^ '팒'),
                     (char)(23430 ^ 23490),
                     (char)(28834 ^ 28909),
                     (char)(23749 ^ 23781),
                     (char)('쳫' ^ '첥'),
                     (char)('\udbab' ^ '\udbe4'),
                     (char)(5185 ^ 5141),
                     (char)(22824 ^ 22880),
                     (char)(19483 ^ 19538),
                     (char)('왦' ^ '온'),
                     (char)(15197 ^ 15130)
                  }
               );
            var10000 = _str_29ad06(6, -1712660522) + var9;
         } else {
            var10000 = _str_29ad06(7, 2132918770);
         }

         String var4 = var10000;

         try {
            int var7;
            try (
               Connection var5 = _jvm_bridge_81();
               PreparedStatement var6 = var5.prepareStatement(var4);
            ) {
               var6.setString(-96655504 + 96655505, _jvm_bridge_82(var0));
               var6.setString(-185457840 + 185457842, var0);
               var6.setBytes(359643553 ^ 359643554, var1);
               var6.setInt(-250895248 + 250895252, var2 ? -176459879 + 176459880 : -1226792620 ^ -1226792620);
               var6.setLong(-1049530039 ^ -1049530036, System.currentTimeMillis());
               var7 = var6.executeUpdate() > 0
                  ? (189606568 ^ -189606567) + ((189606568 & -189606567) << 1)
                  : (52735722 ^ -52735722) + ((52735722 & -52735722) << 1);
            }

            return (boolean)var7;
         } catch (SQLException var14) {
            throw new SqlStorageException(_str_29ad06(8, -585149507) + var0, var14);
         }
      }
   }

   private static boolean _native_api_52(String var0, byte[] var1) {
      switch ((3086 * 3087 & 1) != 0 ? -2071890285 : -554654970) {
         case -2071890285:
            throw null;
         case -554654970:
            return _jvm_bridge_83(
               var0, Objects.requireNonNull(var1), (((116669956 ^ -116669956) + ((116669956 & -116669956) << 1)) != 0), ((-241943705 + 241943706) != 0)
            );
         default:
            throw null;
      }
   }

   private static void _native_api_53(String var0) {
      switch ((8094 * 8095 & 1) != 0 ? 226405036 : 1757681406) {
         case 226405036:
            throw null;
         case 1757681406:
            _jvm_bridge_84(
               var0,
               new byte[(96258425 ^ -96258425) + ((96258425 & -96258425) << 1)],
               (((13542586 ^ -13542585) + ((13542586 & -13542585) << 1)) != 0),
               (((25012990 ^ -25012990) + ((25012990 & -25012990) << 1)) != 0)
            );
            return;
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void _native_api_54(String var0, String var1, byte[] var2, boolean var3) {
      if ((7167 * 7168 & 1) != 0) {
         throw null;
      } else if (!var0.equals(var1)) {
         synchronized (_jvm_bridge_85()) {
            try (Connection var5 = _jvm_bridge_86()) {
               var5.setAutoCommit((((42058839 ^ -42058839) + ((42058839 & -42058839) << 1)) != 0));
               boolean var26 = false /* VF: Semaphore variable */;

               try {
                  var26 = true;
                  if (!var3) {
                     String var12 = _jvm_bridge_87() ? _str_29ad06(9, -1554601573) : "";

                     try (PreparedStatement var6 = var5.prepareStatement(_str_29ad06(10, 43040861) + var12)) {
                        var6.setString(-200894953 + 200894954, _jvm_bridge_88(var1));

                        try (ResultSet var7 = var6.executeQuery()) {
                           if (var7.next() && var7.getInt(630565397 ^ 630565396) == 0) {
                              throw new SQLException(_str_29ad06(11, -523763449));
                           }
                        }
                     }
                  }

                  String var40 = _str_29ad06(7, 2132918770);

                  try (PreparedStatement var41 = var5.prepareStatement(var40)) {
                     var41.setString((64294902 ^ -64294901) + ((64294902 & -64294901) << 1), _jvm_bridge_89(var1));
                     var41.setString((155473888 ^ -155473886) + ((155473888 & -155473886) << 1), var1);
                     var41.setBytes(-147038726 + 147038729, var2);
                     var41.setInt(-116342772 + 116342776, -63694011 + 63694011);
                     var41.setLong(-184730248 + 184730253, System.currentTimeMillis());
                     var41.executeUpdate();
                     var41.setString(1163128214 ^ 1163128215, _jvm_bridge_90(var0));
                     var41.setString((69326955 ^ -69326953) + ((69326955 & -69326953) << 1), var0);
                     var41.setBytes((68751925 ^ -68751922) + ((68751925 & -68751922) << 1), new byte[-228397235 + 228397235]);
                     var41.setInt(-253635989 + 253635993, -122434001 + 122434002);
                     var41.setLong(-88299066 + 88299071, System.currentTimeMillis());
                     var41.executeUpdate();
                  }

                  var5.commit();
                  var26 = false;
               } catch (RuntimeException | Error | SQLException var35) {
                  try {
                     var5.rollback();
                  } catch (SQLException var28) {
                     var35.addSuppressed(var28);
                  }

                  throw var35;
               } finally {
                  if (var26) {
                     var5.setAutoCommit(((608113626 ^ 608113627) != 0));
                  }
               }

               var5.setAutoCommit((((231849130 ^ -231849129) + ((231849130 & -231849129) << 1)) != 0));
            } catch (SQLException var38) {
               throw new SqlStorageException(_str_29ad06(12, 1178384542), var38);
            }
         }
      }
   }

   private static Set<String> _native_api_55(String var0) {
      if ((9658 * 9659 & 1) != 0) {
         throw null;
      } else {
         Objects.requireNonNull(var0);
         LinkedHashSet var1 = new LinkedHashSet();

         try {
            LinkedHashSet var15;
            try (
               Connection var2 = _jvm_bridge_91();
               PreparedStatement var3 = var2.prepareStatement(_str_29ad06(13, 611627828));
            ) {
               int var10001 = (31003656 ^ -31003655) + ((31003656 & -31003655) << 1);
               String var7 = var0.replace(_str_29ad06(14, -1951500341), _str_29ad06(15, 1776667348))
                  .replace(_str_29ad06(16, -808242458), _str_29ad06(17, -1391786706))
                  .replace(_str_29ad06(18, 860126560), _str_29ad06(19, -1833205167));
               var3.setString(var10001, var7 + _str_29ad06(16, -808242458));

               try (ResultSet var4 = var3.executeQuery()) {
                  while (var4.next()) {
                     var1.add(var4.getString(-52266790 + 52266791));
                  }
               }

               var15 = var1;
            }

            return var15;
         } catch (SQLException var14) {
            throw new SqlStorageException(_str_29ad06(20, 1894877804), var14);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String _native_api_56(String var0, UnaryOperator<String> var1) {
      if ((8317 * 8318 & 1) != 0) {
         throw null;
      } else {
         Objects.requireNonNull(var1);
         String var2 = _jvm_bridge_92(var0);
         synchronized (_jvm_bridge_93()) {
            String var47;
            try (Connection var4 = _jvm_bridge_94()) {
               var4.setAutoCommit(((1627991046 ^ 1627991046) != 0));
               boolean var28 = false /* VF: Semaphore variable */;

               try {
                  var28 = true;
                  String var12 = _jvm_bridge_95() ? _str_29ad06(5, 1001463340) : _str_29ad06(21, -701881039);

                  try (PreparedStatement var5 = var4.prepareStatement(_str_29ad06(6, -1712660522) + var12)) {
                     var5.setString(-1317114618 ^ -1317114617, var2);
                     var5.setString((200964793 ^ -200964791) + ((200964793 & -200964791) << 1), var0);
                     var5.setBytes(1803225727 ^ 1803225724, new byte[(44696114 ^ -44696114) + ((44696114 & -44696114) << 1)]);
                     var5.setInt(-131685310 + 131685314, (235259070 ^ -235259069) + ((235259070 & -235259069) << 1));
                     var5.setLong(507963775 ^ 507963770, 0L);
                     var5.executeUpdate();
                  }

                  var12 = _jvm_bridge_96() ? _str_29ad06(9, -1554601573) : "";

                  String var44;
                  try (PreparedStatement var6 = var4.prepareStatement(_str_29ad06(1, -1299028259) + var12)) {
                     var6.setString((247219234 ^ -247219233) + ((247219234 & -247219233) << 1), var2);

                     try (ResultSet var7 = var6.executeQuery()) {
                        if (!var7.next() || !var0.equals(var7.getString((115253824 ^ -115253823) + ((115253824 & -115253823) << 1)))) {
                           throw new SQLException(_str_29ad06(22, -1268626809));
                        }

                        var44 = var7.getInt(-1999527883 ^ -1999527882) != 0 ? null : new String(var7.getBytes(959331642 ^ 959331640), StandardCharsets.UTF_8);
                     }
                  }

                  String var45 = var1.apply(var44);

                  try (PreparedStatement var46 = var4.prepareStatement(_str_29ad06(23, 442434218))) {
                     var46.setBytes(
                        (112638790 ^ -112638789) + ((112638790 & -112638789) << 1),
                        var45 == null ? new byte[(93678114 ^ -93678114) + ((93678114 & -93678114) << 1)] : var45.getBytes(StandardCharsets.UTF_8)
                     );
                     var46.setInt(
                        (65572888 ^ -65572886) + ((65572888 & -65572886) << 1),
                        var45 == null ? (252006293 ^ -252006292) + ((252006293 & -252006292) << 1) : 35578119 ^ 35578119
                     );
                     var46.setLong(-157659541 + 157659544, System.currentTimeMillis());
                     var46.setString(-263767110 + 263767114, var2);
                     var46.executeUpdate();
                  }

                  var4.commit();
                  var47 = var45;
                  var28 = false;
               } catch (RuntimeException | Error | SQLException var39) {
                  try {
                     var4.rollback();
                  } catch (SQLException var30) {
                     var39.addSuppressed(var30);
                  }

                  throw var39;
               } finally {
                  if (var28) {
                     var4.setAutoCommit((((218300817 ^ -218300816) + ((218300817 & -218300816) << 1)) != 0));
                  }
               }

               var4.setAutoCommit(((-1678637838 ^ -1678637837) != 0));
            } catch (SQLException var42) {
               throw new SqlStorageException(_str_29ad06(24, -107536397) + var0, var42);
            }

            return var47;
         }
      }
   }

   private static String _native_api_57(File var0) {
      switch ((9969 * 9970 & 1) != 0 ? -1237092356 : -242254098) {
         case -1237092356:
            throw null;
         case -242254098:
            Path var1 = _jvm_bridge_98(_jvm_bridge_97());
            Path var2 = var0.toPath().toAbsolutePath().normalize();
            switch (!var2.startsWith(var1) ? -2022639940 : -789508138) {
               case -2022639940:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)('\udcdc' ^ '\udc98'),
                           (char)(4122 ^ 4219),
                           (char)(13604 ^ 13648),
                           (char)('ꊥ' ^ 'ꋄ'),
                           (char)('荣' ^ '荃'),
                           (char)(15765 ^ 15857),
                           (char)('\udbc9' ^ '\udba6'),
                           (char)(23838 ^ 23933),
                           (char)(19145 ^ 19132),
                           (char)(10103 ^ 10010),
                           (char)('銎' ^ '鋫'),
                           (char)('螈' ^ '蟦'),
                           (char)('萌' ^ '葸'),
                           (char)(18888 ^ 18920),
                           (char)('뒻' ^ '듖'),
                           (char)('轎' ^ '輻'),
                           (char)('셑' ^ '섢'),
                           (char)(29499 ^ 29519),
                           (char)('蟱' ^ '蟑'),
                           (char)(4302 ^ 4285),
                           (char)('뇼' ^ '놈'),
                           (char)('蘷' ^ '虖'),
                           (char)('왇' ^ '옾'),
                           (char)('\ue122' ^ '\ue102'),
                           (char)(15299 ^ 15274),
                           (char)('賬' ^ '貂'),
                           (char)('讕' ^ '详'),
                           (char)(30226 ^ 30331),
                           (char)(23954 ^ 24054),
                           (char)(13589 ^ 13680),
                           (char)(22003 ^ 21971),
                           (char)(4901 ^ 4949),
                           (char)('萚' ^ '葶'),
                           (char)('\ueec8' ^ '\ueebd'),
                           (char)(13291 ^ 13196),
                           (char)('튰' ^ '틙'),
                           (char)('ꟁ' ^ 'ꞯ'),
                           (char)('껂' ^ '껢'),
                           (char)('ힴ' ^ 'ퟒ'),
                           (char)(25045 ^ 25018),
                           (char)('\ud9c3' ^ '\ud9af'),
                           (char)(4628 ^ 4720),
                           (char)('눔' ^ '뉱'),
                           (char)(8018 ^ 7968)
                        }
                     )
                  );
               case -789508138:
                  String var3 = var1.relativize(var2)
                     .toString()
                     .replace((char)((192419242 ^ -192419150) + ((192419242 & -192419150) << 1)), (char)(-161410139 + 161410186));
                  return _str_29ad06(25, 1607517649) + var3;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_58(File var0) {
      switch ((4683 * 4684 & 1) != 0 ? 436822996 : -533678581) {
         case -533678581:
            Boolean var1 = _jvm_bridge_100(_jvm_bridge_99(var0));

            return ((switch (var1 != null ? 688371175 : -625591921) {
               case -625591921 -> {
                  switch (_jvm_bridge_102(_jvm_bridge_101()) ? 265519835 : 363225669) {
                     case 265519835:
                        switch (var0.isFile() ? 1072595367 : -1106971241) {
                           case -1106971241:
                              break;
                           case 1072595367:
                              yield (25604937 ^ -25604936) + ((25604937 & -25604936) << 1);
                              switch (2061184502) {
                                 case 2061184502:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 363225669:
                        yield (126792702 ^ -126792702) + ((126792702 & -126792702) << 1);
                     default:
                        throw null;
                  }
               }
               case 688371175 -> {
                  yield var1;
                  switch (36251552) {
                     case 36251552:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 436822996:
            throw null;
         default:
            throw null;
      }
   }

   private static byte[] _native_api_59(File var0) {
      switch ((3765 * 3766 & 1) != 0 ? 1808066055 : -667113939) {
         case -667113939:
            String var1 = _jvm_bridge_103(var0);
            byte[] var2 = _jvm_bridge_104(var1);
            switch (var2 == null ? -1546524766 : -1312279969) {
               case -1546524766:
                  switch (_jvm_bridge_105(var1) == null ? 396324276 : -1984353997) {
                     case -1984353997:
                        break;
                     case 396324276:
                        switch (_jvm_bridge_107(_jvm_bridge_106()) ? 83334934 : 909867889) {
                           case 83334934:
                              switch (var0.isFile() ? -717367577 : 2109045811) {
                                 case -717367577:
                                    var2 = Files.readAllBytes(var0.toPath());
                                    _jvm_bridge_108(var1, var2);
                                    var2 = _jvm_bridge_109(var1);
                                    return var2;
                                 case 2109045811:
                                    return var2;
                                 default:
                                    throw null;
                              }
                           case 909867889:
                              return var2;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1312279969:
                  return var2;
               default:
                  throw null;
            }
         case 1808066055:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_60(File var0) {
      switch ((8552 * 8553 & 1) != 0 ? 2003252629 : 1365478106) {
         case 1365478106:
            byte[] var1 = _jvm_bridge_110(var0);

            return switch (var1 == null ? 444275587 : 1665617382) {
               case 444275587 -> {
                  yield null;
                  switch (1779125379) {
                     case 1779125379:
                     default:
                        throw null;
                  }
               }
               case 1665617382 -> new String(var1, StandardCharsets.UTF_8);
               default -> throw null;
            };
         case 2003252629:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_61(File var0, byte[] var1) {
      switch ((3620 * 3621 & 1) != 0 ? -189313054 : 56059862) {
         case -189313054:
            throw null;
         case 56059862:
            _jvm_bridge_112(_jvm_bridge_111(var0), var1);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_62(File var0, String var1) {
      switch ((4045 * 4046 & 1) != 0 ? 23471491 : 1479173322) {
         case 23471491:
            throw null;
         case 1479173322:
            _jvm_bridge_114(_jvm_bridge_113(var0), var1);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_63(File var0, String var1) {
      switch ((1923 * 1924 & 1) != 0 ? -1672990315 : -1520183786) {
         case -1672990315:
            throw null;
         case -1520183786:
            _jvm_bridge_115(var0);
            _jvm_bridge_118(_jvm_bridge_116(var0), _jvm_bridge_117(var1));
            return;
         default:
            throw null;
      }
   }

   private static String _native_api_64(String var0, String var1) {
      switch ((9772 * 9773 & 1) != 0 ? -2141845833 : -1573871515) {
         case -2141845833:
            throw null;
         case -1573871515:
            String var2 = Objects.toString(var1, "");
            return var2 + var0;
         default:
            throw null;
      }
   }

   private static UnaryOperator _jvm_bridge_65(String var0) {
      return var1 -> _native_api_64(var0, var1);
   }

   private static Connection _jvm_bridge_66(String var0) {
      return SqlStorage.open(var0);
   }

   private static boolean _jvm_bridge_67() {
      return _f_13f102();
   }

   private static Object _jvm_bridge_68() {
      return _f_bfd9fa();
   }

   private static boolean _jvm_bridge_69() {
      return _f_a6d9c7();
   }

   private static byte[] _jvm_bridge_70(String var0) {
      return readBytes(var0);
   }

   private static Connection _jvm_bridge_71() {
      return connection();
   }

   private static String _jvm_bridge_72(String var0) {
      return hash(var0);
   }

   private static Connection _jvm_bridge_73() {
      return connection();
   }

   private static String _jvm_bridge_74(String var0) {
      return hash(var0);
   }

   private static Boolean _jvm_bridge_75(String var0) {
      return state(var0);
   }

   private static Boolean _jvm_bridge_76(String var0) {
      return state(var0);
   }

   private static void _jvm_bridge_77(String var0) {
      delete(var0);
   }

   private static void _jvm_bridge_78(String var0, byte[] var1) {
      writeBytes(var0, var1);
   }

   private static boolean _jvm_bridge_79(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_80() {
      return SqlStorage.mysql();
   }

   private static Connection _jvm_bridge_81() {
      return connection();
   }

   private static String _jvm_bridge_82(String var0) {
      return hash(var0);
   }

   private static boolean _jvm_bridge_83(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_84(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_85() {
      return _f_8ac55e();
   }

   private static Connection _jvm_bridge_86() {
      return connection();
   }

   private static boolean _jvm_bridge_87() {
      return SqlStorage.mysql();
   }

   private static String _jvm_bridge_88(String var0) {
      return hash(var0);
   }

   private static String _jvm_bridge_89(String var0) {
      return hash(var0);
   }

   private static String _jvm_bridge_90(String var0) {
      return hash(var0);
   }

   private static Connection _jvm_bridge_91() {
      return connection();
   }

   private static String _jvm_bridge_92(String var0) {
      return hash(var0);
   }

   private static Object _jvm_bridge_93() {
      return _f_e91554();
   }

   private static Connection _jvm_bridge_94() {
      return connection();
   }

   private static boolean _jvm_bridge_95() {
      return SqlStorage.mysql();
   }

   private static boolean _jvm_bridge_96() {
      return SqlStorage.mysql();
   }

   private static SqlSettings _jvm_bridge_97() {
      return SqlStorage.settings();
   }

   private static Path _jvm_bridge_98(SqlSettings var0) {
      return var0.root();
   }

   private static String _jvm_bridge_99(File var0) {
      return key(var0);
   }

   private static Boolean _jvm_bridge_100(String var0) {
      return state(var0);
   }

   private static SqlSettings _jvm_bridge_101() {
      return SqlStorage.settings();
   }

   private static boolean _jvm_bridge_102(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static String _jvm_bridge_103(File var0) {
      return key(var0);
   }

   private static byte[] _jvm_bridge_104(String var0) {
      return readBytes(var0);
   }

   private static Boolean _jvm_bridge_105(String var0) {
      return state(var0);
   }

   private static SqlSettings _jvm_bridge_106() {
      return SqlStorage.settings();
   }

   private static boolean _jvm_bridge_107(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static boolean _jvm_bridge_108(String var0, byte[] var1) {
      return importBytes(var0, var1);
   }

   private static byte[] _jvm_bridge_109(String var0) {
      return readBytes(var0);
   }

   private static byte[] _jvm_bridge_110(File var0) {
      return readFile(var0);
   }

   private static String _jvm_bridge_111(File var0) {
      return key(var0);
   }

   private static void _jvm_bridge_112(String var0, byte[] var1) {
      writeBytes(var0, var1);
   }

   private static String _jvm_bridge_113(File var0) {
      return key(var0);
   }

   private static void _jvm_bridge_114(String var0, String var1) {
      write(var0, var1);
   }

   private static byte[] _jvm_bridge_115(File var0) {
      return readFile(var0);
   }

   private static String _jvm_bridge_116(File var0) {
      return key(var0);
   }

   private static UnaryOperator _jvm_bridge_117(String var0) {
      return _lambda_bridge_26(var0);
   }

   private static String _jvm_bridge_118(String var0, UnaryOperator var1) {
      return update(var0, var1);
   }
}
