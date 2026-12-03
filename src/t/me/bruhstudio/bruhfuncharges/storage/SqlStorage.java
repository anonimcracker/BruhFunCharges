package t.me.bruhstudio.bruhfuncharges.storage;

import java.io.File;
import java.io.PrintWriter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.sql.Statement;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.logging.Logger;
import javax.sql.DataSource;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.sqlopt.SqlPragmaHelper;

public final class SqlStorage {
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
   private static volatile SqlSettings settings;
   private static final ConcurrentMap<String, SqlStorage.Pool> pools = new ConcurrentHashMap<>();
   private static final ConcurrentMap<String, SqlDialect> dialects = new ConcurrentHashMap<>();
   private static final int MAX_CACHED_DATASETS = 128;
   private static final LinkedHashMap<SqlStorage.DatasetKey, String> datasetIds = new LinkedHashMap<>(16, 0.75F, true);
   private static String[] _c_cb6d68 = new String[37];
   private static byte[][] _b_32058e = new byte[37][];

   private static String datasetId(SqlSettings var0, File var1) {
      return _native_api_49(var0, var1);
   }

   private SqlStorage() {
   }

   public static SqlSettings settings() {
      return _native_api_50();
   }

   public static synchronized void install(SqlSettings var0) {
      _native_api_51(var0);
   }

   public static File file(String var0) {
      return _native_api_52(var0);
   }

   public static Connection open(File var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_53(var0));
   }

   public static Connection open(String var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_54(var0));
   }

   public static Connection openUrl(String var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_55(var0));
   }

   public static boolean mysql() {
      return _native_api_56();
   }

   public static String url(File var0) {
      return _native_api_57(var0);
   }

   public static String driver() {
      return _native_api_58();
   }

   public static String username() {
      return _native_api_59();
   }

   public static String password() {
      return _native_api_60();
   }

   static SqlDialect dialect(SqlSettings var0, File var1) {
      return _native_api_61(var0, var1);
   }

   public static Connection wrap(Connection var0, String var1) {
      return _native_api_62(var0, var1);
   }

   public static Connection wrap(Connection var0, File var1) {
      return _native_api_63(var0, var1);
   }

   public static File legacyFile(String var0) {
      return _native_api_64(var0);
   }

   public static <T> T configure(T var0) {
      return _native_api_65((T)var0);
   }

   static void set(Object var0, String var1, Class<?> var2, Object var3) throws Exception {
      _native_api_66(var0, var1, var2, var3);
   }

   static Throwable unwrap(Throwable var0) {
      return _native_api_67(var0);
   }

   public static DataSource source(File var0) {
      return _native_api_68(var0);
   }

   public static void close() {
      _native_api_69();
   }

   static Connection raw(SqlSettings var0, File var1) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_70(var0, var1));
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_6f9935();
   }

   private static Function _lambda_bridge_26(SqlSettings var0, File var1) {
      switch ((5343 * 5344 & 1) != 0 ? -1538114882 : -488081317) {
         case -1538114882:
            throw null;
         case -488081317:
            return _jvm_bridge_73(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_27(SqlSettings var0, String var1) {
      switch ((5894 * 5895 & 1) != 0 ? 154222655 : -472995623) {
         case -472995623:
            return _jvm_bridge_74(var0, var1);
         case 154222655:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_6f9935() {
   }

   private static LinkedHashMap _f_9cff6b() {
      return datasetIds;
   }

   private static LinkedHashMap _f_afd314() {
      return datasetIds;
   }

   private static LinkedHashMap _f_ad2cd9() {
      return datasetIds;
   }

   private static LinkedHashMap _f_2f86fc() {
      return datasetIds;
   }

   private static LinkedHashMap _f_96038e() {
      return datasetIds;
   }

   private static LinkedHashMap _f_f01b4f() {
      return datasetIds;
   }

   private static SqlSettings _f_422ce() {
      return settings;
   }

   private static SqlSettings _f_aa1e7d() {
      return settings;
   }

   private static SqlSettings _f_6185d4() {
      return settings;
   }

   private static ConcurrentMap _f_3a2a79() {
      return pools;
   }

   private static ConcurrentMap _f_5c22f8() {
      return dialects;
   }

   private static ConcurrentMap _f_fb096f() {
      return pools;
   }

   private static ConcurrentMap _f_10b50f() {
      return pools;
   }

   private static ConcurrentMap _f_6e898a() {
      return dialects;
   }

   private static LinkedHashMap _f_8033ac() {
      return datasetIds;
   }

   private static LinkedHashMap _f_e6ca5a() {
      return datasetIds;
   }

   private static String _str_c86243(int var0, int var1) {
      String var2 = _c_cb6d68[var0];
      switch (var2 != null ? 1138490792 : -368650300) {
         case -368650300:
            byte[] var3 = _b_32058e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               20, 75, 6, 31, 13, -67, -85, 117, 29, 29, 81, -82, 72, 21, -23, 54, 41, 1, 66, 118, 46, 65, -115, 73, -99, 85, -48, -13, -104, -109, -48, -70
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1926188663 : -648604996) {
                  case -1926188663:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (778749471) {
                        case 778749471:
                           continue;
                        default:
                           throw null;
                     }
                  case -648604996:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cb6d68[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1138490792:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_32058e[0] = new byte[]{-40, -24, 127, 93, -111, 9, -63, 56, -46, -82, 47, -75};
      _b_32058e[1] = new byte[]{-73, -89, 73, -61, -2, 93, -76, -16};
      _b_32058e[2] = new byte[]{56, 66, 26, 110, 26, -24};
      _b_32058e[3] = new byte[]{-94};
      _b_32058e[4] = new byte[]{-84, -114, -94};
      _b_32058e[5] = new byte[]{50, -95, 107, 74, 123, 94, -35, 48, 32, -1, 100};
      _b_32058e[6] = new byte[]{-60, 85, 51, -24, -115, -86, -99, -109, -50, 6, 98, 88, -56};
      _b_32058e[7] = new byte[]{35, 76, -119};
      _b_32058e[8] = new byte[]{-66, 92, -46, -82, -95, -86, 120, -64, -3, 15, -109};
      _b_32058e[9] = new byte[]{21, 111, -44, -20};
      _b_32058e[10] = new byte[]{80, 2, 81, 125, 28, -21, -32, 64};
      _b_32058e[11] = new byte[]{43, -25, 11, -109, 120, 20, -80};
      _b_32058e[12] = new byte[]{
         95,
         10,
         -24,
         53,
         96,
         -16,
         95,
         91,
         36,
         106,
         -126,
         -87,
         113,
         100,
         57,
         49,
         16,
         75,
         -95,
         80,
         82,
         22,
         47,
         99,
         -92,
         21,
         59,
         -34,
         -25,
         -46,
         32,
         -108,
         99,
         27,
         -92,
         36,
         120,
         -20,
         78,
         87,
         106,
         25,
         -73,
         -124,
         37,
         80,
         75,
         27,
         95,
         73,
         -92,
         88,
         69
      };
      _b_32058e[13] = new byte[]{
         2,
         -101,
         -96,
         87,
         61,
         97,
         23,
         57,
         121,
         -5,
         -54,
         -53,
         44,
         -11,
         113,
         83,
         77,
         -47,
         -5,
         60,
         11,
         -124,
         34,
         19,
         -7,
         -119,
         110,
         -87,
         -4,
         86,
         118,
         -26,
         55,
         -105,
         -94,
         22,
         45,
         105,
         21,
         61,
         121,
         -50,
         -12,
         -21,
         104,
         -59,
         81
      };
      _b_32058e[14] = new byte[]{108, -120, 97, -45, 118, 121, -37, -90, 112, -41};
   }

   private static void _str_chunk_1() {
      _b_32058e[15] = new byte[]{121, -29, 41, 49, 119, 18, -109, 68, 113, -68};
      _b_32058e[16] = new byte[]{93, 1, 31, -103, 69, -5, -80, -46, 85, 113, 80, 13, 1, 73, -54, -107, 126, 75};
      _b_32058e[17] = new byte[]{10, -49, -58, -22, 19, 57, 109, -69, 17, -111, -128};
      _b_32058e[18] = new byte[]{19, -121, -113, 113, 24, 103, 37, 60, 6, -58, -56};
      _b_32058e[19] = new byte[]{107, -108, 119, -51, 96, 127, -57, -121, 100, -54, 4, 94, 43, -61, -65, -64, 95, -34};
      _b_32058e[20] = new byte[]{-84, 56, 61, 47, -81, -59, -115, 101, -93, 102, 87, -73, -17, 102};
      _b_32058e[21] = new byte[]{-7, 39, -22, -121, -4, -38, 93, -53, -32, 96, -96, 26, -72, 72, 24, -128, -46, 103, -81, -39};
      _b_32058e[22] = new byte[]{61, 88, -110, -17, 51, -89, 46, -104, 46, 6, -44, 120, 103, 23};
      _b_32058e[23] = new byte[]{-41, -103, -110, 69, -36, 114, 7, 11, -53, -49, -59, -48, -107, -57};
      _b_32058e[24] = new byte[]{
         82,
         92,
         65,
         -123,
         103,
         -65,
         -94,
         -30,
         119,
         5,
         30,
         51,
         42,
         22,
         -78,
         -89,
         12,
         36,
         58,
         -50,
         11,
         84,
         -53,
         -45,
         -10,
         70,
         -102,
         115,
         -12,
         -118,
         -105,
         110,
         97,
         82,
         64,
         -121
      };
      _b_32058e[25] = new byte[]{-106, -36, 54, 10, -110, 57, -6, 69, -70, -85, 89, -93, -18, -71, -11, 1, -108, -79, 71, 25, -51, -76, -52, 43, 127};
      _b_32058e[26] = new byte[]{-54, 110, -3, 104, -50, -117, 49, 47, -4, 31, -103, -16, -89, 14, 12, 107, -56, 18, -99, 123, -9, 119, 123};
      _b_32058e[27] = new byte[]{-6, 55, -124, -42, -2, -46, 72, -120, -38, 93, -15, 72, -124, 84, 68, -41, -30, 92, -68, -66, -59, 35, 2};
      _b_32058e[28] = new byte[]{-27, 30, 76, 55, -31, -5, -128, 124, -45, 104, 63, -88, -114, 124, -67, 50, -19, 127, 58, 36, -64, 8};
      _b_32058e[29] = new byte[]{122, -17, 59, -68, 79, 12, -40, -41, 64, -67, 108, 67, 6, -65, -44, -99, 109, -93, 100, -55, 102, -32, -2};
   }

   private static void _str_chunk_2() {
      _b_32058e[30] = new byte[]{-108, -89, -5, -64, -52, 87, 86, -83, -40};
      _b_32058e[31] = new byte[]{58, 90, -51, 115, 96, -71, 107, 21, 124, 87, -105, -61, 60, 21};
      _b_32058e[32] = new byte[]{-50, -56, -122, -111, -49, 58, 127, -5, -57, -117, -64, 46, -114, -98, 105, -88, -67, -123, -41, -8, -10, -42, 11, -53};
      _b_32058e[33] = new byte[]{50, 54, 74, 46, 104, -46, -15, 70, 102};
      _b_32058e[34] = new byte[]{3, 89, 36, 88, 85, -94, -118};
      _b_32058e[35] = new byte[]{-13, -91, -21, -2, -2};
      _b_32058e[36] = new byte[]{47, -47, -92, 105, 54, 38};
   }

   private static String _native_api_49(SqlSettings var0, File var1) {
      if ((2511 * 2512 & 1) != 0) {
         throw null;
      } else {
         SqlStorage.DatasetKey var2 = new SqlStorage.DatasetKey(_jvm_bridge_75(var0), var1.toPath().toAbsolutePath().normalize());
         synchronized (_jvm_bridge_76()) {
            String var4 = (String)_jvm_bridge_77().get(var2);
            if (var4 != null) {
               return var4;
            }
         }

         String var3 = _jvm_bridge_78(var0, var1);
         synchronized (_jvm_bridge_79()) {
            _jvm_bridge_80().put(var2, var3);
            if (_jvm_bridge_81().size() > (-346911104 ^ -346911232)) {
               Iterator var5 = _jvm_bridge_82().keySet().iterator();
               var5.next();
               var5.remove();
            }

            return var3;
         }
      }
   }

   private static SqlSettings _native_api_50() {
      if ((4126 * 4127 & 1) != 0) {
         throw null;
      } else {
         SqlSettings var0 = _jvm_bridge_83();
         if (var0 == null) {
            synchronized (SqlStorage.class) {
               if (_jvm_bridge_84() == null) {
                  settings = _jvm_bridge_85(JavaPlugin.getProvidingPlugin(SqlStorage.class));
               }

               var0 = _jvm_bridge_86();
            }
         }

         return var0;
      }
   }

   private static void _native_api_51(SqlSettings var0) {
      switch ((4304 * 4305 & 1) != 0 ? 61349315 : 726489909) {
         case 61349315:
            throw null;
         case 726489909:
            _jvm_bridge_87();
            settings = Objects.requireNonNull(var0);
            return;
         default:
            throw null;
      }
   }

   private static File _native_api_52(String var0) {
      switch ((163 * 164 & 1) != 0 ? -643717041 : 1095107859) {
         case -643717041:
            throw null;
         case 1095107859:
            return _jvm_bridge_89(_jvm_bridge_88()).resolve(var0).toFile();
         default:
            throw null;
      }
   }

   private static Connection _native_api_53(File var0) {
      if ((5299 * 5300 & 1) != 0) {
         throw null;
      } else {
         SqlSettings var1 = _jvm_bridge_90();
         String var2 = _jvm_bridge_91(var1, var0);

         try {
            return _jvm_bridge_94((SqlStorage.Pool)_jvm_bridge_92().computeIfAbsent(var2, _jvm_bridge_93(var1, var0)));
         } catch (SqlStorageException var6) {
            if (_jvm_bridge_95(var6) instanceof SQLException var4) {
               throw var4;
            } else {
               throw var6;
            }
         }
      }
   }

   private static Connection _native_api_54(String var0) {
      switch ((9376 * 9377 & 1) != 0 ? 1609653074 : 382266364) {
         case 382266364:
            return _jvm_bridge_97(_jvm_bridge_96(var0));
         case 1609653074:
            throw null;
         default:
            throw null;
      }
   }

   private static Connection _native_api_55(String var0) {
      switch ((4710 * 4711 & 1) != 0 ? 387860742 : 1298455106) {
         case 387860742:
            throw null;
         case 1298455106:
            return _jvm_bridge_99(_jvm_bridge_98(var0));
         default:
            throw null;
      }
   }

   private static boolean _native_api_56() {
      switch ((2541 * 2542 & 1) != 0 ? 1401509289 : -1664685393) {
         case -1664685393:
            return _jvm_bridge_101(_jvm_bridge_100());
         case 1401509289:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_57(File var0) {
      switch ((166 * 167 & 1) != 0 ? -1579775846 : -1535727505) {
         case -1579775846:
            throw null;
         case -1535727505:
            return _jvm_bridge_103(_jvm_bridge_102(), var0);
         default:
            throw null;
      }
   }

   private static String _native_api_58() {
      switch ((413 * 414 & 1) != 0 ? 1441421137 : 1559441781) {
         case 1441421137:
            throw null;
         case 1559441781:
            return _jvm_bridge_105(_jvm_bridge_104());
         default:
            throw null;
      }
   }

   private static String _native_api_59() {
      switch ((7469 * 7470 & 1) != 0 ? 1623731651 : -1456583561) {
         case -1456583561:
            return _jvm_bridge_107(_jvm_bridge_106());
         case 1623731651:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_60() {
      switch ((6447 * 6448 & 1) != 0 ? -1412372925 : -901652212) {
         case -1412372925:
            throw null;
         case -901652212:
            return _jvm_bridge_109(_jvm_bridge_108());
         default:
            throw null;
      }
   }

   private static SqlDialect _native_api_61(SqlSettings var0, File var1) {
      if ((3870 * 3871 & 1) != 0) {
         throw null;
      } else {
         String var2 = _jvm_bridge_110(var0, var1);
         String var5 = _jvm_bridge_111(var0);
         String var3 = var5 + var2 + new String(new char[]{(char)(5548 ^ 5619)});
         if (var3.length() > (-1195160913 ^ -1195160957)) {
            try {
               String var10000 = var3.substring(
                  (239837218 ^ -239837218) + ((239837218 & -239837218) << 1), (155132550 ^ -155132523) + ((155132550 & -155132523) << 1)
               );
               String var6 = HexFormat.of()
                  .formatHex(
                     MessageDigest.getInstance(
                           new String(
                              new char[]{
                                 (char)('軙' ^ '躊'),
                                 (char)(31456 ^ 31400),
                                 (char)(19524 ^ 19461),
                                 (char)(5088 ^ 5069),
                                 (char)(29922 ^ 29904),
                                 (char)('ꠘ' ^ '\ua82d'),
                                 (char)(19603 ^ 19621)
                              }
                           )
                        )
                        .digest(var3.getBytes(StandardCharsets.UTF_8)),
                     681947201 ^ 681947201,
                     370949175 ^ 370949168
                  );
               var5 = var10000;
               var3 = var5 + new String(new char[]{(char)(6128 ^ 6063)}) + var6 + new String(new char[]{(char)('\ued8f' ^ '\uedd0')});
            } catch (Exception var7) {
               throw new IllegalStateException(var7);
            }
         }

         return (SqlDialect)_jvm_bridge_112().computeIfAbsent(var2, _jvm_bridge_113(var0, var3));
      }
   }

   private static Connection _native_api_62(Connection var0, String var1) {
      switch ((7598 * 7599 & 1) != 0 ? -337178818 : 1481110914) {
         case -337178818:
            throw null;
         case 1481110914:
            return _jvm_bridge_117(_jvm_bridge_116(_jvm_bridge_114(), _jvm_bridge_115(var1)), var0);
         default:
            throw null;
      }
   }

   private static Connection _native_api_63(Connection var0, File var1) {
      switch ((2632 * 2633 & 1) != 0 ? 830920289 : -1262162490) {
         case -1262162490:
            return _jvm_bridge_120(_jvm_bridge_119(_jvm_bridge_118(), var1), var0);
         case 830920289:
            throw null;
         default:
            throw null;
      }
   }

   private static File _native_api_64(String var0) {
      switch ((7852 * 7853 & 1) != 0 ? -1546324667 : -669592618) {
         case -1546324667:
            throw null;
         case -669592618:
            label248: {
               String var1 = Objects.toString(var0, "");

               var1_1 = switch (var1.startsWith(_str_c86243(0, 555468710)) ? 2006978213 : 46368894) {
                  case 46368894 -> {
                     switch (var1.startsWith(_str_c86243(1, -1087534903)) ? 289526216 : 710640178) {
                        case 289526216:
                           String var11 = var1.substring((129962261 ^ -129962253) + ((129962261 & -129962253) << 1))
                              .replaceFirst(_str_c86243(2, 494235506), "")
                              .split(_str_c86243(3, -71428211), -69646673 + 69646675)[-84380662 + 84380662];
                           yield var11 + _str_c86243(4, 1506189718);
                           switch (1369680747) {
                              case 1369680747:
                              default:
                                 throw null;
                           }
                        case 710640178:
                           switch (!var1.startsWith(_str_c86243(5, 906989132)) ? 1006936494 : -1014742903) {
                              case 1006936494:
                                 switch (var1.startsWith(_str_c86243(6, -1806206278)) ? -434218682 : -1424618279) {
                                    case -1424618279:
                                    case -434218682:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -1014742903:
                                 String var10000;
                                 int var2 = var1.indexOf(
                                    (145018228 ^ -145018181) + ((145018228 & -145018181) << 1),
                                    var1.indexOf(_str_c86243(7, 1923098637)) + -129516333 + 129516336
                                 );
                                 label158:
                                 switch (var2 < 0 ? -2128084338 : -638368073) {
                                    case -2128084338:
                                       var10000 = _str_c86243(8, -794790194);
                                       switch (1444748942) {
                                          case 1444748942:
                                             break label158;
                                          default:
                                             throw null;
                                       }
                                    case -638368073:
                                       String var7 = var1.substring(var2 + -62041658 + 62041659)
                                          .split(_str_c86243(9, -1360454822), (2759657 ^ -2759655) + ((2759657 & -2759655) << 1))[-181235362 + 181235362];
                                       var10000 = var7 + _str_c86243(4, 1506189718);
                                       break;
                                    default:
                                       throw null;
                                 }

                                 yield var10000;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  case 2006978213 -> {
                     yield var1.substring(-1117219493 ^ -1117219497);
                     switch (-536702683) {
                        case -536702683:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               };
               var1 = switch (!var1.isBlank() ? -480477694 : -1788958520) {
                  case -480477694 -> {
                     switch (var1.equals(_str_c86243(10, 254944382)) ? -1162250859 : -1339896490) {
                        case -1339896490:
                           Path var8 = Path.of(var1).normalize();
                           switch (var8.isAbsolute() ? -2054435895 : -369170179) {
                              case -2054435895:
                                 return var8.toFile();
                              case -369170179:
                                 Path var3 = _jvm_bridge_122(_jvm_bridge_121()).toAbsolutePath().normalize();
                                 Path var4 = Path.of("").toAbsolutePath().normalize();
                                 switch (var3.startsWith(var4) ? -1197839670 : 1433634573) {
                                    case -1197839670:
                                       Path var5 = var4.relativize(var3);
                                       label144:
                                       switch (!var5.toString().isEmpty() ? 2035941867 : 849360886) {
                                          case 849360886:
                                             break;
                                          case 2035941867:
                                             switch (var8.startsWith(var5) ? 25602426 : -63874362) {
                                                case -63874362:
                                                   break label144;
                                                case 25602426:
                                                   return var3.resolve(var5.relativize(var8)).normalize().toFile();
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 1433634573:
                                       Path var9 = var3.getParent();
                                       switch (var9 != null ? -680528748 : -1161869362) {
                                          case -680528748:
                                             label133:
                                             switch (var9.getFileName() != null ? 1370638186 : 247135054) {
                                                case 247135054:
                                                   break;
                                                case 1370638186:
                                                   switch (var3.getFileName() != null ? 1160151589 : 1952247766) {
                                                      case 1160151589:
                                                         String var12 = var9.getFileName().toString();
                                                         String[] var10001 = new String[-208539066 + 208539067];
                                                         var10001[-54209991 + 54209991] = var3.getFileName().toString();
                                                         Path var6 = Path.of(var12, var10001);
                                                         switch (var8.startsWith(var6) ? -708362369 : -2133088233) {
                                                            case -2133088233:
                                                               switch (var8.getNameCount() > -166567218 + 166567219 ? -481593327 : 1339717539) {
                                                                  case -481593327:
                                                                     switch (var8.getName(-115396777 + 115396777)
                                                                           .toString()
                                                                           .equalsIgnoreCase(var9.getFileName().toString())
                                                                        ? -685765073
                                                                        : -1509108362) {
                                                                        case -1509108362:
                                                                           break label133;
                                                                        case -685765073:
                                                                           throw new IllegalArgumentException(_str_c86243(12, 1266820121));
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  case 1339717539:
                                                                     break label133;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case -708362369:
                                                               return var3.resolve(var6.relativize(var8)).normalize().toFile();
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1952247766:
                                                         break label133;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case -1161869362:
                                             Path var10 = var3.resolve(var8).normalize();
                                             switch (!var10.startsWith(var3) ? 1268391934 : 1736181813) {
                                                case 1268391934:
                                                   throw new IllegalArgumentException(_str_c86243(13, 701150532));
                                                case 1736181813:
                                                   return var10.toFile();
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -1162250859:
                           break;
                        default:
                           throw null;
                     }
                  }
                  case -1788958520 -> _str_c86243(11, -310784677);
                  default -> throw null;
               };
            }
         default:
            throw null;
      }
   }

   private static <T> T _native_api_65(T var0) {
      if ((4206 * 4207 & 1) != 0) {
         throw null;
      } else {
         try {
            String var1 = (String)var0.getClass().getMethod(_str_c86243(14, -2045532641)).invoke(var0);
            File var2 = _jvm_bridge_123(var1);
            SqlSettings var3 = _jvm_bridge_124();
            if (!_jvm_bridge_125(var3)) {
               Files.createDirectories(_jvm_bridge_126(var3, var2).getParent());
            }

            _jvm_bridge_128(var0, _str_c86243(15, 1683737886), String.class, _jvm_bridge_127(var3, var2));
            _jvm_bridge_130(var0, _str_c86243(16, -1033031878), String.class, _jvm_bridge_129(var3));
            _jvm_bridge_133(var0, _str_c86243(17, -1598758547), String.class, _jvm_bridge_131(var3) ? _jvm_bridge_132(var3) : "");
            _jvm_bridge_136(var0, _str_c86243(18, 1056811380), String.class, _jvm_bridge_134(var3) ? _jvm_bridge_135(var3) : "");
            _jvm_bridge_139(var0, _str_c86243(19, -1627014644), int.class, _jvm_bridge_137(var3) ? _jvm_bridge_138(var3) : -1414154288 ^ -1414154287);
            _jvm_bridge_140(var0, _str_c86243(20, 2102335179), int.class, -96926532 + 96926533);
            _jvm_bridge_142(var0, _str_c86243(21, -610793058), long.class, _jvm_bridge_141(var3));
            _jvm_bridge_144(var0, _str_c86243(22, -1176471974), long.class, _jvm_bridge_143(var3));
            _jvm_bridge_146(var0, _str_c86243(23, 400603056), long.class, _jvm_bridge_145(var3));
            return (T)var0;
         } catch (Exception var4) {
            throw new SqlStorageException(_str_c86243(24, -198609403), _jvm_bridge_147(var4));
         }
      }
   }

   private static void _native_api_66(Object var0, String var1, Class<?> var2, Object var3) {
      switch ((3360 * 3361 & 1) != 0 ? 1616627401 : -2038649334) {
         case -2038649334:
            Class var10000 = var0.getClass();
            Class[] var10002 = new Class[(58776352 ^ -58776351) + ((58776352 & -58776351) << 1)];
            var10002[-100374564 + 100374564] = var2;
            Method var4 = var10000.getMethod(var1, var10002);
            Object[] var5 = new Object[-1066716293 ^ -1066716294];
            var5[1172794328 ^ 1172794328] = var3;
            var4.invoke(var0, var5);
            return;
         case 1616627401:
            throw null;
         default:
            throw null;
      }
   }

   private static Throwable _native_api_67(Throwable var0) {
      switch ((7380 * 7381 & 1) != 0 ? -1919585439 : -1904848883) {
         case -1919585439:
            throw null;
         case -1904848883:
            return switch (var0 instanceof InvocationTargetException ? -905523845 : -162281798) {
               case -905523845 -> {
                  InvocationTargetException var1 = (InvocationTargetException)var0;
                  switch (var1.getCause() != null ? 978992045 : 552408191) {
                     case 552408191:
                        break;
                     case 978992045:
                        yield var1.getCause();
                        switch (684708742) {
                           case 684708742:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -162281798 -> var0;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static DataSource _native_api_68(final File var0) {
      switch ((5226 * 5227 & 1) != 0 ? 2096488295 : 1856452921) {
         case 1856452921:
            return new DataSource() {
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
               private static String[] _c_df1851;
               private static byte[][] _b_6faea6;

               @Override
               public Connection getConnection() throws SQLException {
                  return this._native_api_15();
               }

               @Override
               public Connection getConnection(String var1, String var2) throws SQLException {
                  return this._native_api_16(var1, var2);
               }

               @Override
               public PrintWriter getLogWriter() {
                  return this._native_api_17();
               }

               @Override
               public void setLogWriter(PrintWriter var1) {
                  this._native_api_18(var1);
               }

               @Override
               public void setLoginTimeout(int var1) {
                  this._native_api_19(var1);
               }

               @Override
               public int getLoginTimeout() {
                  return this._native_api_20();
               }

               @Override
               public Logger getParentLogger() {
                  return this._native_api_21();
               }

               @Override
               public <T> T unwrap(Class<T> var1) throws SQLException {
                  return this._native_api_22(var1);
               }

               @Override
               public boolean isWrapperFor(Class<?> var1) {
                  return this._native_api_23(var1);
               }

               private static void _sec_ea32a0() {
               }

               static {
                  _native_clinit_24();
               }

               private static String _str_c48f4c(int var0x, int var1) {
                  String var2 = _c_df1851[var0x];
                  switch (var2 != null ? 275971177 : 190843929) {
                     case 190843929:
                        byte[] var3 = _b_6faea6[var0x];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           37,
                           -41,
                           -51,
                           -7,
                           12,
                           -75,
                           8,
                           81,
                           -52,
                           -90,
                           -14,
                           67,
                           -53,
                           -110,
                           32,
                           94,
                           92,
                           41,
                           -117,
                           54,
                           -2,
                           -60,
                           127,
                           30,
                           -97,
                           50,
                           57,
                           6,
                           -30,
                           -58,
                           -30,
                           -71
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? 1294069837 : -96019116) {
                              case -96019116:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_df1851[var0x] = var7;
                                 return var7;
                              case 1294069837:
                                 var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (-799942148) {
                                    case -799942148:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case 275971177:
                        return var2;
                     default:
                        throw null;
                  }
               }

               private static void _str_chunk_0() {
                  _b_6faea6[0] = new byte[]{59, -108, -16, -86, 81, -29, 62, 14, -99, -66, -62, 17, -113, -64};
                  _b_6faea6[1] = new byte[]{
                     -99, -122, -42, 56, -84, -32, 71, -112, 116, -30, -8, -116, 111, -53, 59, -113, -86, 127, -123, -9, 68, -127, 98, -45
                  };
                  _b_6faea6[2] = new byte[]{56, 14, -120, -122, 82, 126, 91, 44, -116};
                  _b_6faea6[3] = new byte[]{120, 36, -87, 113, 30, 75, 111};
                  _b_6faea6[4] = new byte[]{-53, 0, 42, -42, -10};
                  _b_6faea6[5] = new byte[]{39, 121, -11, -80, 14, 26};
               }

               private Connection _native_api_15() {
                  switch ((5474 * 5475 & 1) != 0 ? 1072684506 : 634405560) {
                     case 634405560:
                        return _jvm_bridge_25(var0);
                     case 1072684506:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private Connection _native_api_16(String var1, String var2) {
                  switch ((4394 * 4395 & 1) != 0 ? -175275550 : -236515947) {
                     case -236515947:
                        return _jvm_bridge_26(this);
                     case -175275550:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private PrintWriter _native_api_17() {
                  switch ((3309 * 3310 & 1) != 0 ? -312435289 : -1955071238) {
                     case -1955071238:
                        return null;
                     case -312435289:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private void _native_api_18(PrintWriter var1) {
               }

               private void _native_api_19(int var1) {
               }

               private int _native_api_20() {
                  switch ((8590 * 8591 & 1) != 0 ? -258599937 : 680521858) {
                     case -258599937:
                        throw null;
                     case 680521858:
                        return (int)(_jvm_bridge_28(_jvm_bridge_27()) / (-134127775218431575L ^ -134127775218431423L));
                     default:
                        throw null;
                  }
               }

               private Logger _native_api_21() {
                  switch ((3230 * 3231 & 1) != 0 ? 2066060451 : 1290323693) {
                     case 1290323693:
                        return Logger.getLogger(
                           new String(
                              new char[]{
                                 (char)(6312 ^ 6378),
                                 (char)('鐷' ^ '鑅'),
                                 (char)(26205 ^ 26152),
                                 (char)(25701 ^ 25613),
                                 (char)(14285 ^ 14219),
                                 (char)('븀' ^ '빵'),
                                 (char)('픈' ^ '핦'),
                                 (char)(20901 ^ 20966),
                                 (char)('맲' ^ '릚'),
                                 (char)(22496 ^ 22401),
                                 (char)(23289 ^ 23179),
                                 (char)(26756 ^ 26851),
                                 (char)('뺂' ^ '뻧'),
                                 (char)(23287 ^ 23172),
                                 (char)('ꨀ' ^ 'ꨭ'),
                                 (char)('\udffa' ^ '\udfa9'),
                                 (char)('곹' ^ '겨'),
                                 (char)('肐' ^ '胜')
                              }
                           )
                        );
                     case 2066060451:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private <T> T _native_api_22(Class<T> var1) {
                  switch ((18 * 19 & 1) != 0 ? -1141746963 : 207325918) {
                     case -1141746963:
                        throw null;
                     case 207325918:
                        switch (var1.isInstance(this) ? -64453687 : -780031675) {
                           case -780031675:
                              throw new SQLException(
                                 new String(
                                    new char[]{
                                       (char)('ꜧ' ^ 'ꝲ'),
                                       (char)('馨' ^ '駆'),
                                       (char)('骯' ^ '髜'),
                                       (char)(12542 ^ 12427),
                                       (char)('邾' ^ '郎'),
                                       (char)('鐍' ^ '鑽'),
                                       (char)('\ue23a' ^ '\ue255'),
                                       (char)('ꎸ' ^ 'ꏊ'),
                                       (char)('뢺' ^ '룎'),
                                       (char)('왖' ^ '옳'),
                                       (char)('\ue318' ^ '\ue37c'),
                                       (char)('鞩' ^ '鞉'),
                                       (char)(27687 ^ 27728),
                                       (char)(26854 ^ 26772),
                                       (char)('렁' ^ '론'),
                                       (char)(11631 ^ 11551),
                                       (char)('꩒' ^ 'ꨢ'),
                                       (char)(28440 ^ 28541),
                                       (char)('렷' ^ '롅')
                                    }
                                 )
                              );
                           case -64453687:
                              return (T)var1.cast(this);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }

               private boolean _native_api_23(Class<?> var1) {
                  switch ((6795 * 6796 & 1) != 0 ? -285974131 : 1649391887) {
                     case -285974131:
                        throw null;
                     case 1649391887:
                        return var1.isInstance(this);
                     default:
                        throw null;
                  }
               }

               private static void _native_clinit_24() {
                  _c_df1851 = new String[6];
                  _b_6faea6 = new byte[6][];
                  _str_chunk_0();
                  _sec_ea32a0();
               }

               private static Connection _jvm_bridge_25(File var0x) {
                  return SqlStorage.open(var0x);
               }

               private static Connection _jvm_bridge_26(DataSource var0x) {
                  return var0x.getConnection();
               }

               private static SqlSettings _jvm_bridge_27() {
                  return SqlStorage.settings();
               }

               private static long _jvm_bridge_28(SqlSettings var0x) {
                  return var0x.connectionTimeout();
               }
            };
         case 2096488295:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_69() {
      if ((4794 * 4795 & 1) != 0) {
         throw null;
      } else {
         for (SqlStorage.Pool var1 : _jvm_bridge_148().values()) {
            _jvm_bridge_149(var1);
         }

         _jvm_bridge_150().clear();
         _jvm_bridge_151().clear();
         synchronized (_jvm_bridge_152()) {
            _jvm_bridge_153().clear();
         }

         _jvm_bridge_154();
      }
   }

   private static Connection _native_api_70(SqlSettings var0, File var1) {
      if ((7720 * 7721 & 1) != 0) {
         throw null;
      } else {
         try {
            _jvm_bridge_155(var0, var1);
            if (!_jvm_bridge_156(var0)) {
               Files.createDirectories(_jvm_bridge_157(var0, var1).getParent());
            }

            Driver var2 = (Driver)Class.forName(_jvm_bridge_158(var0), ((-836728396 ^ -836728395) != 0), SqlStorage.class.getClassLoader())
               .getDeclaredConstructor()
               .newInstance();
            Connection var3 = var2.connect(_jvm_bridge_159(var0, var1), _jvm_bridge_160(var0));
            if (var3 == null) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)('\uec70' ^ '\uec3a'),
                        (char)(7298 ^ 7366),
                        (char)(5751 ^ 5685),
                        (char)('鵥' ^ '鴦'),
                        (char)(23801 ^ 23769),
                        (char)('쀾' ^ '쁚'),
                        (char)(28250 ^ 28200),
                        (char)(12109 ^ 12068),
                        (char)(6960 ^ 6982),
                        (char)('雟' ^ '隺'),
                        (char)('썰' ^ '쌂'),
                        (char)(32506 ^ 32474),
                        (char)('鏥' ^ '鎗'),
                        (char)('頜' ^ '项'),
                        (char)(13475 ^ 13513),
                        (char)('餝' ^ '饸'),
                        (char)('鷷' ^ '鶔'),
                        (char)(28374 ^ 28322),
                        (char)(7495 ^ 7458),
                        (char)(24133 ^ 24097),
                        (char)('셽' ^ '셝'),
                        (char)(14329 ^ 14234),
                        (char)('鯃' ^ '鮬'),
                        (char)(14014 ^ 14032),
                        (char)(21583 ^ 21545),
                        (char)('쬿' ^ '쭖'),
                        (char)(20880 ^ 20983),
                        (char)('蟷' ^ '螂'),
                        (char)(11851 ^ 11833),
                        (char)(6596 ^ 6561),
                        (char)('갑' ^ '걵'),
                        (char)(28063 ^ 28095),
                        (char)('ꢺ' ^ '꣘'),
                        (char)(29044 ^ 28949),
                        (char)(5603 ^ 5504),
                        (char)('뤳' ^ '류'),
                        (char)(19028 ^ 18993),
                        (char)('쬅' ^ '쭫'),
                        (char)(9554 ^ 9526)
                     }
                  )
               );
            } else {
               if (!_jvm_bridge_161(var0)) {
                  try (Statement var4 = var3.createStatement()) {
                     var4.execute(_str_c86243(25, 1383187922));
                     var4.execute(_str_c86243(26, 817526670));
                     var4.execute(_str_c86243(27, -1899811138));
                     var4.execute(_str_c86243(28, 1862993825));
                  }
               }

               try {
                  _jvm_bridge_162(var0, var1, var3);
                  _jvm_bridge_163(var0, var1);
               } catch (RuntimeException | Error | SQLException var9) {
                  var3.close();
                  throw var9;
               }

               return var3;
            }
         } catch (SQLException var11) {
            throw var11;
         } catch (Exception var12) {
            String var7 = _jvm_bridge_164(var0);
            throw new SQLException(_str_c86243(29, -850148051) + var7 + _str_c86243(30, -1415804768), var12);
         }
      }
   }

   private static SqlDialect _native_api_71(SqlSettings var0, String var1, String var2) {
      switch ((6115 * 6116 & 1) != 0 ? 2003457583 : -1868883879) {
         case -1868883879:
            return new SqlDialect(_jvm_bridge_165(var0), var1);
         case 2003457583:
            throw null;
         default:
            throw null;
      }
   }

   private static SqlStorage.Pool _native_api_72(SqlSettings var0, File var1, String var2) {
      switch ((948 * 949 & 1) != 0 ? 1372198600 : -1713527463) {
         case -1713527463:
            return new SqlStorage.Pool(var0, var1);
         case 1372198600:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_73(SqlSettings var0, File var1) {
      return var2 -> _native_api_72(var0, var1, var2);
   }

   private static Function _jvm_bridge_74(SqlSettings var0, String var1) {
      return var2 -> _native_api_71(var0, var1, var2);
   }

   private static Path _jvm_bridge_75(SqlSettings var0) {
      return var0.root();
   }

   private static LinkedHashMap _jvm_bridge_76() {
      return _f_9cff6b();
   }

   private static LinkedHashMap _jvm_bridge_77() {
      return _f_afd314();
   }

   private static String _jvm_bridge_78(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static LinkedHashMap _jvm_bridge_79() {
      return _f_ad2cd9();
   }

   private static LinkedHashMap _jvm_bridge_80() {
      return _f_2f86fc();
   }

   private static LinkedHashMap _jvm_bridge_81() {
      return _f_96038e();
   }

   private static LinkedHashMap _jvm_bridge_82() {
      return _f_f01b4f();
   }

   private static SqlSettings _jvm_bridge_83() {
      return _f_422ce();
   }

   private static SqlSettings _jvm_bridge_84() {
      return _f_aa1e7d();
   }

   private static SqlSettings _jvm_bridge_85(JavaPlugin var0) {
      return SqlSettings.load(var0);
   }

   private static SqlSettings _jvm_bridge_86() {
      return _f_6185d4();
   }

   private static void _jvm_bridge_87() {
      close();
   }

   private static SqlSettings _jvm_bridge_88() {
      return settings();
   }

   private static Path _jvm_bridge_89(SqlSettings var0) {
      return var0.root();
   }

   private static SqlSettings _jvm_bridge_90() {
      return settings();
   }

   private static String _jvm_bridge_91(SqlSettings var0, File var1) {
      return datasetId(var0, var1);
   }

   private static ConcurrentMap _jvm_bridge_92() {
      return _f_3a2a79();
   }

   private static Function _jvm_bridge_93(SqlSettings var0, File var1) {
      return _lambda_bridge_26(var0, var1);
   }

   private static Connection _jvm_bridge_94(SqlStorage.Pool var0) {
      return var0.borrow();
   }

   private static Throwable _jvm_bridge_95(SqlStorageException var0) {
      return var0.getCause();
   }

   private static File _jvm_bridge_96(String var0) {
      return file(var0);
   }

   private static Connection _jvm_bridge_97(File var0) {
      return open(var0);
   }

   private static File _jvm_bridge_98(String var0) {
      return legacyFile(var0);
   }

   private static Connection _jvm_bridge_99(File var0) {
      return open(var0);
   }

   private static SqlSettings _jvm_bridge_100() {
      return settings();
   }

   private static boolean _jvm_bridge_101(SqlSettings var0) {
      return var0.mysql();
   }

   private static SqlSettings _jvm_bridge_102() {
      return settings();
   }

   private static String _jvm_bridge_103(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static SqlSettings _jvm_bridge_104() {
      return settings();
   }

   private static String _jvm_bridge_105(SqlSettings var0) {
      return var0.driver();
   }

   private static SqlSettings _jvm_bridge_106() {
      return settings();
   }

   private static String _jvm_bridge_107(SqlSettings var0) {
      return var0.username();
   }

   private static SqlSettings _jvm_bridge_108() {
      return settings();
   }

   private static String _jvm_bridge_109(SqlSettings var0) {
      return var0.password();
   }

   private static String _jvm_bridge_110(SqlSettings var0, File var1) {
      return datasetId(var0, var1);
   }

   private static String _jvm_bridge_111(SqlSettings var0) {
      return var0.tablePrefix();
   }

   private static ConcurrentMap _jvm_bridge_112() {
      return _f_5c22f8();
   }

   private static Function _jvm_bridge_113(SqlSettings var0, String var1) {
      return _lambda_bridge_27(var0, var1);
   }

   private static SqlSettings _jvm_bridge_114() {
      return settings();
   }

   private static File _jvm_bridge_115(String var0) {
      return legacyFile(var0);
   }

   private static SqlDialect _jvm_bridge_116(SqlSettings var0, File var1) {
      return dialect(var0, var1);
   }

   private static Connection _jvm_bridge_117(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static SqlSettings _jvm_bridge_118() {
      return settings();
   }

   private static SqlDialect _jvm_bridge_119(SqlSettings var0, File var1) {
      return dialect(var0, var1);
   }

   private static Connection _jvm_bridge_120(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static SqlSettings _jvm_bridge_121() {
      return settings();
   }

   private static Path _jvm_bridge_122(SqlSettings var0) {
      return var0.root();
   }

   private static File _jvm_bridge_123(String var0) {
      return legacyFile(var0);
   }

   private static SqlSettings _jvm_bridge_124() {
      return settings();
   }

   private static boolean _jvm_bridge_125(SqlSettings var0) {
      return var0.mysql();
   }

   private static Path _jvm_bridge_126(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_127(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static void _jvm_bridge_128(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_129(SqlSettings var0) {
      return var0.driver();
   }

   private static void _jvm_bridge_130(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_131(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_132(SqlSettings var0) {
      return var0.username();
   }

   private static void _jvm_bridge_133(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_134(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_135(SqlSettings var0) {
      return var0.password();
   }

   private static void _jvm_bridge_136(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_137(SqlSettings var0) {
      return var0.mysql();
   }

   private static int _jvm_bridge_138(SqlSettings var0) {
      return var0.maximumPoolSize();
   }

   private static void _jvm_bridge_139(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_140(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_141(SqlSettings var0) {
      return var0.connectionTimeout();
   }

   private static void _jvm_bridge_142(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_143(SqlSettings var0) {
      return var0.idleTimeout();
   }

   private static void _jvm_bridge_144(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_145(SqlSettings var0) {
      return var0.maxLifetime();
   }

   private static void _jvm_bridge_146(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static Throwable _jvm_bridge_147(Throwable var0) {
      return unwrap(var0);
   }

   private static ConcurrentMap _jvm_bridge_148() {
      return _f_fb096f();
   }

   private static void _jvm_bridge_149(SqlStorage.Pool var0) {
      var0.close();
   }

   private static ConcurrentMap _jvm_bridge_150() {
      return _f_10b50f();
   }

   private static ConcurrentMap _jvm_bridge_151() {
      return _f_6e898a();
   }

   private static LinkedHashMap _jvm_bridge_152() {
      return _f_8033ac();
   }

   private static LinkedHashMap _jvm_bridge_153() {
      return _f_e6ca5a();
   }

   private static void _jvm_bridge_154() {
      SqlDocuments.reset();
   }

   private static void _jvm_bridge_155(SqlSettings var0, File var1) {
      SqlBackendState.check(var0, var1);
   }

   private static boolean _jvm_bridge_156(SqlSettings var0) {
      return var0.mysql();
   }

   private static Path _jvm_bridge_157(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_158(SqlSettings var0) {
      return var0.driver();
   }

   private static String _jvm_bridge_159(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static Properties _jvm_bridge_160(SqlSettings var0) {
      return var0.properties();
   }

   private static boolean _jvm_bridge_161(SqlSettings var0) {
      return var0.mysql();
   }

   private static void _jvm_bridge_162(SqlSettings var0, File var1, Connection var2) {
      SqlMigration.ensure(var0, var1, var2);
   }

   private static void _jvm_bridge_163(SqlSettings var0, File var1) {
      SqlBackendState.record(var0, var1);
   }

   private static String _jvm_bridge_164(SqlSettings var0) {
      return var0.backend();
   }

   private static boolean _jvm_bridge_165(SqlSettings var0) {
      return var0.mysql();
   }

   private static record DatasetKey(Path root, Path legacy) {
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
      private static String[] _c_353d81;
      private static byte[][] _b_fb19fd;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public Path root() {
         return this._native_api_13();
      }

      public Path legacy() {
         return this._native_api_14();
      }

      private static void _sec_bc5b5() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_b31238(int var0, int var1) {
         String var2 = _c_353d81[var0];
         switch (var2 != null ? 114153936 : 597927711) {
            case 114153936:
               return var2;
            case 597927711:
               byte[] var3 = _b_fb19fd[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -28,
                  38,
                  -128,
                  -49,
                  -122,
                  -74,
                  32,
                  25,
                  -85,
                  -121,
                  55,
                  -22,
                  -64,
                  62,
                  -43,
                  -124,
                  -62,
                  -74,
                  -56,
                  -76,
                  27,
                  99,
                  -80,
                  -12,
                  13,
                  47,
                  65,
                  119,
                  22,
                  -21,
                  31,
                  -82
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1047220142 : -1676693571) {
                     case -1676693571:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_353d81[var0] = var7;
                        return var7;
                     case 1047220142:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1793153849) {
                           case -1793153849:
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
         _b_fb19fd[0] = new byte[]{-100, -82, -20, -52, -67, 43, 71, 22, -100, 84, 86, -24, -30, -89};
         _b_fb19fd[1] = new byte[]{99, 38, -54, 94, 25, -78, 62, -120, 44, -110, 108, 117, 91, 54, -97, 5, 11, -79, -105, 37, -98, 119, -4, 105};
         _b_fb19fd[2] = new byte[]{70, -32, -106, -32, 103, 98, 32, 52, 84};
         _b_fb19fd[3] = new byte[]{-44, -68, 72, 22, -7, 33, -21};
         _b_fb19fd[4] = new byte[]{-93, -44, 52, -80, -43};
         _b_fb19fd[5] = new byte[]{-114, 25, -44, -42, -20, -120};
      }

      private String _native_api_10() {
         switch ((5033 * 5034 & 1) != 0 ? -30341456 : 220119768) {
            case -30341456:
               throw null;
            case 220119768:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((3172 * 3173 & 1) != 0 ? 1630207684 : -458364453) {
            case -458364453:
               return _jvm_bridge_17(this);
            case 1630207684:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((9763 * 9764 & 1) != 0 ? 1931528867 : 1537404659) {
            case 1537404659:
               return _jvm_bridge_18(this, var1);
            case 1931528867:
               throw null;
            default:
               throw null;
         }
      }

      private Path _native_api_13() {
         switch ((4196 * 4197 & 1) != 0 ? -1057585252 : -1846064291) {
            case -1846064291:
               return this.root;
            case -1057585252:
               throw null;
            default:
               throw null;
         }
      }

      private Path _native_api_14() {
         switch ((7442 * 7443 & 1) != 0 ? -1911593636 : -933414907) {
            case -1911593636:
               throw null;
            case -933414907:
               return this.legacy;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_353d81 = new String[6];
         _b_fb19fd = new byte[6][];
         _str_chunk_0();
         _sec_bc5b5();
      }

      private static String _jvm_bridge_16(SqlStorage.DatasetKey var0) {
         return ("SqlStorage.DatasetKey[root=" + (var0).root() + ", legacy=" + (var0).legacy() + "]");
      }

      private static int _jvm_bridge_17(SqlStorage.DatasetKey var0) {
         return java.util.Objects.hash((var0).root(), (var0).legacy());
      }

      private static boolean _jvm_bridge_18(SqlStorage.DatasetKey var0, Object var1) {
         return ((var1) instanceof SqlStorage.DatasetKey _o && java.util.Objects.equals((var0).root(), _o.root()) && java.util.Objects.equals((var0).legacy(), _o.legacy()));
      }
   }

   private static record Entry(Connection connection, long created, long returned) {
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
      private static String[] _c_195540;
      private static byte[][] _b_5c8ec8;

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

      public Connection connection() {
         return this._native_api_14();
      }

      public long created() {
         return this._native_api_15();
      }

      public long returned() {
         return this._native_api_16();
      }

      private static void _sec_467c86() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_2ecfc8(int var0, int var1) {
         String var2 = _c_195540[var0];
         switch (var2 != null ? -2112414660 : -2070151981) {
            case -2112414660:
               return var2;
            case -2070151981:
               byte[] var3 = _b_5c8ec8[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -126,
                  116,
                  -62,
                  120,
                  65,
                  -105,
                  -37,
                  12,
                  -2,
                  -123,
                  79,
                  23,
                  65,
                  60,
                  39,
                  109,
                  -46,
                  76,
                  -6,
                  45,
                  -48,
                  -80,
                  -117,
                  -99,
                  -118,
                  77,
                  31,
                  124,
                  -82,
                  -25,
                  -68,
                  -10
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1785821231 : -1338470403) {
                     case -1338470403:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_195540[var0] = var7;
                        return var7;
                     case 1785821231:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (293334554) {
                           case 293334554:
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
         _b_5c8ec8[0] = new byte[]{-118, 84, -26, 35, 10, -94, -12, 91, -71, -2, 102, 77, 19, 13};
         _b_5c8ec8[1] = new byte[]{-38, -99, -62, -79, 1, 122, -113, -59, -90, 121, 94, -48, 5, -35, 39, -76, -60, -94, -17, -28, -118, 77, -115, 88};
         _b_5c8ec8[2] = new byte[]{106, -115, -98, 15, -22, 124, -111, 121, 75};
         _b_5c8ec8[3] = new byte[]{82, -56, 67, -7, -34, 38, 89};
         _b_5c8ec8[4] = new byte[]{-7, 104, 62, 95, 46};
         _b_5c8ec8[5] = new byte[]{-47, -11, -32, 57, 18, 23};
      }

      private String _native_api_11() {
         switch ((2579 * 2580 & 1) != 0 ? -725876243 : -1607349194) {
            case -1607349194:
               return _jvm_bridge_18(this);
            case -725876243:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((1075 * 1076 & 1) != 0 ? 959478297 : 1149083348) {
            case 959478297:
               throw null;
            case 1149083348:
               return _jvm_bridge_19(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((9029 * 9030 & 1) != 0 ? 806013891 : 1515004214) {
            case 806013891:
               throw null;
            case 1515004214:
               return _jvm_bridge_20(this, var1);
            default:
               throw null;
         }
      }

      private Connection _native_api_14() {
         switch ((8601 * 8602 & 1) != 0 ? -1842464507 : -1164319482) {
            case -1842464507:
               throw null;
            case -1164319482:
               return this.connection;
            default:
               throw null;
         }
      }

      private long _native_api_15() {
         switch ((4731 * 4732 & 1) != 0 ? 29743833 : -1840724816) {
            case -1840724816:
               return this.created;
            case 29743833:
               throw null;
            default:
               throw null;
         }
      }

      private long _native_api_16() {
         switch ((4317 * 4318 & 1) != 0 ? -1336762577 : -146092119) {
            case -1336762577:
               throw null;
            case -146092119:
               return this.returned;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_195540 = new String[6];
         _b_5c8ec8 = new byte[6][];
         _str_chunk_0();
         _sec_467c86();
      }

      private static String _jvm_bridge_18(SqlStorage.Entry var0) {
         return ("SqlStorage.Entry[connection=" + (var0).connection() + ", created=" + (var0).created() + ", returned=" + (var0).returned() + "]");
      }

      private static int _jvm_bridge_19(SqlStorage.Entry var0) {
         return java.util.Objects.hash((var0).connection(), (var0).created(), (var0).returned());
      }

      private static boolean _jvm_bridge_20(SqlStorage.Entry var0, Object var1) {
         return ((var1) instanceof SqlStorage.Entry _o && java.util.Objects.equals((var0).connection(), _o.connection()) && java.util.Objects.equals((var0).created(), _o.created()) && java.util.Objects.equals((var0).returned(), _o.returned()));
      }
   }

   private static final class Pool {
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
      final SqlSettings config;
      final File legacy;
      final SqlDialect dialect;
      final int maximum;
      final BlockingQueue<SqlStorage.Entry> idle = new LinkedBlockingQueue<>();
      final Set<Connection> all = ConcurrentHashMap.newKeySet();
      final AtomicInteger count = new AtomicInteger();
      volatile boolean closed;
      private static String[] _c_b10579;
      private static byte[][] _b_4395a0;

      Pool(SqlSettings var1, File var2) {
         this.config = var1;
         this.legacy = var2;
         this.dialect = SqlStorage.dialect(var1, var2);
         this.maximum = var1.mysql() ? var1.maximumPoolSize() : 1;
      }

      Connection borrow() throws SQLException {
         return this._native_api_15();
      }

      boolean expired(SqlStorage.Entry var1) {
         return this._native_api_16(var1);
      }

      Connection lease(SqlStorage.Entry var1) {
         return this._native_api_17(var1);
      }

      void release(SqlStorage.Entry var1) {
         this._native_api_18(var1);
      }

      void discard(Connection var1) {
         this._native_api_19(var1);
      }

      void close() {
         this._native_api_20();
      }

      private static InvocationHandler _lambda_bridge_8(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         switch ((8194 * 8195 & 1) != 0 ? -1098511813 : -1721575048) {
            case -1721575048:
               return _jvm_bridge_22(var0, var1, var2, var3);
            case -1098511813:
               throw null;
            default:
               throw null;
         }
      }

      private static void _sec_15a7af() {
      }

      static {
         _native_clinit_23();
      }

      private static String _str_8dd0f8(int var0, int var1) {
         String var2 = _c_b10579[var0];
         switch (var2 != null ? 522181110 : -542737019) {
            case -542737019:
               byte[] var3 = _b_4395a0[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -5,
                  -33,
                  127,
                  -23,
                  28,
                  -73,
                  103,
                  -41,
                  -77,
                  -31,
                  -1,
                  -36,
                  -27,
                  125,
                  22,
                  -42,
                  -67,
                  115,
                  -50,
                  35,
                  -117,
                  32,
                  127,
                  17,
                  54,
                  101,
                  73,
                  107,
                  117,
                  123,
                  -84,
                  -53
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1890792707 : -276887939) {
                     case -1890792707:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (775588470) {
                           case 775588470:
                              continue;
                           default:
                              throw null;
                        }
                     case -276887939:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_b10579[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 522181110:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_4395a0[0] = new byte[]{
            53,
            5,
            12,
            -64,
            -23,
            113,
            21,
            -21,
            64,
            48,
            -100,
            -80,
            21,
            -88,
            120,
            -18,
            83,
            -87,
            -82,
            79,
            106,
            -5,
            10,
            125,
            -30,
            -128,
            2,
            7,
            -111,
            -96,
            -59,
            -23,
            25,
            8,
            12,
            -52,
            -12,
            109
         };
         _b_4395a0[1] = new byte[]{
            -46, 0, 1, 27, 5, 86, 59, 107, -84, 12, -71, 103, -16, -99, 4, 116, -88, -110, -112, -47, -104, -35, 109, -96, 32, -124, 8, -36, 107
         };
         _b_4395a0[2] = new byte[]{5, -16, 112, -4, -95, -115, 99, -50, 2, -107, -3, -56, 65, 67};
         _b_4395a0[3] = new byte[]{11, -33, -86, 22, -12, -77, -26, 40, 67, -12, 59, 45, 9, 117, -61, 57, 3, 116, 14, -36, 121, 52, -84, -30};
         _b_4395a0[4] = new byte[]{-70, 89, -42, -88, 30, 35, -40, -108, -81};
         _b_4395a0[5] = new byte[]{51, -87, 15, -41, -101, -52, 20};
         _b_4395a0[6] = new byte[]{-47, 119, 86, 113, 34};
         _b_4395a0[7] = new byte[]{-122, -27, -120, -98, 97, -116};
      }

      private Connection _native_api_15() {
         if ((6380 * 6381 & 1) != 0) {
            throw null;
         } else {
            long var1 = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(_jvm_bridge_24(this.config));

            while (!this.closed) {
               SqlStorage.Entry var3 = this.idle.poll();
               if (var3 != null) {
                  int var13 = (196068690 ^ -196068690) + ((196068690 & -196068690) << 1);

                  try {
                     var13 = !_jvm_bridge_25(this, var3) && _jvm_bridge_26(var3).isValid((97695548 ^ -97695546) + ((97695548 & -97695546) << 1))
                        ? (203957451 ^ -203957450) + ((203957451 & -203957450) << 1)
                        : -422496611 ^ -422496611;
                  } catch (SQLException var11) {
                  }

                  if (var13 != 0) {
                     return _jvm_bridge_29(this, var3);
                  }

                  _jvm_bridge_28(this, _jvm_bridge_27(var3));
               } else {
                  int var4 = this.count.get();
                  if (var4 < this.maximum && this.count.compareAndSet(var4, var4 + (155504599 ^ -155504598) + ((155504599 & -155504598) << 1))) {
                     try {
                        Connection var14 = _jvm_bridge_30(this.config, this.legacy);
                        this.all.add(var14);
                        return _jvm_bridge_31(this, new SqlStorage.Entry(var14, System.currentTimeMillis(), System.currentTimeMillis()));
                     } catch (SQLException var9) {
                        this.count.decrementAndGet();
                        throw var9;
                     }
                  }

                  long var5 = var1 - System.nanoTime();
                  if (var5 <= 0L) {
                     String var8 = _jvm_bridge_32(this.config, this.legacy);
                     throw new SQLTimeoutException(
                        new String(
                              new char[]{
                                 (char)(7139 ^ 7088),
                                 (char)('깐' ^ '긁'),
                                 (char)(17613 ^ 17537),
                                 (char)('\uedf5' ^ '\uedd5'),
                                 (char)('쥥' ^ '줆'),
                                 (char)(25370 ^ 25461),
                                 (char)('뇷' ^ '놙'),
                                 (char)('\udfbb' ^ '\udfd5'),
                                 (char)('蜖' ^ '蝳'),
                                 (char)(11531 ^ 11624),
                                 (char)('臭' ^ '膙'),
                                 (char)('\udb29' ^ '\udb40'),
                                 (char)(24754 ^ 24797),
                                 (char)(20068 ^ 19978),
                                 (char)(5751 ^ 5719),
                                 (char)('쀩' ^ '쁙'),
                                 (char)('锉' ^ '镦'),
                                 (char)('ꕑ' ^ 'ꔾ'),
                                 (char)(6827 ^ 6855),
                                 (char)('邳' ^ '邓'),
                                 (char)(28843 ^ 28895),
                                 (char)('\ud998' ^ '\ud9f1'),
                                 (char)('햃' ^ '헮'),
                                 (char)('\ue50e' ^ '\ue56b'),
                                 (char)(10195 ^ 10167),
                                 (char)('躳' ^ '躓'),
                                 (char)('\udd65' ^ '\udd0a'),
                                 (char)(26797 ^ 26840),
                                 (char)(31040 ^ 31028),
                                 (char)(31145 ^ 31113),
                                 (char)(19393 ^ 19367),
                                 (char)(23821 ^ 23906),
                                 (char)(25235 ^ 25313),
                                 (char)('觝' ^ '觽'),
                                 (char)('\ue339' ^ '\ue35d'),
                                 (char)(25506 ^ 25539),
                                 (char)(22317 ^ 22361),
                                 (char)('鲲' ^ '鳓'),
                                 (char)('\udc92' ^ '\udce1'),
                                 (char)(15126 ^ 15219),
                                 (char)('\ude80' ^ '\udef4'),
                                 (char)('膕' ^ '膵')
                              }
                           )
                           + var8
                     );
                  }

                  try {
                     var3 = this.idle.poll(var5, TimeUnit.NANOSECONDS);
                  } catch (InterruptedException var10) {
                     Thread.currentThread().interrupt();
                     throw new SQLException(_str_8dd0f8(0, 1275573383), var10);
                  }

                  if (var3 != null) {
                     if (!_jvm_bridge_33(this, var3)) {
                        return _jvm_bridge_36(this, var3);
                     }

                     _jvm_bridge_35(this, _jvm_bridge_34(var3));
                  }
               }
            }

            throw new SQLException(_str_8dd0f8(1, -768438662));
         }
      }

      private boolean _native_api_16(SqlStorage.Entry var1) {
         switch ((9884 * 9885 & 1) != 0 ? 25016714 : -1629030567) {
            case -1629030567:
               long var2 = System.currentTimeMillis();

               return ((switch (var2 - _jvm_bridge_37(var1) <= _jvm_bridge_38(this.config) ? 1565239150 : 1299156487) {
                  case 1565239150 -> {
                     switch (var2 - _jvm_bridge_39(var1) > _jvm_bridge_40(this.config) ? -695916887 : -1586467753) {
                        case -1586467753:
                           yield -1593086126 ^ -1593086126;
                        case -695916887:
                           break;
                        default:
                           throw null;
                     }
                  }
                  case 1299156487 -> {
                     yield -1039924400 ^ -1039924399;
                     switch (-1388372763) {
                        case -1388372763:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               }) != 0);
            case 25016714:
               throw null;
            default:
               throw null;
         }
      }

      private Connection _native_api_17(SqlStorage.Entry var1) {
         switch ((4957 * 4958 & 1) != 0 ? -241682220 : 1402664136) {
            case -241682220:
               throw null;
            case 1402664136:
               Connection var2 = _jvm_bridge_42(this.dialect, _jvm_bridge_41(var1));
               AtomicBoolean var3 = new AtomicBoolean();
               ClassLoader var10000 = SqlStorage.class.getClassLoader();
               Class[] var10001 = new Class[-27831190 + 27831191];
               var10001[-264252237 + 264252237] = Connection.class;
               return (Connection)Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_43(this, var3, var1, var2));
            default:
               throw null;
         }
      }

      private void _native_api_18(SqlStorage.Entry var1) {
         if ((1289 * 1290 & 1) != 0) {
            throw null;
         } else {
            try {
               Connection var2 = _jvm_bridge_44(var1);
               if (!var2.getAutoCommit()) {
                  var2.rollback();
                  var2.setAutoCommit(((-85659048 + 85659049) != 0));
               }

               if (var2.isReadOnly()) {
                  var2.setReadOnly((((140292567 ^ -140292567) + ((140292567 & -140292567) << 1)) != 0));
               }

               var2.clearWarnings();
               if (!this.closed && !_jvm_bridge_45(this, var1) && !var2.isClosed()) {
                  this.idle.offer(new SqlStorage.Entry(var2, _jvm_bridge_47(var1), System.currentTimeMillis()));
               } else {
                  _jvm_bridge_46(this, var2);
               }
            } catch (SQLException var3) {
               _jvm_bridge_49(this, _jvm_bridge_48(var1));
            }
         }
      }

      private void _native_api_19(Connection var1) {
         if ((9972 * 9973 & 1) != 0) {
            throw null;
         } else {
            if (this.all.remove(var1)) {
               try {
                  var1.close();
               } catch (SQLException var3) {
               }

               this.count.decrementAndGet();
            }
         }
      }

      private void _native_api_20() {
         switch ((18 * 19 & 1) != 0 ? 352722184 : -1850137694) {
            case -1850137694:
               this.closed = ((-2046885461 ^ -2046885462) != 0);
               Iterator var1 = List.copyOf(this.all).iterator();

               while (true) {
                  switch (var1.hasNext() ? 28600742 : -665086912) {
                     case -665086912:
                        this.idle.clear();
                        return;
                     case 28600742:
                        Connection var2 = (Connection)var1.next();
                        _jvm_bridge_50(this, var2);
                        switch (-1268001059) {
                           case -1268001059:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 352722184:
               throw null;
            default:
               throw null;
         }
      }

      private Object _native_api_21(AtomicBoolean var1, SqlStorage.Entry var2, Connection var3, Object var4, Method var5, Object[] var6) {
         if ((2943 * 2944 & 1) != 0) {
            throw null;
         } else if (var5.getName()
            .equals(new String(new char[]{(char)('좐' ^ '죳'), (char)(15960 ^ 15924), (char)('遗' ^ '逸'), (char)('뢩' ^ '룚'), (char)(18125 ^ 18088)}))) {
            if (var1.compareAndSet(((-1509211912 ^ -1509211912) != 0), ((-120118283 + 120118284) != 0))) {
               _jvm_bridge_51(this, var2);
            }

            return null;
         } else if (!var5.getName()
            .equals(
               new String(
                  new char[]{
                     (char)(16337 ^ 16312),
                     (char)(11375 ^ 11292),
                     (char)(8091 ^ 8152),
                     (char)(11871 ^ 11827),
                     (char)('쫁' ^ '쪮'),
                     (char)(8618 ^ 8665),
                     (char)(11233 ^ 11140),
                     (char)(21653 ^ 21745)
                  }
               )
            )) {
            if (var1.get()) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)('\ud874' ^ '\ud837'),
                        (char)(27838 ^ 27857),
                        (char)('ꦧ' ^ '꧉'),
                        (char)(10338 ^ 10252),
                        (char)(6974 ^ 7003),
                        (char)('鱏' ^ '鰬'),
                        (char)('꾨' ^ '꿜'),
                        (char)(30812 ^ 30773),
                        (char)(17780 ^ 17691),
                        (char)('꯳' ^ 'ꮝ'),
                        (char)('쉓' ^ '쉳'),
                        (char)('\ud92e' ^ '\ud942'),
                        (char)(17184 ^ 17221),
                        (char)('詸' ^ '訙'),
                        (char)(4409 ^ 4426),
                        (char)(24642 ^ 24615),
                        (char)(14229 ^ 14261),
                        (char)('쉟' ^ '숶'),
                        (char)('롐' ^ '렣'),
                        (char)(23890 ^ 23922),
                        (char)(9291 ^ 9256),
                        (char)(21488 ^ 21404),
                        (char)(19982 ^ 20065),
                        (char)(32624 ^ 32515),
                        (char)(16906 ^ 17007),
                        (char)(27580 ^ 27608)
                     }
                  )
               );
            } else {
               try {
                  return var5.invoke(var3, var6);
               } catch (InvocationTargetException var8) {
                  throw var8.getCause();
               }
            }
         } else {
            return Boolean.valueOf(
               ((!var1.get() && !_jvm_bridge_52(var2).isClosed() ? (24912733 ^ -24912733) + ((24912733 & -24912733) << 1) : -66869722 + 66869723) != 0)
            );
         }
      }

      private static InvocationHandler _jvm_bridge_22(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         return (var4, var5, var6) -> this._native_api_21(var1, var2, var3, var4, var5, var6);
      }

      private static void _native_clinit_23() {
         _c_b10579 = new String[8];
         _b_4395a0 = new byte[8][];
         _str_chunk_0();
         _sec_15a7af();
      }

      private static long _jvm_bridge_24(SqlSettings var0) {
         return var0.connectionTimeout();
      }

      private static boolean _jvm_bridge_25(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static Connection _jvm_bridge_26(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static Connection _jvm_bridge_27(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_28(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static Connection _jvm_bridge_29(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static Connection _jvm_bridge_30(SqlSettings var0, File var1) {
         return SqlStorage.raw(var0, var1);
      }

      private static Connection _jvm_bridge_31(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static String _jvm_bridge_32(SqlSettings var0, File var1) {
         return var0.dataset(var1);
      }

      private static boolean _jvm_bridge_33(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static Connection _jvm_bridge_34(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_35(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static Connection _jvm_bridge_36(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static long _jvm_bridge_37(SqlStorage.Entry var0) {
         return var0.created();
      }

      private static long _jvm_bridge_38(SqlSettings var0) {
         return var0.maxLifetime();
      }

      private static long _jvm_bridge_39(SqlStorage.Entry var0) {
         return var0.returned();
      }

      private static long _jvm_bridge_40(SqlSettings var0) {
         return var0.idleTimeout();
      }

      private static Connection _jvm_bridge_41(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static Connection _jvm_bridge_42(SqlDialect var0, Connection var1) {
         return var0.wrap(var1);
      }

      private static InvocationHandler _jvm_bridge_43(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         return _lambda_bridge_8(var0, var1, var2, var3);
      }

      private static Connection _jvm_bridge_44(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static boolean _jvm_bridge_45(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static void _jvm_bridge_46(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static long _jvm_bridge_47(SqlStorage.Entry var0) {
         return var0.created();
      }

      private static Connection _jvm_bridge_48(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_49(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static void _jvm_bridge_50(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static void _jvm_bridge_51(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         var0.release(var1);
      }

      private static Connection _jvm_bridge_52(SqlStorage.Entry var0) {
         return var0.connection();
      }
   }
}
