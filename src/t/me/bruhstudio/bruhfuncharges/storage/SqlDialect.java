package t.me.bruhstudio.bruhfuncharges.storage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SqlDialect {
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
   private final boolean mysql;
   private final String prefix;
   private final Map<String, Set<String>> textColumns = new ConcurrentHashMap<>();
   private static final Pattern TABLE = Pattern.compile(_str_7e7833(50, -191988078));
   private static final Pattern INDEX_IF_NOT_EXISTS_PARSE = Pattern.compile(_str_7e7833(51, -1755992318));
   private static final Pattern MYSQL_DUPLICATE_UPDATE = Pattern.compile(_str_7e7833(52, 824023856));
   private static final Pattern CREATE_INDEX_COLUMNS = Pattern.compile(_str_7e7833(53, -752584211));
   private static final Pattern UPDATE_TABLE = Pattern.compile(_str_7e7833(54, 1307326518));
   private static final Pattern SQLITE_CONFLICT_UPDATE = Pattern.compile(_str_7e7833(55, -273440580));
   private static final Pattern QUOTED_IDENTIFIER = Pattern.compile(_str_7e7833(56, -1904489925));
   private static final Pattern SQL_STRING_LITERAL = Pattern.compile(_str_7e7833(57, 671259307));
   private static final Pattern PRAGMA_TABLE_INFO = Pattern.compile(_str_7e7833(58, -892721585));
   private static final Pattern CREATE_TABLE_NAME = Pattern.compile(_str_7e7833(59, 1687258484));
   private static final Pattern INDEXED_COLUMN_NAMES = Pattern.compile(_str_7e7833(60, 123305810));
   private static final Pattern CREATE_INDEX_IF_NOT_EXISTS = Pattern.compile(_str_7e7833(61, -1587487288));
   private static final Pattern PRAGMA_TABLE_INFO_PREFIX = Pattern.compile(_str_7e7833(62, 1127695946));
   private static final Pattern NOW_FUNCTION = Pattern.compile(_str_7e7833(63, -33615753));
   private static final Pattern FOR_UPDATE_SUFFIX = Pattern.compile(_str_7e7833(64, -1618564776));
   private static final Pattern LAST_INSERT_ID_FUNCTION = Pattern.compile(_str_7e7833(65, 1045337474));
   private static final Pattern VALUES_COLUMN_FUNCTION = Pattern.compile(_str_7e7833(66, -669696869));
   private static final Pattern INSERT_IGNORE = Pattern.compile(_str_7e7833(67, 2061306518));
   private static final Pattern NOCASE_COLLATION = Pattern.compile(_str_7e7833(68, 350514927));
   private static final Pattern INDEX_IF_NOT_EXISTS_CLAUSE = Pattern.compile(_str_7e7833(69, -1230212471));
   private static final Pattern CREATE_INDEX = Pattern.compile(_str_7e7833(70, 1366519747));
   private static final Pattern BEGIN_IMMEDIATE = Pattern.compile(_str_7e7833(71, -214193396));
   private static final Pattern LAST_INSERT_ROWID_FUNCTION = Pattern.compile(_str_7e7833(72, 1841487932));
   private static final Pattern CONFLICT_SUFFIX = Pattern.compile(_str_7e7833(73, 260742268));
   private static final Pattern CONFLICT_DO_NOTHING = Pattern.compile(_str_7e7833(74, -1370374419));
   private static final Pattern EXCLUDED_COLUMN = Pattern.compile(_str_7e7833(75, 1209595023));
   private static final Pattern INSERT_OR_IGNORE = Pattern.compile(_str_7e7833(76, -366934646));
   private static final Pattern MYSQL_TABLE_OPTIONS = Pattern.compile(_str_7e7833(77, -2064075673));
   private static final Pattern UNSIGNED_TYPE = Pattern.compile(_str_7e7833(78, 650131441));
   private static final Pattern MYSQL_TEXT_OR_JSON_TYPE = Pattern.compile(_str_7e7833(79, -1052279197));
   private static final Pattern MYSQL_BINARY_TYPE = Pattern.compile(_str_7e7833(80, 1661942735));
   private static final Pattern AUTO_INCREMENT_KEYWORD = Pattern.compile(_str_7e7833(81, 500616479));
   private static final Pattern MYSQL_UNIQUE_KEY = Pattern.compile(_str_7e7833(82, -1080201744));
   private static final Pattern MYSQL_INDEX_DECLARATION = Pattern.compile(_str_7e7833(83, 1503973785));
   private static final Pattern CURRENT_TIMESTAMP_PRECISION = Pattern.compile(_str_7e7833(84, -127134699));
   private static final Pattern MYSQL_ON_UPDATE_TIMESTAMP = Pattern.compile(_str_7e7833(85, -1707903043));
   private static final Pattern INTEGER_TYPE = Pattern.compile(_str_7e7833(86, 888855282));
   private static final Pattern TEXT_DEFAULT_LITERAL = Pattern.compile(_str_7e7833(87, -696068445));
   private static final Pattern BLOB_TYPE = Pattern.compile(_str_7e7833(88, 1900684193));
   private static final Pattern LONG_TEXT_TYPE = Pattern.compile(_str_7e7833(89, 319914238));
   private static final Pattern CONTAINS_TEXT_TYPE = Pattern.compile(_str_7e7833(90, -1915168005));
   private static final Pattern INTEGER_COLUMN_TYPE = Pattern.compile(_str_7e7833(91, 803224402));
   private static final Pattern AUTOINCREMENT_KEYWORD = Pattern.compile(_str_7e7833(92, -910636725));
   private static final Pattern TABLE_CONSTRAINT = Pattern.compile(_str_7e7833(93, 1753181826));
   private static final Pattern WHITESPACE = Pattern.compile(_str_7e7833(94, 168227708));
   private static final Pattern AUTO_INCREMENT_COLUMN = Pattern.compile(_str_7e7833(95, -1529962681));
   private static final Pattern KEY_CONSTRAINT = Pattern.compile(_str_7e7833(96, 1184288273));
   private static final Pattern INDEXED_COLUMN = Pattern.compile(_str_7e7833(97, -513909045));
   private static final Pattern INDEX_COLUMN_LENGTH_SUFFIX = Pattern.compile(_str_7e7833(98, -2090520081));
   private static final Pattern COMMA = Pattern.compile(_str_7e7833(21, -388674778));
   private static final Pattern CREATE_TABLE = Pattern.compile(_str_7e7833(99, 1026383494));
   private static final Pattern INSERT_PREFIX = Pattern.compile(_str_7e7833(100, -537624004));
   private static final Pattern INSERT_OR_REPLACE = Pattern.compile(_str_7e7833(101, 2042346545));
   private static final int MAX_CACHED_SQL = 256;
   private static final int MAX_CACHED_CHARACTERS = 65536;
   private static final int MAX_CACHEABLE_SQL_LENGTH = 8192;
   private final LinkedHashMap<String, String> sqlCache = new LinkedHashMap<>(32, 0.75F, true);
   private int cachedCharacters;
   private static String[] _c_ac402 = new String[108];
   private static byte[][] _b_5692ee = new byte[108][];

   public String sql(String var1) {
      return this._native_api_104(var1);
   }

   private static boolean cacheable(String var0) {
      return _native_api_105(var0);
   }

   private static boolean startsKeyword(String var0, int var1, String var2) {
      return _native_api_106(var0, var1, var2);
   }

   public SqlDialect(boolean var1, String var2) {
      this.mysql = var1;
      this.prefix = var1 ? var2 : "";
   }

   public boolean mysql() {
      return this._native_api_107();
   }

   public String table(String var1) {
      return this._native_api_108(var1);
   }

   static List<String> split(String var0) {
      return _native_api_109(var0);
   }

   String create(String var1) {
      return this._native_api_110(var1);
   }

   private String translate(String var1) {
      return this._native_api_111(var1);
   }

   boolean ignore(String var1) {
      return this._native_api_112(var1);
   }

   boolean indexExists(Connection var1, String var2) throws SQLException {
      return this._native_api_113(var1, var2);
   }

   public Connection wrap(Connection var1) {
      return this._native_api_114(var1);
   }

   Object metadata(DatabaseMetaData var1) {
      return this._native_api_115(var1);
   }

   Object statement(Statement var1, Connection var2, String var3) {
      return this._native_api_116(var1, var2, var3);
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
      _str_chunk_9();
      _str_chunk_10();
      _str_chunk_11();
      _sec_d788b0();
   }

   private static Function _lambda_bridge_24(List var0) {
      return _jvm_bridge_126(var0);
   }

   private static Function _lambda_bridge_25() {
      return _jvm_bridge_127();
   }

   private static Function _lambda_bridge_26(SqlDialect var0) {
      return _jvm_bridge_128(var0);
   }

   private static Function _lambda_bridge_27(SqlDialect var0) {
      return _jvm_bridge_129(var0);
   }

   private static Function _lambda_bridge_28(SqlDialect var0) {
      return _jvm_bridge_130(var0);
   }

   private static InvocationHandler _lambda_bridge_29(SqlDialect var0, Connection var1) {
      switch ((2180 * 2181 & 1) != 0 ? -1497735379 : 1975921186) {
         case -1497735379:
            throw null;
         case 1975921186:
            return _jvm_bridge_131(var0, var1);
         default:
            throw null;
      }
   }

   private static InvocationHandler _lambda_bridge_30(SqlDialect var0, DatabaseMetaData var1) {
      switch ((9437 * 9438 & 1) != 0 ? -859217366 : 1634062885) {
         case -859217366:
            throw null;
         case 1634062885:
            return _jvm_bridge_132(var0, var1);
         default:
            throw null;
      }
   }

   private static InvocationHandler _lambda_bridge_31(SqlDialect var0, String var1, Connection var2, Statement var3) {
      switch ((6493 * 6494 & 1) != 0 ? 1993132041 : -1820212086) {
         case -1820212086:
            return _jvm_bridge_133(var0, var1, var2, var3);
         case 1993132041:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_32(Set var0) {
      return _jvm_bridge_134(var0);
   }

   private static void _sec_d788b0() {
   }

   private static Pattern _f_2f4ac3() {
      return CREATE_TABLE;
   }

   private static Pattern _f_681d27() {
      return INDEXED_COLUMN_NAMES;
   }

   private static Pattern _f_1e983e() {
      return COMMA;
   }

   private static Pattern _f_6ee93f() {
      return INDEX_COLUMN_LENGTH_SUFFIX;
   }

   private static Pattern _f_22fac3() {
      return INDEXED_COLUMN;
   }

   private static Pattern _f_1479cc() {
      return KEY_CONSTRAINT;
   }

   private static Pattern _f_a3ed6b() {
      return WHITESPACE;
   }

   private static Pattern _f_a564aa() {
      return AUTO_INCREMENT_COLUMN;
   }

   private static Pattern _f_9dbca9() {
      return WHITESPACE;
   }

   private static Pattern _f_969b8() {
      return WHITESPACE;
   }

   private static Pattern _f_dcd3da() {
      return TABLE_CONSTRAINT;
   }

   private static Pattern _f_d8d5e8() {
      return AUTOINCREMENT_KEYWORD;
   }

   private static Pattern _f_92fbd7() {
      return INTEGER_COLUMN_TYPE;
   }

   private static Pattern _f_7a5456() {
      return CONTAINS_TEXT_TYPE;
   }

   private static Pattern _f_a5d7ae() {
      return LONG_TEXT_TYPE;
   }

   private static Pattern _f_c77cf5() {
      return BLOB_TYPE;
   }

   private static Pattern _f_85855c() {
      return TEXT_DEFAULT_LITERAL;
   }

   private static Pattern _f_462e4e() {
      return INTEGER_TYPE;
   }

   private static Pattern _f_bfacc3() {
      return MYSQL_ON_UPDATE_TIMESTAMP;
   }

   private static Pattern _f_cf9026() {
      return CURRENT_TIMESTAMP_PRECISION;
   }

   private static Pattern _f_b170d3() {
      return MYSQL_INDEX_DECLARATION;
   }

   private static Pattern _f_480c33() {
      return MYSQL_UNIQUE_KEY;
   }

   private static Pattern _f_86343d() {
      return AUTO_INCREMENT_KEYWORD;
   }

   private static Pattern _f_4e844a() {
      return MYSQL_BINARY_TYPE;
   }

   private static Pattern _f_514105() {
      return MYSQL_TEXT_OR_JSON_TYPE;
   }

   private static Pattern _f_60df83() {
      return UNSIGNED_TYPE;
   }

   private static Pattern _f_90c794() {
      return CREATE_TABLE_NAME;
   }

   private static Pattern _f_a2db95() {
      return MYSQL_TABLE_OPTIONS;
   }

   private static Pattern _f_3d1751() {
      return PRAGMA_TABLE_INFO;
   }

   private static Pattern _f_9038a1() {
      return SQL_STRING_LITERAL;
   }

   private static Pattern _f_4dec7d() {
      return QUOTED_IDENTIFIER;
   }

   private static Pattern _f_9a81ed() {
      return INSERT_OR_IGNORE;
   }

   private static Pattern _f_1fee61() {
      return INSERT_OR_REPLACE;
   }

   private static Pattern _f_5dc8ec() {
      return SQLITE_CONFLICT_UPDATE;
   }

   private static Pattern _f_2da2b2() {
      return EXCLUDED_COLUMN;
   }

   private static Pattern _f_ee54fd() {
      return CONFLICT_DO_NOTHING;
   }

   private static Pattern _f_be05bc() {
      return CONFLICT_SUFFIX;
   }

   private static Pattern _f_c52925() {
      return INSERT_PREFIX;
   }

   private static Pattern _f_3a305f() {
      return LAST_INSERT_ROWID_FUNCTION;
   }

   private static Pattern _f_871de3() {
      return BEGIN_IMMEDIATE;
   }

   private static Pattern _f_7b959() {
      return TABLE;
   }

   private static Pattern _f_8636f4() {
      return UPDATE_TABLE;
   }

   private static Pattern _f_580956() {
      return CREATE_INDEX;
   }

   private static Pattern _f_f82ae5() {
      return INDEX_IF_NOT_EXISTS_CLAUSE;
   }

   private static Pattern _f_b9e771() {
      return CREATE_INDEX_COLUMNS;
   }

   private static Pattern _f_bb571d() {
      return NOCASE_COLLATION;
   }

   private static Pattern _f_1b1503() {
      return INSERT_IGNORE;
   }

   private static Pattern _f_4e1962() {
      return MYSQL_DUPLICATE_UPDATE;
   }

   private static Pattern _f_614e1e() {
      return VALUES_COLUMN_FUNCTION;
   }

   private static Pattern _f_5310d9() {
      return LAST_INSERT_ID_FUNCTION;
   }

   private static Pattern _f_cffec5() {
      return FOR_UPDATE_SUFFIX;
   }

   private static Pattern _f_797527() {
      return NOW_FUNCTION;
   }

   private static Pattern _f_e4886f() {
      return PRAGMA_TABLE_INFO_PREFIX;
   }

   private static Pattern _f_18674f() {
      return CREATE_INDEX_IF_NOT_EXISTS;
   }

   private static Pattern _f_a2eca7() {
      return INDEX_IF_NOT_EXISTS_PARSE;
   }

   private static String _str_7e7833(int var0, int var1) {
      String var2 = _c_ac402[var0];
      switch (var2 != null ? -664857636 : -520522362) {
         case -664857636:
            return var2;
         case -520522362:
            byte[] var3 = _b_5692ee[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -121,
               54,
               -73,
               -103,
               120,
               -74,
               74,
               34,
               41,
               -117,
               -81,
               -76,
               98,
               22,
               -34,
               -112,
               69,
               25,
               -89,
               -120,
               118,
               -123,
               -18,
               -73,
               -72,
               86,
               -58,
               -127,
               -97,
               -112,
               -52,
               22
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1808828172 : -275795067) {
                  case -275795067:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ac402[var0] = var7;
                     return var7;
                  case 1808828172:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1542053707) {
                        case 1542053707:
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
      _b_5692ee[0] = new byte[]{51, 8, -120, -28, -41, -117, 114, 68, -99, -76, -104, -7, -52, 37, -17, -25, -11, 40};
      _b_5692ee[1] = new byte[]{-123, -7, -86, 115, 101, 110, 72, -49, 53, 66, -91, 103, 99, -33, -39, 121, 90, -46};
      _b_5692ee[2] = new byte[]{-83, 25, -13, -58, 83};
      _b_5692ee[3] = new byte[]{-19, -108, 8, 124, 115, 105, -126};
      _b_5692ee[4] = new byte[]{-127};
      _b_5692ee[5] = new byte[]{-39};
      _b_5692ee[6] = new byte[]{-26};
      _b_5692ee[7] = new byte[]{-46, -74, 63, -105, 51, 42, -40, 32, 111, 27, 62, -80, 56, -105};
      _b_5692ee[8] = new byte[]{66, -59, 22, 51, -34, 61, -25, -107};
      _b_5692ee[9] = new byte[]{59, 30, 78, 71, -38, -98, -77, -105, -14, -37, 53, 0};
      _b_5692ee[10] = new byte[]{-105, 16, -118, -30, 112, -102, 97, 74};
      _b_5692ee[11] = new byte[]{87, -61, -61, 0, -90, 64, 63, -66};
      _b_5692ee[12] = new byte[]{76, -62, 51, -96, -94, 75, -36, 122, -114, 30, 92, -27};
      _b_5692ee[13] = new byte[]{-93, 71, 122, -54, 80, -38};
      _b_5692ee[14] = new byte[]{-120, -104, -75, 126, 113, 3, 78, -56, 49, 57, -78, 68, 125, -71, -49, 104, 89};
   }

   private static void _str_chunk_1() {
      _b_5692ee[15] = new byte[]{
         -76, -76, -58, -67, 74, 91, 0, 60, 127, 119, -27, -70, 37, -40, -19, -116, 27, -3, -29, -84, 71, 100, -34, -68, -48, -63, -123, -74, -90, 112, -21
      };
      _b_5692ee[16] = new byte[]{83, 53, -91, 53, -56, -119, 9, -7, -6, -63};
      _b_5692ee[17] = new byte[]{-67, -62, 9, 91, 66, 73, -99, -103};
      _b_5692ee[18] = new byte[]{
         -72,
         21,
         70,
         -64,
         34,
         -101,
         -80,
         125,
         22,
         -79,
         66,
         -16,
         48,
         61,
         51,
         -60,
         122,
         56,
         93,
         -36,
         73,
         -82,
         4,
         -18,
         -24,
         117,
         55,
         -49,
         -46,
         -65,
         62,
         94,
         -42,
         8
      };
      _b_5692ee[19] = new byte[]{-83, -110, -66, 119};
      _b_5692ee[20] = new byte[]{-120, -120, -30, -125};
      _b_5692ee[21] = new byte[]{-115};
      _b_5692ee[22] = new byte[]{34};
   }

   private static void _str_chunk_2() {
      _b_5692ee[23] = new byte[]{
         -29,
         88,
         95,
         -8,
         12,
         -55,
         -50,
         73,
         76,
         -28,
         66,
         -34,
         20,
         113,
         37,
         -28,
         61,
         97,
         74,
         -8,
         8,
         -31,
         4,
         -66,
         -66,
         93,
         35,
         -10,
         -120,
         -40,
         1,
         86,
         -100,
         94,
         92,
         -15,
         26,
         -48,
         -96,
         89,
         80,
         -31,
         70,
         -43,
         117,
         124,
         41,
         -108,
         28,
         83,
         110,
         -55,
         109,
         -19,
         5,
         -33,
         -38,
         48,
         44,
         -6,
         -4,
         -30,
         56,
         119,
         -112,
         92,
         64,
         -99,
         59,
         -28,
         -98,
         99,
         50,
         -23,
         77,
         -72,
         28,
         110,
         37,
         -6,
         39,
         126,
         79,
         -19,
         3,
         -30,
         15,
         -82,
         -88,
         51,
         45,
         -126,
         -124,
         -118,
         68,
         2,
         -103,
         61,
         82,
         -18,
         111,
         -3,
         -128,
         105,
         106,
         -50,
         126,
         -4,
         57,
         93,
         86,
         -9,
         61,
         126,
         86,
         -31,
         15,
         -15,
         14,
         -42,
         -55,
         60,
         55,
         -23,
         -4,
         -101,
         41,
         97,
         -112,
         121,
         117,
         -47,
         59,
         -62,
         -104,
         103,
         114,
         -43,
         110,
         -68,
         28,
         123,
         82,
         -9,
         61,
         126,
         86,
         -31,
         15,
         -15,
         1,
         -42,
         -42,
         64,
         69,
         -11,
         -6,
         -14,
         79,
         30,
         -127,
         49,
         35,
         -108,
         111,
         -36,
         -67,
         38,
         110,
         -53,
         43,
         -42,
         7,
         114,
         55,
         -108,
         27,
         92,
         101,
         -61,
         51,
         -61,
         43,
         -25,
         -26,
         18,
         12,
         -6,
         -37,
         -40,
         0,
         87,
         -35,
         124,
         61,
         -2,
         0,
         -47,
         -69,
         75,
         80,
         -13,
         43,
         -57,
         29,
         120,
         40,
         -15,
         82,
         102,
         66,
         -18,
         13,
         -21,
         21,
         -64,
         -52,
         53,
         39,
         -24,
         -23,
         -122,
         44,
         115,
         -28,
         92,
         81,
         -4,
         28,
         -40,
         -58,
         47,
         62,
         -31,
         69,
         -44,
         117,
         105,
         59,
         -10,
         62,
         119,
         92,
         -30,
         0,
         -29,
         15,
         -82,
         -88
      };
      _b_5692ee[24] = new byte[]{-4, -122, -109, 12, 96, 99, 115, -59, 55, 66, -28, 60, 108, -62, -4, 25, 88, -59, -109, 31, 101, 70, -52, 36, -83, -119, -29};
      _b_5692ee[25] = new byte[]{-96, -114, -43, -76, 76, 8, 61};
      _b_5692ee[26] = new byte[]{84, -49, 30, -33, -80, 85, -112, 104, -12, 114, 26, -27, -67};
   }

   private static void _str_chunk_3() {
      _b_5692ee[27] = new byte[]{115, -67, 122, 113, -97, 47, -29, -1, -81, 115, 78, 32};
      _b_5692ee[28] = new byte[]{-123, -104, -80, -27, 30, 2, 83, 50, 66, 41, -89, -68, 5, -41, -36, -119, 62, -40, -69, -124, 16, 37, -13, -82, -70};
      _b_5692ee[29] = new byte[]{26, 95, -11, 34, -2, -59, 123, -107, -70, -30, -15, 24, -13, 17};
      _b_5692ee[30] = new byte[]{-112, 110, 61, 85, 124, -26, -35, -23, 55, -64, 34, 115, 112, 75, 47, 33};
      _b_5692ee[31] = new byte[]{11, -24, 6, -15, -13, 28, -18, 74, -73, 79, 12, -49, -2, -56, 103, -27, -44};
      _b_5692ee[32] = new byte[]{-2, 48, 68, 8, 16, -34};
      _b_5692ee[33] = new byte[]{-52, 127, -124, -94, 49, -28, 112, 117, 84, -7, -74, -5, 7, 114, -107, -72, 56, 113, -79, -100, 17, -25, -12, -97, -45, 57};
      _b_5692ee[34] = new byte[]{-50, 38, -30, -51, 42, -68, 108, 124, 123, -11, -32, -30, 44, 7, -118, -60};
      _b_5692ee[35] = new byte[]{-11, -89, 25, 70, 26, 59, -30, -11, 16, 70, 83, 35, 71, -37, 34};
      _b_5692ee[36] = new byte[]{22, -28, 2, -9, -23, 100, -103, 67, -66, 84, 110, -71, -8, -59, 107, -24, -53, -63, 115, -15, -19, 57, 40, -33, 50};
      _b_5692ee[37] = new byte[]{8, -76, -103, 33, -60, 60, 121, -99, -81, 26, -122, 39, -13, -102, -12, 53, -62, -46, -45};
      _b_5692ee[38] = new byte[]{-18, 110, -127, -90, 2, -18, 99, 5, 75, -55, -104, -101, 24, 78};
      _b_5692ee[39] = new byte[]{-103, 99};
      _b_5692ee[40] = new byte[]{120, 0, 55, 103, -127, -121, -46, -19, -62};
      _b_5692ee[41] = new byte[]{-95};
   }

   private static void _str_chunk_4() {
      _b_5692ee[42] = new byte[]{81, -17, -126, 61, -90, 102, 126, -88, -10, 68};
      _b_5692ee[43] = new byte[]{11, 63, -54, 72, -31, -77, 46, -62, -80, -98, -19, 80, -16, 9};
      _b_5692ee[44] = new byte[]{-119, 26, 18, -13, 127, -101, -2, 121, 9, -84, 24, -8};
      _b_5692ee[45] = new byte[]{-84, -35, 91, 13, 89, 72, -67, -115, 17, 96, 83, 34, 75, -31, 53};
      _b_5692ee[46] = new byte[]{-99, 66, 115, -93, 125, -41, -107, 47, 32, -1, 123, -128, 122, 126, 29};
      _b_5692ee[47] = new byte[]{75, -97, -76, -47, -74, 8, 78, 85, -19, 41, -101, -59, -91, -81, -60, -32, -99};
      _b_5692ee[48] = new byte[]{-104, -120, -20, 81, 118, 8, 17, -39, 39, 43, -3};
      _b_5692ee[49] = new byte[]{64, -116, 61, -122, -81, 29, -84, 73};
      _b_5692ee[50] = new byte[]{
         61,
         119,
         80,
         68,
         -62,
         -108,
         -90,
         -2,
         -124,
         -49,
         103,
         18,
         -65,
         37,
         44,
         46,
         -104,
         46,
         103,
         0,
         -83,
         -75,
         52,
         12,
         86,
         124,
         9,
         55,
         65,
         -85,
         62,
         -80,
         80,
         14,
         124,
         63,
         -81,
         -122,
         -121,
         -109,
         -24,
         -36,
         125,
         51,
         -37,
         64,
         111,
         94,
         -98,
         33,
         117,
         15,
         -49,
         -45,
         95,
         121,
         100,
         103,
         28,
         41,
         126,
         -59,
         107,
         -35,
         80,
         16,
         112,
         62,
         -66,
         -101,
         -104,
         -91,
         -112,
         -36,
         30,
         105,
         -40,
         51,
         48,
         70,
         -118,
         88,
         0,
         84,
         -65,
         -102,
         77,
         57,
         107,
         5,
         18,
         42,
         80,
         -75,
         35,
         -49,
         111,
         9,
         20,
         55,
         -38,
         -27,
         -3,
         -119,
         -26,
         -33,
         8,
         104,
         -85,
         8,
         114,
         57,
         -24,
         78
      };
      _b_5692ee[51] = new byte[]{
         -83,
         -90,
         -117,
         39,
         51,
         87,
         91,
         -16,
         115,
         120,
         -119,
         8,
         41,
         -1,
         -41,
         116,
         108,
         -8,
         -67,
         75,
         40,
         89,
         -112,
         101,
         -30,
         -80,
         -64,
         66,
         -50,
         99,
         -22,
         -86,
         -34,
         -7,
         -64,
         83,
         69,
         49,
         67,
         -62,
         0,
         13,
         -95,
         67,
         66,
         -28,
         -76,
         91,
         52,
         -99,
         -67,
         81,
         40,
         89,
         -112,
         123,
         -38,
         -37,
         -50,
         41,
         -75,
         99,
         -18,
         -86,
         -84
      };
   }

   private static void _str_chunk_5() {
      _b_5692ee[52] = new byte[]{
         -97,
         -110,
         -61,
         -127,
         20,
         79,
         24,
         93,
         69,
         99,
         -103,
         -63,
         7,
         -35,
         -113,
         -24,
         54,
         -61,
         -18,
         -4,
         26,
         109,
         -40,
         -51,
         -51,
         -108,
         -121,
         -61,
         -124,
         94,
         -127,
         99,
         -10,
         -7,
         -17,
         -12,
         42
      };
      _b_5692ee[53] = new byte[]{
         66,
         112,
         -6,
         99,
         -67,
         -109,
         12,
         -66,
         -118,
         -82,
         -8,
         76,
         -90,
         52,
         -102,
         97,
         -11,
         95,
         -85,
         7,
         -20,
         -41,
         -29,
         63,
         53,
         13,
         -65,
         109,
         90,
         -75,
         -101,
         -17,
         54,
         103,
         -70,
         98,
         -50,
         -111,
         71,
         -84,
         -18,
         -37,
         -93,
         59,
         -90,
         70
      };
      _b_5692ee[54] = new byte[]{
         -103,
         49,
         50,
         -3,
         16,
         -90,
         -6,
         28,
         53,
         -26,
         19,
         -67,
         21,
         122,
         119,
         -127,
         0,
         10,
         98,
         -19,
         27,
         -35,
         32,
         -89,
         -79,
         71,
         2,
         -112,
         -34,
         -125,
         9,
         115,
         -22,
         110,
         121,
         -119,
         113,
         -89
      };
      _b_5692ee[55] = new byte[]{
         19,
         -87,
         109,
         5,
         -19,
         74,
         -118,
         -26,
         -38,
         101,
         64,
         40,
         -11,
         -11,
         34,
         49,
         -65,
         -11,
         93,
         36,
         -98,
         13,
         98,
         98,
         88,
         -123,
         95,
         50,
         11,
         107,
         33,
         -48,
         102,
         -68,
         88,
         95,
         -19,
         41,
         -91,
         -66,
         -66,
         111,
         83,
         7,
         -83,
         -99,
         56,
         47,
         -67,
         -8,
         64,
         34,
         -106,
         86,
         118,
         11,
         65,
         -94,
         41,
         29,
         8,
         24,
         81,
         -46,
         18,
         -78
      };
      _b_5692ee[56] = new byte[]{-98, -44, -28, 40, 121, 94, 19, -48, 73, 31, -10, 103, 112, -10, -116, 60};
      _b_5692ee[57] = new byte[]{11, -124, -118, -117, -12, 11, 52, 86, -34, 63, -47, -57, -105, -85, -128, -28, -77, -86, -113, -121};
      _b_5692ee[58] = new byte[]{
         -32,
         47,
         20,
         32,
         30,
         -50,
         -48,
         -70,
         39,
         -22,
         40,
         63,
         113,
         67,
         63,
         46,
         107,
         93,
         1,
         39,
         102,
         -54,
         74,
         27,
         -104,
         44,
         127,
         97,
         -116,
         -98,
         90,
         -81,
         -30,
         75,
         29,
         113,
         16,
         -51,
         -65,
         -64,
         58,
         -38,
         78,
         87,
         118,
         80,
         54,
         125,
         87,
         0,
         49,
         49,
         19,
         -1,
         13,
         33,
         -124,
         90,
         55,
         116,
         -12
      };
   }

   private static void _str_chunk_6() {
      _b_5692ee[59] = new byte[]{
         -37,
         -116,
         79,
         -44,
         79,
         97,
         -98,
         7,
         9,
         75,
         98,
         -93,
         61,
         -57,
         14,
         -74,
         125,
         -39,
         106,
         -97,
         41,
         40,
         64,
         -23,
         -123,
         -107,
         11,
         -106,
         -64,
         91,
         18,
         38,
         -81,
         -64,
         13,
         -72,
         84,
         122,
         -120,
         18,
         14,
         82,
         77,
         -5,
         63,
         -84,
         20,
         -108,
         19,
         -63,
         9,
         -60,
         94,
         119,
         84,
         -6
      };
      _b_5692ee[60] = new byte[]{
         -3,
         118,
         -121,
         -73,
         2,
         -10,
         41,
         117,
         41,
         -67,
         -69,
         -14,
         98,
         48,
         -37,
         -28,
         60,
         45,
         -69,
         -42,
         88,
         -81,
         -7,
         -7,
         -69,
         124,
         -38,
         -82,
         -14,
         -43,
         -55,
         98,
         -2,
         2,
         -85,
         -57,
         118,
         -70,
         56,
         121,
         12,
         -33,
         -33,
         -116,
         76,
         32,
         -55,
         -45,
         82,
         62,
         -42,
         -80,
         30,
         -90,
         -60,
         -101,
         -74,
         94,
         -76,
         -81,
         -14,
         -58,
         -55,
         98,
         -1,
         21,
         -58,
         -74,
         113,
         -105,
         58,
         120,
         80,
         -35,
         -86,
         -102
      };
      _b_5692ee[61] = new byte[]{
         103,
         -44,
         -66,
         75,
         -103,
         53,
         118,
         -16,
         -53,
         21,
         -99,
         80,
         -21,
         -97,
         -5,
         109,
         -2,
         -17,
         -17,
         22,
         -124,
         13,
         -64,
         95,
         33,
         -34,
         -29,
         124,
         36,
         102,
         -123,
         -120,
         6,
         -91,
         -109,
         125,
         -24,
         55,
         89,
         -88,
         -88,
         16,
         -109,
         102,
         -127,
         -123,
         -15,
         101,
         -47,
         -73,
         -20,
         108,
         -26,
         17,
         -35,
         66,
         35,
         -91,
         -116
      };
      _b_5692ee[62] = new byte[]{
         -27, 79, -23, -87, 27, -82, 33, 18, 73, -99, -54, -74, 111, 29, -88, -113, 124, 116, -28, -86, 94, -81, -68, -85, -101, 126, -105, -83, -5, -4
      };
      _b_5692ee[63] = new byte[]{-40, 25, 33, 77, 83, -60, -5, -112, 9, -57, 35, 99, 73, 46, 125, 30, 24, 85, 113};
      _b_5692ee[64] = new byte[]{-9, -96, 88, 47, 124, 108, -25, -5, 62, 112, 117, 88, 17, -22, 8, 75, 92, -28, 100, 75, 93, 6, 76};
      _b_5692ee[65] = new byte[]{
         45, -100, -112, -114, -90, 65, 72, 93, -8, 74, -66, -61, -82, -48, -43, -4, -109, -45, -96, -14, -88, 99, -118, -43, 18, -97, -5, -107, 65, 44
      };
   }

   private static void _str_chunk_7() {
      _b_5692ee[66] = new byte[]{
         52,
         53,
         -53,
         104,
         -75,
         -53,
         19,
         -81,
         -9,
         -28,
         -26,
         31,
         -45,
         118,
         -29,
         20,
         -83,
         15,
         -102,
         11,
         -115,
         -101,
         -90,
         80,
         10,
         66,
         -120,
         56,
         41,
         -42,
         -104,
         -29,
         70,
         85,
         -1,
         29,
         -108,
         -96,
         118,
         -90,
         -125,
         -21,
         -55,
         70,
         -91,
         3
      };
      _b_5692ee[67] = new byte[]{57, 3, 3, -54, -78, -34, -34, 22, -20, -60, 32, -102, -88, 111, 40, -93, -108, 93, 53, -96, -91, -45, 81};
      _b_5692ee[68] = new byte[]{64, 103, 58, -92, -44, -105, -30, 122, -121, -79, 14, -4, -2, 83, 116, -53, -23, 54, 16, -39};
      _b_5692ee[69] = new byte[]{
         38, 123, 114, 6, -72, -118, -94, -47, -8, -91, 112, 41, -94, 34, 46, 85, -25, 37, 68, 106, -93, -124, 105, 68, 105, 109, 57, 99, 69, -66, 19, -117
      };
      _b_5692ee[70] = new byte[]{
         108,
         102,
         -83,
         -69,
         -110,
         -121,
         122,
         33,
         -81,
         -91,
         -120,
         -96,
         -3,
         10,
         -122,
         -23,
         -71,
         76,
         -127,
         -105,
         -4,
         -69,
         -56,
         -93,
         39,
         74,
         -98,
         -7,
         99,
         -74,
         -15,
         3,
         1,
         1,
         -22,
         -30
      };
      _b_5692ee[71] = new byte[]{-93, -94, -27, 67, 40, 127, 51, -108, 98, 105, -38, 27, 29, -106, -84, 46, 4, -9, -40, 50, 59, 122, -112, 24, -42};
      _b_5692ee[72] = new byte[]{
         -109,
         -23,
         28,
         -35,
         24,
         52,
         -28,
         46,
         102,
         31,
         50,
         -80,
         48,
         -123,
         121,
         -113,
         13,
         -90,
         23,
         -118,
         61,
         12,
         72,
         -122,
         -9,
         -100,
         88,
         -60,
         -1,
         3,
         36,
         39,
         -110
      };
      _b_5692ee[73] = new byte[]{-45, -107, 84, -27, 45, 118, -77, 6, 26, 89, 121, -56, 53, -55, 27, -47, 127, -55, 100, -60, 94, 55, 78, -100};
      _b_5692ee[74] = new byte[]{
         66,
         -73,
         -113,
         68,
         -68,
         38,
         49,
         -48,
         -73,
         122,
         -80,
         70,
         -4,
         -125,
         -52,
         113,
         -26,
         -31,
         -70,
         111,
         -40,
         111,
         -105,
         38,
         111,
         -76,
         -28,
         5,
         46,
         6,
         -58,
         -26,
         67,
         -43,
         -52,
         107,
         -68,
         33,
         36,
         -48,
         -73,
         30,
         -70,
         85,
         -45,
         -37,
         -92,
         112,
         -25,
         -13,
         -66,
         111,
         -43,
         124,
         -29,
         106,
         127,
         -45,
         -88,
         11
      };
   }

   private static void _str_chunk_8() {
      _b_5692ee[75] = new byte[]{
         32, -3, -58, -8, -85, 32, 55, 18, -59, 19, -62, -104, -120, -122, -102, -10, -30, -74, -33, -30, -92, 78, -33, -41, 107, -43, -11, -32, 76, 85
      };
      _b_5692ee[76] = new byte[]{37, 12, -1, 90, -82, -47, 34, -122, -16, -53, -36, 10, -76, 96, -44, 53, -99, 64, -11, 73, -75, -57, -127, 18, 96, 22, -69, 9};
      _b_5692ee[77] = new byte[]{
         -56,
         -67,
         38,
         52,
         67,
         113,
         -104,
         -114,
         113,
         5,
         18,
         126,
         66,
         -21,
         104,
         81,
         94,
         -1,
         16,
         91,
         78,
         119,
         89,
         97,
         -110,
         -93,
         106,
         121,
         -69,
         108,
         117,
         -64,
         -77,
         -57,
         27,
         97,
         92,
         74,
         -13,
         -12,
         15,
         124,
         3,
         117,
         87,
         -2,
         85,
         63,
         113,
         -24,
         11,
         112,
         82,
         126,
         90,
         127,
         -98,
         -74,
         123,
         44,
         -92,
         87,
         30,
         -81,
         -33,
         -34,
         60,
         55,
         68,
         99,
         -97,
         -36,
         15,
         18,
         13,
         0,
         40,
         -101,
         121,
         73,
         9
      };
      _b_5692ee[78] = new byte[]{94, 62, 30, -106, -43, -29, -33, 74, -117, -11, 40, -36, -42, 101, 66, -44};
      _b_5692ee[79] = new byte[]{
         -52, 119, -103, 113, 71, -86, 37, -36, 112, -71, -89, 59, 70, 60, -36, 9, 114, 27, -86, 26, 90, -75, -43, 53, -105, 103, -61, 105, -96, -116
      };
      _b_5692ee[80] = new byte[]{
         96,
         50,
         -47,
         -45,
         -21,
         -17,
         109,
         126,
         -36,
         -3,
         -27,
         -109,
         -28,
         120,
         -100,
         -79,
         -58,
         109,
         -22,
         -105,
         -11,
         -15,
         -81,
         -109,
         53,
         33,
         -122,
         -96,
         44,
         -23,
         -118,
         59,
         9,
         95,
         -31,
         -90,
         -60,
         -89,
         25,
         105,
         -70,
         -44,
         -117,
         -117,
         -124,
         81,
         -121,
         -78,
         -40,
         96,
         -31,
         -91,
         -8,
         -20,
         -72,
         -120,
         4,
         71,
         -107,
         -54,
         12,
         -49,
         -24,
         41,
         97,
         36,
         -28,
         -104
      };
      _b_5692ee[81] = new byte[]{-80, -60, 8, -83, 59, 25, -35, 106, 98, 9, 38, -32, 51, -104, 90, -56, 23, -111, 63, -63, 53, 42};
   }

   private static void _str_chunk_9() {
      _b_5692ee[82] = new byte[]{
         95,
         100,
         67,
         15,
         -42,
         -114,
         -103,
         -44,
         -120,
         -77,
         119,
         87,
         -31,
         80,
         8,
         106,
         -20,
         40,
         73,
         28,
         -35,
         -120,
         81,
         85,
         119,
         103,
         44,
         21,
         52,
         -99,
         115,
         -12,
         72,
         7,
         89,
         12,
         -44,
         -13
      };
      _b_5692ee[83] = new byte[]{54, -40, 122, -77, -56, 57, -58, 68, -118, 19, 69, -87, -66, -97, 6, -126, -103, -111, 42, -115, -115, 122, 96};
      _b_5692ee[84] = new byte[]{
         -70,
         29,
         -78,
         72,
         49,
         -64,
         101,
         -113,
         110,
         -51,
         -122,
         2,
         35,
         93,
         -26,
         33,
         29,
         72,
         -104,
         36,
         34,
         -36,
         -46,
         19,
         -34,
         104,
         -10,
         81,
         -42,
         -9,
         -118,
         -78,
         -10,
         8,
         -121,
         18,
         71,
         -2,
         15
      };
      _b_5692ee[85] = new byte[]{
         18,
         126,
         -19,
         42,
         -103,
         -78,
         82,
         -9,
         -38,
         -96,
         -17,
         5,
         -118,
         49,
         -87,
         75,
         -84,
         43,
         -56,
         97,
         -32,
         -79,
         -120,
         127,
         87,
         100,
         -69,
         79,
         125,
         -77,
         -74,
         -63,
         127,
         18,
         -48,
         66,
         -120,
         -111,
         81,
         -121,
         -82,
         -96,
         -17,
         4,
         -125,
         73,
         -79,
         121,
         -46,
         50,
         -16,
         56,
         -105,
         -127,
         -9,
         113,
         44,
         8,
         -54
      };
      _b_5692ee[86] = new byte[]{93, -45, 36, -124, -42, 14, -104, 41, -31, 24, 27, -44, -43, -117, 97, -10, -53, -118, 19, -24, -83, 3, 118};
      _b_5692ee[87] = new byte[]{
         12, -33, 92, 102, -97, 37, -114, -75, -33, 17, 121, 62, -78, -21, 116, 97, -50, -16, 31, 121, -14, 47, 55, 63, 60, -35, 109, 125, 27, 111
      };
      _b_5692ee[88] = new byte[]{14, 42, -108, -63, -123, -9, 66, 31, -57, -22, -71, -89};
      _b_5692ee[89] = new byte[]{
         81, -119, -49, -93, -38, 84, 115, 14, -19, 95, -5, -1, -56, -22, -116, -49, -12, -37, -54, -41, -57, 75, -72, -16, 3, -114, -125, -69, 61, 114
      };
      _b_5692ee[90] = new byte[]{
         84,
         -45,
         6,
         103,
         -86,
         66,
         -72,
         -13,
         -80,
         121,
         72,
         3,
         -51,
         -119,
         94,
         73,
         -62,
         -128,
         51,
         74,
         -49,
         35,
         122,
         117,
         13,
         -53,
         74,
         73,
         60,
         30,
         61,
         -57,
         30,
         -62,
         69
      };
   }

   private static void _str_chunk_10() {
      _b_5692ee[91] = new byte[]{
         -3,
         50,
         62,
         -97,
         116,
         -91,
         -126,
         50,
         65,
         -48,
         20,
         -59,
         80,
         112,
         21,
         -33,
         107,
         0,
         28,
         -7,
         6,
         -29,
         37,
         -70,
         -106,
         54,
         71,
         -125,
         -73,
         -22,
         1,
         99,
         -118,
         80,
         11,
         -63,
         0,
         -92,
         -10,
         126,
         80,
         -103,
         103,
         -92,
         10,
         100,
         112,
         -21,
         82,
         101,
         2,
         -11,
         88,
         -9,
         64,
         -52,
         -61,
         49,
         68
      };
      _b_5692ee[92] = new byte[]{-28, -64, 102, 121, 111, 29, -77, -66, 54, 13, 94, 51, 106, -115, 35, 20, 75, -98, 75, 29, 95};
      _b_5692ee[93] = new byte[]{
         45,
         103,
         -95,
         -126,
         -45,
         -122,
         29,
         117,
         -111,
         -75,
         -126,
         -107,
         -83,
         57,
         -13,
         -95,
         -69,
         34,
         -106,
         -87,
         -91,
         -66,
         -44,
         -93,
         121,
         119,
         -9,
         -70,
         73,
         -84,
         -14,
         55,
         75,
         12,
         -76,
         -72,
         -76,
         -100,
         112,
         18,
         -41,
         -82,
         -107,
         -123,
         -100,
         62,
         -18,
         -86,
         -126,
         62,
         -97,
         -82,
         -120,
         -88,
         -39,
         -102,
         121,
         115,
         -112,
         -75,
         127,
         -48,
         -103
      };
      _b_5692ee[94] = new byte[]{-89, -74, -102};
      _b_5692ee[95] = new byte[]{
         -24,
         -106,
         16,
         78,
         22,
         7,
         -82,
         -38,
         12,
         60,
         94,
         42,
         100,
         -36,
         68,
         123,
         75,
         -56,
         42,
         126,
         116,
         87,
         101,
         93,
         -85,
         -75,
         73,
         112,
         -116,
         64,
         93,
         -5,
         -114,
         -22,
         43,
         120,
         114,
         108,
         -54,
         -46,
         71,
         72,
         3,
         62,
         15
      };
      _b_5692ee[96] = new byte[]{
         -66,
         -57,
         72,
         -84,
         64,
         38,
         -12,
         91,
         2,
         21,
         107,
         -69,
         62,
         -103,
         26,
         -113,
         40,
         -126,
         127,
         -121,
         54,
         30,
         61,
         -115,
         -22,
         -41,
         30,
         -108,
         -38,
         12,
         27,
         25,
         -40,
         -84,
         93,
         -106,
         39,
         60,
         -103,
         60,
         68,
         14,
         124,
         -85,
         90,
         -124,
         42,
         -8,
         126
      };
      _b_5692ee[97] = new byte[]{
         100,
         87,
         -128,
         11,
         -102,
         -58,
         62,
         -97,
         -128,
         -3,
         -50,
         111,
         -7,
         26,
         -55,
         60,
         -49,
         21,
         -96,
         53,
         -50,
         -16,
         -5,
         19,
         42,
         116,
         -51,
         46,
         29,
         -97,
         -57,
         -78,
         101,
         52,
         -117,
         86,
         -103
      };
      _b_5692ee[98] = new byte[]{52, 47, -4, 48};
   }

   private static void _str_chunk_11() {
      _b_5692ee[99] = new byte[]{41, 87, -13, -41, -41, -74, 36, 77, -22, -108, -42, -52, -72, 59, -40, -7, -126, 5, -58, -16, -84, -71, -19, -96};
      _b_5692ee[100] = new byte[]{-109, -117, 42, 111, 26, 125, -16, -82, 80, 91, 15, 55, 45, -65};
      _b_5692ee[101] = new byte[]{
         -98, -75, 101, -55, 21, 104, -72, 21, 75, 114, 70, -103, 15, -39, 78, -90, 38, -7, 111, -38, 21, 124, 5, -126, -56, -87, 56, -92, -52
      };
      _b_5692ee[102] = new byte[]{75, -52, -110, -28, -9, 89, 100, 83, -86, 42, -121, -56, -12, -3};
      _b_5692ee[103] = new byte[]{56, -51, -54, 74, -33, 73, 99, -15, -106, 101, -61, 105, -63, -27, -93, 83, -76, -27, -49, 91, -53, 106, -107, 104};
      _b_5692ee[104] = new byte[]{127, 52, 20, -72, -61, -90, -1, 1, -116};
      _b_5692ee[105] = new byte[]{-45, 85, 74, 10, 99, -40, -76};
      _b_5692ee[106] = new byte[]{-50, 99, 116, 104, 37};
      _b_5692ee[107] = new byte[]{-74, -83, -76, -62, 73, 44};
   }

   private String _native_api_104(String var1) {
      if ((8873 * 8874 & 1) != 0) {
         throw null;
      } else if (!_jvm_bridge_135(var1)) {
         return _jvm_bridge_136(this, var1);
      } else {
         synchronized (this.sqlCache) {
            String var3 = this.sqlCache.get(var1);
            if (var3 != null) {
               return var3;
            }
         }

         String var11 = _jvm_bridge_137(this, var1);
         int var12 = var1.length() + var11.length();
         if (var12 <= -264755666 + 264772050) {
            synchronized (this.sqlCache) {
               String var5 = this.sqlCache.put(var1, var11);
               if (var5 != null) {
                  this.cachedCharacters = this.cachedCharacters - (var1.length() + var5.length());
               }

               this.cachedCharacters += var12;
               Iterator var6 = this.sqlCache.entrySet().iterator();

               while (
                  (this.sqlCache.size() > (229298139 ^ -229297883) + ((229298139 & -229297883) << 1) || this.cachedCharacters > -143895217 + 143960753)
                     && var6.hasNext()
               ) {
                  Entry var7 = (Entry)var6.next();
                  this.cachedCharacters = this.cachedCharacters - (((String)var7.getKey()).length() + ((String)var7.getValue()).length());
                  var6.remove();
               }
            }
         }

         return var11;
      }
   }

   private static boolean _native_api_105(String var0) {
      switch ((5301 * 5302 & 1) != 0 ? 175518470 : 663194187) {
         case 175518470:
            throw null;
         case 663194187:
            switch (var0.length() > (213669072 ^ -213660880) + ((213669072 & -213660880) << 1) ? -890294511 : -441493835) {
               case -890294511:
                  return ((-32704981 + 32704981) != 0);
               case -441493835:
                  int var1 = (142443657 ^ -142443657) + ((142443657 & -142443657) << 1);

                  while (true) {
                     switch (var1 < var0.length() ? -1799121769 : 999591534) {
                        case -1799121769:
                           switch (var0.charAt(var1) <= (251573648 ^ -251573616) + ((251573648 & -251573616) << 1) ? -1279971166 : -2109099367) {
                              case -2109099367:
                                 break;
                              case -1279971166:
                                 var1++;
                                 switch (-1212911531) {
                                    case -1212911531:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 999591534:
                           return ((switch (!_jvm_bridge_138(
                                 var0,
                                 var1,
                                 new String(
                                    new char[]{
                                       (char)('鷨' ^ '鶻'),
                                       (char)(25970 ^ 25911),
                                       (char)('쯴' ^ '쮸'),
                                       (char)('葚' ^ '萟'),
                                       (char)('霦' ^ '靥'),
                                       (char)('\ueb81' ^ '\uebd5')
                                    }
                                 )
                              )
                              ? 1169343796
                              : 342686798) {
                              case 1169343796 -> {
                                 switch (!_jvm_bridge_139(
                                       var0,
                                       var1,
                                       new String(
                                          new char[]{
                                             (char)('윥' ^ '읬'),
                                             (char)(23189 ^ 23259),
                                             (char)(22588 ^ 22639),
                                             (char)(18010 ^ 17951),
                                             (char)(25422 ^ 25372),
                                             (char)('쫣' ^ '쪷')
                                          }
                                       )
                                    )
                                    ? -1291695136
                                    : 187952078) {
                                    case -1291695136:
                                       label90:
                                       switch (!_jvm_bridge_140(
                                             var0,
                                             var1,
                                             new String(
                                                new char[]{
                                                   (char)(28217 ^ 28268),
                                                   (char)('됛' ^ '둋'),
                                                   (char)('難' ^ '隧'),
                                                   (char)('뵏' ^ '봎'),
                                                   (char)('骒' ^ '髆'),
                                                   (char)(15493 ^ 15552)
                                                }
                                             )
                                          )
                                          ? 1099349942
                                          : -76119889) {
                                          case -76119889:
                                             break;
                                          case 1099349942:
                                             switch (!_jvm_bridge_141(
                                                   var0,
                                                   var1,
                                                   new String(
                                                      new char[]{
                                                         (char)(8918 ^ 8850),
                                                         (char)('ꨮ' ^ 'ꩫ'),
                                                         (char)(19151 ^ 19075),
                                                         (char)('\ue713' ^ '\ue756'),
                                                         (char)(32213 ^ 32129),
                                                         (char)(7646 ^ 7579)
                                                      }
                                                   )
                                                )
                                                ? 367104456
                                                : -1186008323) {
                                                case -1186008323:
                                                   break label90;
                                                case 367104456:
                                                   switch (_jvm_bridge_142(
                                                         var0,
                                                         var1,
                                                         new String(
                                                            new char[]{
                                                               (char)(31611 ^ 31529),
                                                               (char)(27207 ^ 27138),
                                                               (char)('蘬' ^ '虼'),
                                                               (char)(5021 ^ 5073),
                                                               (char)('ꧻ' ^ 'ꦺ'),
                                                               (char)('뇖' ^ '놕'),
                                                               (char)('며' ^ '먵')
                                                            }
                                                         )
                                                      )
                                                      ? 570419216
                                                      : 133036734) {
                                                      case 133036734:
                                                         yield 1977389603 ^ 1977389603;
                                                      case 570419216:
                                                         break label90;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 187952078:
                                       break;
                                    default:
                                       throw null;
                                 }
                              }
                              case 342686798 -> {
                                 yield 713851455 ^ 713851454;
                                 switch (-1096514613) {
                                    case -1096514613:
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
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_106(String var0, int var1, String var2) {
      switch ((3180 * 3181 & 1) != 0 ? 977974125 : 2100917891) {
         case 977974125:
            throw null;
         case 2100917891:
            int var3 = var1 + var2.length();

            return ((switch (var3 < var0.length() ? -1057927368 : -839401596) {
               case -1057927368 -> {
                  switch (var0.charAt(var3) <= -167082040 + 167082072 ? 1462351703 : 2084315652) {
                     case 1462351703:
                        switch (var0.regionMatches(((-244412930 + 244412931) != 0), var1, var2, -255395989 + 255395989, var2.length())
                           ? -930606974
                           : 1523650406) {
                           case -930606974:
                              yield (184624371 ^ -184624370) + ((184624371 & -184624370) << 1);
                              switch (-82229259) {
                                 case -82229259:
                                 default:
                                    throw null;
                              }
                           case 1523650406:
                              break;
                           default:
                              throw null;
                        }
                     case 2084315652:
                        break;
                     default:
                        throw null;
                  }
               }
               case -839401596 -> -101742089 + 101742089;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private boolean _native_api_107() {
      switch ((2900 * 2901 & 1) != 0 ? -680658296 : 1337888044) {
         case -680658296:
            throw null;
         case 1337888044:
            return this.mysql;
         default:
            throw null;
      }
   }

   private String _native_api_108(String var1) {
      if ((887 * 888 & 1) != 0) {
         throw null;
      } else if (this.mysql
         && !this.prefix.isEmpty()
         && !var1.startsWith(this.prefix)
         && !Set.of(
               new String(
                  new char[]{
                     (char)('ꐹ' ^ 'ꑊ'),
                     (char)(8578 ^ 8691),
                     (char)('췜' ^ '춰'),
                     (char)(24947 ^ 24858),
                     (char)(22316 ^ 22360),
                     (char)(9973 ^ 9872),
                     (char)(19059 ^ 18988),
                     (char)('뿣' ^ '뾎'),
                     (char)('ꓦ' ^ 'ꒇ'),
                     (char)('鵬' ^ '鴟'),
                     (char)(14988 ^ 15096),
                     (char)(7675 ^ 7582),
                     (char)('뺇' ^ '뻵')
                  }
               ),
               new String(
                  new char[]{
                     (char)('뢄' ^ '룷'),
                     (char)('\ue6be' ^ '\ue6cf'),
                     (char)(5086 ^ 5042),
                     (char)('錮' ^ '鍇'),
                     (char)('\ue95e' ^ '\ue92a'),
                     (char)(23517 ^ 23480),
                     (char)('\ue270' ^ '\ue22f'),
                     (char)('ꋗ' ^ 'ꊤ'),
                     (char)('\uebbd' ^ '\uebde'),
                     (char)('\uef70' ^ '\uef18'),
                     (char)(7485 ^ 7512),
                     (char)(24279 ^ 24250),
                     (char)('陇' ^ '阦')
                  }
               ),
               _str_7e7833(0, 307843293),
               _str_7e7833(1, -1938838926),
               _str_7e7833(2, 775378503)
            )
            .contains(var1.toLowerCase(Locale.ROOT))) {
         String var10000 = this.prefix;
         String var5 = var1.toLowerCase(Locale.ROOT);
         String var4 = var10000;
         String var2 = var4 + var5;
         if (var2.length() <= (-43735708 ^ -43735772)) {
            return var2;
         } else {
            try {
               byte[] var3 = MessageDigest.getInstance(_str_7e7833(3, -922817991)).digest(var2.getBytes(StandardCharsets.UTF_8));
               var10000 = var2.substring(-1185220894 ^ -1185220894, (128859680 ^ -128859633) + ((128859680 & -128859633) << 1));
               var5 = HexFormat.of().formatHex(var3, -54711069 + 54711069, -218470836 + 218470844);
               var4 = var10000;
               return var4 + _str_7e7833(4, 1787194713) + var5;
            } catch (Exception var6) {
               throw new IllegalStateException(var6);
            }
         }
      } else {
         return var1;
      }
   }

   private static List<String> _native_api_109(String var0) {
      switch ((6570 * 6571 & 1) != 0 ? 1340205894 : 1756873235) {
         case 1340205894:
            throw null;
         case 1756873235:
            ArrayList var1 = new ArrayList();
            int var2 = -268281478 ^ -268281478;
            int var3 = -235849821 + 235849821;
            int var4 = 68383061 ^ 68383061;
            int var5 = (217849233 ^ -217849233) + ((217849233 & -217849233) << 1);

            while (true) {
               switch (var5 < var0.length() ? -1023686019 : 1439640546) {
                  case -1023686019:
                     char var6 = var0.charAt(var5);
                     label155:
                     switch (var4 != 0 ? -605361149 : -1449917672) {
                        case -1449917672:
                           switch (var6 != (238198647 ^ -238198608) + ((238198647 & -238198608) << 1) ? -1532437162 : -2133272152) {
                              case -1532437162:
                                 switch (var6 != (131136251 ^ -131136217) + ((131136251 & -131136217) << 1) ? -1712477084 : -1379859141) {
                                    case -1712477084:
                                       switch (var6 == -267919489 + 267919585 ? -38219495 : -966605620) {
                                          case -966605620:
                                             switch (var6 == (72433683 ^ -72433643) + ((72433683 & -72433643) << 1) ? 1609674632 : -19915105) {
                                                case -19915105:
                                                   switch (var6 == -264839420 + 264839461 ? -397304613 : -1775842731) {
                                                      case -1775842731:
                                                         switch (var6 == -126070446 + 126070490 ? 1383867055 : 1743950386) {
                                                            case 1383867055:
                                                               switch (var2 == 0 ? -277017939 : 1882925727) {
                                                                  case -277017939:
                                                                     var1.add(var0.substring(var3, var5).trim());
                                                                     var3 = var5 + (126250415 ^ -126250414) + ((126250415 & -126250414) << 1);
                                                                  case 1882925727:
                                                                     break label155;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1743950386:
                                                               break label155;
                                                            default:
                                                               throw null;
                                                         }
                                                      case -397304613:
                                                         var2--;
                                                         switch (-731148694) {
                                                            case -731148694:
                                                               break label155;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 1609674632:
                                                   var2++;
                                                   switch (1015803952) {
                                                      case 1015803952:
                                                         break label155;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case -38219495:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case -1379859141:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -2133272152:
                                 var4 = var6;
                                 switch (-1720930663) {
                                    case -1720930663:
                                       break label155;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -605361149:
                           switch (var6 == var4 ? 623405597 : 1373516864) {
                              case 623405597:
                                 switch (var5 != 0 ? 1460897883 : 150193951) {
                                    case 1460897883:
                                       switch (var0.charAt(var5 - (-154487964 + 154487965)) != -194762367 + 194762459 ? 1796770288 : 191572251) {
                                          case 191572251:
                                             break label155;
                                          case 1796770288:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case 150193951:
                                       var4 = (132372798 ^ -132372798) + ((132372798 & -132372798) << 1);
                                       switch (38319357) {
                                          case 38319357:
                                             break label155;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 1373516864:
                                 break label155;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     var5++;
                     switch (-2066217079) {
                        case -2066217079:
                           continue;
                        default:
                           throw null;
                     }
                  case 1439640546:
                     var1.add(var0.substring(var3).trim());
                     return var1;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private String _native_api_110(String var1) {
      switch ((9021 * 9022 & 1) != 0 ? 1115810858 : 1824587567) {
         case 1115810858:
            throw null;
         case 1824587567:
            switch (!_jvm_bridge_143().matcher(var1.stripLeading()).matches() ? 1711944415 : 2069787552) {
               case 1711944415:
                  return var1;
               case 2069787552:
                  int var2 = var1.indexOf(806554335 ^ 806554359);
                  int var3 = var1.lastIndexOf(-100838626 + 100838667);
                  switch (var2 >= 0 ? -1498430821 : 918346531) {
                     case -1498430821:
                        switch (var3 < var2 ? 257064558 : -2033072916) {
                           case -2033072916:
                              List var4 = _jvm_bridge_144(var1.substring(var2 + -215750583 + 215750584, var3));
                              HashSet var5 = new HashSet();
                              String var6 = null;
                              Iterator var7 = var4.iterator();

                              label322:
                              while (true) {
                                 switch (var7.hasNext() ? 1211031791 : -1467321267) {
                                    case -1467321267:
                                       ArrayList var17 = new ArrayList();
                                       HashSet var18 = new HashSet();
                                       Iterator var19 = var4.iterator();

                                       while (true) {
                                          switch (var19.hasNext() ? 153647970 : -335645900) {
                                             case -335645900:
                                                switch (this.mysql ? -1402645528 : 996607327) {
                                                   case -1402645528:
                                                      Matcher var20 = _jvm_bridge_170().matcher(var1);
                                                      switch (var20.find() ? -1758472012 : 1960894480) {
                                                         case -1758472012:
                                                            this.textColumns
                                                               .put(
                                                                  var20.group((264610808 ^ -264610807) + ((264610808 & -264610807) << 1))
                                                                     .toLowerCase(Locale.ROOT),
                                                                  var18
                                                               );
                                                         case 1960894480:
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 996607327:
                                                      String var21 = var1.substring(var3 + -30293861 + 30293862);
                                                      switch (!this.mysql ? -1901274115 : 281895234) {
                                                         case -1901274115:
                                                            var21 = _jvm_bridge_171().matcher(var21).replaceAll("");
                                                         case 281895234:
                                                            String var36 = var1.substring(
                                                               (191017332 ^ -191017332) + ((191017332 & -191017332) << 1),
                                                               var2 + (253477831 ^ -253477830) + ((253477831 & -253477830) << 1)
                                                            );
                                                            String var15 = String.join(_str_7e7833(21, -388674778), var17);
                                                            String var34 = var36;
                                                            return var34 + var15 + _str_7e7833(22, -1969447284) + var21;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 153647970:
                                                String var22 = (String)var19.next();
                                                String var31 = _jvm_bridge_153().split(var22, -132317564 + 132317566)[(160347430 ^ -160347430)
                                                      + ((160347430 & -160347430) << 1)]
                                                   .replace(_str_7e7833(5, 88973374), "")
                                                   .replace(_str_7e7833(6, -1491774141), "");

                                                int var10000 = switch (!_jvm_bridge_154().matcher(var22).matches() ? -1752811884 : 346508637) {
                                                   case -1752811884 -> {
                                                      yield 1304065012 ^ 1304065013;
                                                      switch (1534335217) {
                                                         case 1534335217:
                                                         default:
                                                            throw null;
                                                      }
                                                   }
                                                   case 346508637 -> -127496810 + 127496810;
                                                   default -> throw null;
                                                };

                                                String var29;
                                                int var32 = var10000;
                                                label297:
                                                switch (this.mysql ? -7790389 : 1511314578) {
                                                   case -7790389:
                                                      var29 = _jvm_bridge_155().matcher(var22).replaceAll(_str_7e7833(7, 1104991508));
                                                      switch (var32 != 0 ? 1829810377 : -720790615) {
                                                         case -720790615:
                                                            break label297;
                                                         case 1829810377:
                                                            var29 = _jvm_bridge_156().matcher(var29).replaceFirst(_str_7e7833(8, -471612703));
                                                            boolean var33 = var5.contains(var31.toLowerCase(Locale.ROOT));
                                                            switch (_jvm_bridge_157().matcher(var29).matches() ? -743717508 : 556394198) {
                                                               case -743717508:
                                                                  Matcher var35 = _jvm_bridge_158().matcher(var29);
                                                                  String var10001 = switch (var33 ? 1997437445 : 1193433336) {
                                                                     case 1193433336 -> _str_7e7833(10, 1014196572);
                                                                     case 1997437445 -> {
                                                                        yield _str_7e7833(9, -1649710614);
                                                                        switch (-484121120) {
                                                                           case -484121120:
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     default -> throw null;
                                                                  };

                                                                  var29 = var35.replaceAll(var10001);
                                                                  switch (!var33 ? 1925318065 : 89707177) {
                                                                     case 89707177:
                                                                        break;
                                                                     case 1925318065:
                                                                        var18.add(var31.toLowerCase(Locale.ROOT));
                                                                        break;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 556394198:
                                                                  var29 = _jvm_bridge_159().matcher(var29).replaceAll(_str_7e7833(11, -566576484));
                                                                  switch (var29.contains(_str_7e7833(10, 1014196572)) ? -7074347 : -1257742015) {
                                                                     case -7074347:
                                                                        var29 = _jvm_bridge_160().matcher(var29).replaceAll(_str_7e7833(12, 2026025359));
                                                                     case -1257742015:
                                                                        switch (var31.equals(var6) ? 1651194917 : -1574143969) {
                                                                           case 1651194917:
                                                                              var29 = _jvm_bridge_161().matcher(var29).replaceAll(_str_7e7833(13, 445266022));
                                                                           case -1574143969:
                                                                              switch (1594093295) {
                                                                                 case 1594093295:
                                                                                    break label297;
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
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1511314578:
                                                      var29 = _jvm_bridge_162().matcher(var22).replaceAll("");
                                                      var29 = _jvm_bridge_163().matcher(var29).replaceAll(_str_7e7833(14, -1252983988));
                                                      switch (var32 == 0 ? 1706619861 : 601785152) {
                                                         case 1706619861:
                                                            switch (var6 != null ? 875375036 : 1657609112) {
                                                               case 875375036:
                                                                  String var14 = Pattern.quote(var6);
                                                                  switch (var29.matches(_str_7e7833(15, 1461239067) + var14 + _str_7e7833(16, -248487025))
                                                                     ? 227227939
                                                                     : 556802584) {
                                                                     case 227227939:
                                                                        switch (-2124687525) {
                                                                           case -2124687525:
                                                                              continue;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 556802584:
                                                                        break;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 1657609112:
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 601785152:
                                                            switch (_jvm_bridge_164().matcher(var29).matches() ? 1923408495 : 112258879) {
                                                               case 112258879:
                                                                  var29 = _jvm_bridge_165().matcher(var29).replaceAll(_str_7e7833(17, -1812481425));

                                                                  var29 = _jvm_bridge_167().matcher(switch (var32 != 0 ? 242720039 : -1494387504) {
                                                                     case 242720039 -> {
                                                                        switch (var31.equals(var6) ? -485325316 : 121028243) {
                                                                           case -485325316:
                                                                              yield var31 + _str_7e7833(18, 230648351);
                                                                              switch (-54331136) {
                                                                                 case -54331136:
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           case 121028243:
                                                                              break;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     case -1494387504 -> _jvm_bridge_166().matcher(var29).replaceAll("");
                                                                     default -> throw null;
                                                                  }).replaceAll(_str_7e7833(19, -1404639128));
                                                                  var29 = _jvm_bridge_168().matcher(var29).replaceAll(_str_7e7833(20, 1309539163));
                                                                  var29 = _jvm_bridge_169().matcher(var29).replaceAll("");
                                                                  break label297;
                                                               case 1923408495:
                                                                  switch (209176408) {
                                                                     case 209176408:
                                                                        continue;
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

                                                var17.add(var29);
                                                switch (-726439905) {
                                                   case -726439905:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       }
                                    case 1211031791:
                                       String var8 = (String)var7.next();
                                       Matcher var9 = _jvm_bridge_145().matcher(var8);

                                       label319:
                                       while (true) {
                                          switch (var9.find() ? -1521477890 : 584586838) {
                                             case -1521477890:
                                                String[] var10 = _jvm_bridge_146().split(var9.group(-37436306 + 37436307));
                                                int var11 = var10.length;
                                                int var12 = (187261704 ^ -187261704) + ((187261704 & -187261704) << 1);

                                                while (true) {
                                                   switch (var12 < var11 ? 604491995 : 1091686881) {
                                                      case 604491995:
                                                         String var13 = var10[var12];
                                                         var5.add(
                                                            _jvm_bridge_147()
                                                               .matcher(
                                                                  var13.trim().replace(_str_7e7833(5, 88973374), "").replace(_str_7e7833(6, -1491774141), "")
                                                               )
                                                               .replaceAll("")
                                                               .toLowerCase(Locale.ROOT)
                                                         );
                                                         var12++;
                                                         switch (-1910193894) {
                                                            case -1910193894:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1091686881:
                                                         switch (-1144888488) {
                                                            case -1144888488:
                                                               continue label319;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                             case 584586838:
                                                switch (_jvm_bridge_148().matcher(var8).matches() ? -1522188130 : -1110197916) {
                                                   case -1522188130:
                                                      switch (!_jvm_bridge_149().matcher(var8).matches() ? -1016955592 : -709976090) {
                                                         case -1016955592:
                                                            var5.add(
                                                               _jvm_bridge_150().split(var8, -1899795 + 1899797)[(231145424 ^ -231145424)
                                                                     + ((231145424 & -231145424) << 1)]
                                                                  .replace(_str_7e7833(5, 88973374), "")
                                                                  .replace(_str_7e7833(6, -1491774141), "")
                                                                  .toLowerCase(Locale.ROOT)
                                                            );
                                                         case -709976090:
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -1110197916:
                                                      switch (_jvm_bridge_151().matcher(var8).matches() ? -655525006 : 472303693) {
                                                         case -655525006:
                                                            var6 = _jvm_bridge_152().split(var8, -52662804 + 52662806)[-1046587558 ^ -1046587558]
                                                               .replace(_str_7e7833(5, 88973374), "")
                                                               .replace(_str_7e7833(6, -1491774141), "");
                                                         case 472303693:
                                                            switch (-66524068) {
                                                               case -66524068:
                                                                  continue label322;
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
                                       }
                                    default:
                                       throw null;
                                 }
                              }
                           case 257064558:
                              break;
                           default:
                              throw null;
                        }
                     case 918346531:
                        return var1;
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

   private String _native_api_111(String var1) {
      switch ((4425 * 4426 & 1) != 0 ? 590381873 : 598159398) {
         case 590381873:
            throw null;
         case 598159398:
            String var2 = var1.trim();
            Matcher var3 = _jvm_bridge_172().matcher(var2);
            switch (this.mysql ? -1794732277 : -583760996) {
               case -1794732277:
                  switch (var3.matches() ? -966654748 : -1535048812) {
                     case -1535048812:
                        break;
                     case -966654748:
                        String var7 = _jvm_bridge_173(this, var3.group(-244767719 + 244767720));
                        return _str_7e7833(23, 614738743) + var7 + _str_7e7833(24, -949252004);
                     default:
                        throw null;
                  }
               case -583760996:
                  ArrayList var4;
                  var2 = _jvm_bridge_174(this, var2);
                  var4 = new ArrayList();
                  var2 = _jvm_bridge_175().matcher(var2).replaceAll(_jvm_bridge_176(var4));
                  label85:
                  switch (this.mysql ? 2110823439 : 1633185983) {
                     case 1633185983:
                        var2 = _jvm_bridge_197().matcher(var2).replaceAll(_str_7e7833(34, 285629952));
                        Matcher var22 = _jvm_bridge_198().matcher(var2);
                        switch (var22.find() ? 176720066 : 181012007) {
                           case 176720066:
                              String var10000 = var2.substring((12517289 ^ -12517289) + ((12517289 & -12517289) << 1), var22.start());
                              String var8 = _jvm_bridge_199().matcher(var2.substring(var22.end())).replaceAll(_str_7e7833(35, -1278351081));
                              String var25 = var10000;
                              var2 = var25 + _str_7e7833(36, 764779742) + var8;
                           case 181012007:
                              var2 = _jvm_bridge_200().matcher(var2).replaceAll(_str_7e7833(37, -866262045));
                              var2 = _jvm_bridge_201().matcher(var2).replaceAll("");
                              var2 = _jvm_bridge_202().matcher(var2).replaceAll(_str_7e7833(14, -1252983988));
                              break label85;
                           default:
                              throw null;
                        }
                     case 2110823439:
                        var2 = _jvm_bridge_177().matcher(var2).replaceAll(_jvm_bridge_178());
                        var2 = _jvm_bridge_179()
                           .matcher(_jvm_bridge_180().matcher(var2).replaceAll(_str_7e7833(25, 1630731637)))
                           .replaceAll(_str_7e7833(26, 66762650));
                        Matcher var5 = _jvm_bridge_181().matcher(var2);
                        switch (var5.find() ? 972307838 : -1832687555) {
                           case 972307838:
                              String var6 = _jvm_bridge_182().matcher(var5.group(-254815394 ^ -254815393)).replaceAll(_str_7e7833(27, -1115567454));
                              String var24 = var2.substring((63548766 ^ -63548766) + ((63548766 & -63548766) << 1), var5.start());
                              var2 = var24 + _str_7e7833(28, 1548345634) + var6;
                           case -1832687555:
                              switch (_jvm_bridge_183().matcher(var2).matches() ? 641377371 : 55354006) {
                                 case 641377371:
                                    var2 = _jvm_bridge_184().matcher(_jvm_bridge_185().matcher(var2).replaceFirst(_str_7e7833(29, -32430124))).replaceFirst("");
                                 case 55354006:
                                    var2 = _jvm_bridge_186().matcher(var2).replaceAll(_str_7e7833(30, -1730602661));
                                    var2 = _jvm_bridge_187().matcher(var2).replaceAll(_str_7e7833(31, 988842719));
                                    var2 = _jvm_bridge_188().matcher(var2).replaceAll(_jvm_bridge_189(this));
                                    var2 = _jvm_bridge_190().matcher(var2).replaceFirst(_jvm_bridge_191(this));
                                    switch (_jvm_bridge_192().matcher(var2).matches() ? -1347788421 : 1381142597) {
                                       case -1347788421:
                                          var2 = _jvm_bridge_193().matcher(var2).replaceFirst(_str_7e7833(32, -726185936));
                                          var2 = _jvm_bridge_194().matcher(var2).replaceFirst(_jvm_bridge_195(this));
                                       case 1381142597:
                                          var2 = _jvm_bridge_196().matcher(var2).replaceAll(_str_7e7833(33, 2004813320));
                                          switch (437709523) {
                                             case 437709523:
                                                break label85;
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
                     default:
                        throw null;
                  }

                  int var23 = (179744451 ^ -179744451) + ((179744451 & -179744451) << 1);

                  while (true) {
                     switch (var23 < var4.size() ? 2006314104 : -397358366) {
                        case -397358366:
                           return var2;
                        case 2006314104:
                           var2 = var2.replace(_str_7e7833(38, 1852114742) + var23 + _str_7e7833(39, 137103937), (CharSequence)var4.get(var23));
                           var23++;
                           switch (-1093877081) {
                              case -1093877081:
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
         default:
            throw null;
      }
   }

   private boolean _native_api_112(String var1) {
      switch ((2102 * 2103 & 1) != 0 ? -700736336 : -782680205) {
         case -782680205:
            return ((switch (this.mysql ? -1342280340 : -1892335696) {
               case -1342280340 -> {
                  switch (var1.stripLeading()
                        .regionMatches(
                           (((122006974 ^ -122006973) + ((122006974 & -122006973) << 1)) != 0),
                           (43070865 ^ -43070865) + ((43070865 & -43070865) << 1),
                           new String(
                              new char[]{
                                 (char)('鄦' ^ '酶'),
                                 (char)(13282 ^ 13232),
                                 (char)(6598 ^ 6535),
                                 (char)(30135 ^ 30192),
                                 (char)(21147 ^ 21206),
                                 (char)(27915 ^ 27978),
                                 (char)('쫁' ^ '쫡')
                              }
                           ),
                           (262674637 ^ -262674637) + ((262674637 & -262674637) << 1),
                           -1988098135 ^ -1988098130
                        )
                     ? -1139445284
                     : -524854180) {
                     case -1139445284:
                        switch (!_jvm_bridge_203().matcher(var1).matches() ? -2107088723 : -1356514597) {
                           case -2107088723:
                              yield -138033404 + 138033405;
                              switch (-1809316993) {
                                 case -1809316993:
                                 default:
                                    throw null;
                              }
                           case -1356514597:
                              break;
                           default:
                              throw null;
                        }
                     case -524854180:
                        break;
                     default:
                        throw null;
                  }
               }
               case -1892335696 -> 253387775 ^ 253387775;
               default -> throw null;
            }) != 0);
         case -700736336:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_113(Connection var1, String var2) {
      if ((9606 * 9607 & 1) != 0) {
         throw null;
      } else if (this.mysql && _jvm_bridge_204().matcher(var2).matches()) {
         Matcher var3 = _jvm_bridge_205().matcher(var2);
         if (!var3.find()) {
            return ((-1589023027 ^ -1589023027) != 0);
         } else {
            try (ResultSet var4 = var1.getMetaData()
                  .getIndexInfo(
                     var1.getCatalog(),
                     null,
                     _jvm_bridge_206(this, var3.group((132596203 ^ -132596201) + ((132596203 & -132596201) << 1))),
                     (((158968472 ^ -158968472) + ((158968472 & -158968472) << 1)) != 0),
                     (((187724747 ^ -187724747) + ((187724747 & -187724747) << 1)) != 0)
                  )) {
               while (var4.next()) {
                  if (var3.group((27524629 ^ -27524628) + ((27524629 & -27524628) << 1))
                     .equalsIgnoreCase(
                        var4.getString(
                           new String(
                              new char[]{
                                 (char)(25852 ^ 25781),
                                 (char)('豟' ^ '谑'),
                                 (char)(20142 ^ 20202),
                                 (char)(7629 ^ 7560),
                                 (char)('걡' ^ '갹'),
                                 (char)(8168 ^ 8119),
                                 (char)(21819 ^ 21877),
                                 (char)(10850 ^ 10787),
                                 (char)(14163 ^ 14110),
                                 (char)(23558 ^ 23619)
                              }
                           )
                        )
                     )) {
                     return ((-63850505 + 63850506) != 0);
                  }
               }
            }

            return ((-191225135 + 191225135) != 0);
         }
      } else {
         return (((29149979 ^ -29149979) + ((29149979 & -29149979) << 1)) != 0);
      }
   }

   private Connection _native_api_114(Connection var1) {
      switch ((9134 * 9135 & 1) != 0 ? 296505723 : 1871592193) {
         case 296505723:
            throw null;
         case 1871592193:
            ClassLoader var10000 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[(153526842 ^ -153526841) + ((153526842 & -153526841) << 1)];
            var10001[(228084095 ^ -228084095) + ((228084095 & -228084095) << 1)] = Connection.class;
            return (Connection)Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_207(this, var1));
         default:
            throw null;
      }
   }

   private Object _native_api_115(DatabaseMetaData var1) {
      switch ((4739 * 4740 & 1) != 0 ? 413196881 : -1705946214) {
         case -1705946214:
            ClassLoader var10000 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[697208937 ^ 697208936];
            var10001[-73371680 + 73371680] = DatabaseMetaData.class;
            return Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_208(this, var1));
         case 413196881:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_116(Statement var1, Connection var2, String var3) {
      switch ((5143 * 5144 & 1) != 0 ? -698126059 : -1942877655) {
         case -1942877655:
            Class<CallableStatement> var4 = switch (var1 instanceof CallableStatement ? 591355207 : 1378349100) {
               case 591355207 -> {
                  yield CallableStatement.class;
                  switch (1505920443) {
                     case 1505920443:
                     default:
                        throw null;
                  }
               }
               case 1378349100 -> {
                  switch (var1 instanceof PreparedStatement ? 1644059627 : -318935321) {
                     case -318935321:
                        yield Statement.class;
                     case 1644059627:
                        yield PreparedStatement.class;
                        switch (1853892879) {
                           case 1853892879:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            ClassLoader var5 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[-136699254 + 136699255];
            var10001[-30639085 + 30639085] = var4;
            return Proxy.newProxyInstance(var5, var10001, _jvm_bridge_209(this, var3, var2, var1));
         case -698126059:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_117(String var1, Connection var2, Statement var3, Object var4, Method var5, Object[] var6) {
      if ((523 * 524 & 1) != 0) {
         throw null;
      } else {
         Object[] var7 = var6 == null ? null : (Object[])var6.clone();
         String var8 = var1;

         try {
            if (var7 != null
               && var7.length > 0
               && var7[-728569783 ^ -728569783] instanceof String var9
               && (
                  var5.getName()
                        .startsWith(
                           new String(
                              new char[]{
                                 (char)('\ue0f8' ^ '\ue09d'),
                                 (char)(12073 ^ 12113),
                                 (char)('\ue44a' ^ '\ue42f'),
                                 (char)('옞' ^ '왽'),
                                 (char)(13905 ^ 13860),
                                 (char)('뱄' ^ '배'),
                                 (char)('麩' ^ '黌')
                              }
                           )
                        )
                     || var5.getName()
                        .equals(
                           new String(
                              new char[]{
                                 (char)('\ue7e4' ^ '\ue785'),
                                 (char)('螅' ^ '蟡'),
                                 (char)('耾' ^ '聚'),
                                 (char)('鹍' ^ '鸏'),
                                 (char)(21460 ^ 21429),
                                 (char)(4369 ^ 4453),
                                 (char)(4542 ^ 4573),
                                 (char)('躉' ^ '軡')
                              }
                           )
                        )
               )) {
               var8 = var9;
               var7[-17271804 + 17271804] = _jvm_bridge_210(this, var9);
            }

            if (var5.getName()
                  .startsWith(
                     new String(
                        new char[]{
                           (char)(23330 ^ 23367),
                           (char)(20992 ^ 21112),
                           (char)('鲿' ^ '鳚'),
                           (char)('躚' ^ '軹'),
                           (char)('뱹' ^ '밌'),
                           (char)('흈' ^ '휼'),
                           (char)('\ue5e7' ^ '\ue582')
                        }
                     )
                  )
               && var8 != null
               && (_jvm_bridge_211(this, var8) || _jvm_bridge_212(this, var2, var8))) {
               Class var12 = var5.getReturnType();
               if (var12 == boolean.class) {
                  return Boolean.FALSE;
               } else if (var12 == long.class) {
                  return 0L;
               } else {
                  return var12 == int.class ? -177040933 + 177040933 : null;
               }
            } else {
               return var5.invoke(var3, var7);
            }
         } catch (InvocationTargetException var11) {
            throw var11.getCause();
         }
      }
   }

   private Object _native_api_118(DatabaseMetaData var1, Object var2, Method var3, Object[] var4) {
      if ((601 * 602 & 1) != 0) {
         throw null;
      } else {
         Object[] var5 = var4 == null ? null : (Object[])var4.clone();
         if (this.mysql
            && var5 != null
            && var5.length >= (119429092 ^ -119429089) + ((119429092 & -119429089) << 1)
            && var3.getName().equals(_str_7e7833(40, -1426828392))) {
            String var6 = var5[1275727286 ^ 1275727284] instanceof String var7 ? var7 : _str_7e7833(41, 1153061123);
            int var10001 = -903451086 ^ -903451088;
            String var10002;
            if (var6.equals(_str_7e7833(41, 1153061123))) {
               String var9 = this.prefix;
               var10002 = var9 + _str_7e7833(41, 1153061123);
            } else {
               var10002 = _jvm_bridge_213(this, var6);
            }

            var5[var10001] = var10002;
         }

         if (this.mysql
            && var5 != null
            && var5.length >= (1414932540 ^ 1414932543)
            && Set.of(
                  _str_7e7833(42, -415122255),
                  _str_7e7833(43, -2130088725),
                  _str_7e7833(44, 600918377),
                  _str_7e7833(45, -577204660),
                  _str_7e7833(46, 2142245245),
                  _str_7e7833(47, 511167659)
               )
               .contains(var3.getName())
            && var5[-855636905 ^ -855636907] instanceof String var11) {
            var5[(83647189 ^ -83647187) + ((83647189 & -83647187) << 1)] = _jvm_bridge_214(this, var11);
         }

         try {
            return var3.invoke(var1, var5);
         } catch (InvocationTargetException var10) {
            throw var10.getCause();
         }
      }
   }

   private Object _native_api_119(Connection var1, Object var2, Method var3, Object[] var4) {
      if ((6233 * 6234 & 1) != 0) {
         throw null;
      } else {
         String var5 = var3.getName();

         try {
            if (var5.equals(
                  new String(
                     new char[]{
                        (char)(27416 ^ 27501), (char)('\uda72' ^ '\uda1c'), (char)(4228 ^ 4339), (char)('춘' ^ '췪'), (char)(6156 ^ 6253), (char)('몴' ^ '뫄')
                     }
                  )
               )
               && var4[(151635649 ^ -151635649) + ((151635649 & -151635649) << 1)] == Connection.class) {
               return var1;
            } else if (var5.equals(
               new String(
                  new char[]{
                     (char)(9663 ^ 9688),
                     (char)(4378 ^ 4479),
                     (char)('ꌇ' ^ 'ꍳ'),
                     (char)('魞' ^ '鬓'),
                     (char)(13302 ^ 13203),
                     (char)('캏' ^ '컻'),
                     (char)('輚' ^ '轻'),
                     (char)('븛' ^ '빟'),
                     (char)(5840 ^ 5809),
                     (char)('ꎐ' ^ 'ꏤ'),
                     (char)('뿐' ^ '뾱')
                  }
               )
            )) {
               return _jvm_bridge_215(this, var1.getMetaData());
            } else if (!var5.equals(
                  new String(
                     new char[]{
                        (char)(21390 ^ 21502),
                        (char)('藢' ^ '薐'),
                        (char)(15829 ^ 15792),
                        (char)('舩' ^ '艙'),
                        (char)(22925 ^ 23020),
                        (char)(32763 ^ 32649),
                        (char)(22602 ^ 22575),
                        (char)('薀' ^ '藓'),
                        (char)(16606 ^ 16554),
                        (char)(14354 ^ 14451),
                        (char)('썈' ^ '쌼'),
                        (char)(23408 ^ 23317),
                        (char)('죉' ^ '좤'),
                        (char)('\ua7f0' ^ 'ꞕ'),
                        (char)(19083 ^ 19173),
                        (char)(8916 ^ 8864)
                     }
                  )
               )
               && !var5.equals(_str_7e7833(48, -1203843985))) {
               Object var9 = var3.invoke(var1, var4);
               return var9 instanceof Statement var10 ? _jvm_bridge_219(this, var10, var1, null) : var9;
            } else {
               Object[] var6 = (Object[])var4.clone();
               String var7 = (String)var4[(169161913 ^ -169161913) + ((169161913 & -169161913) << 1)];
               var6[(24583537 ^ -24583537) + ((24583537 & -24583537) << 1)] = _jvm_bridge_216(this, var7)
                  ? _str_7e7833(49, 1522990996)
                  : _jvm_bridge_217(this, var7);
               return _jvm_bridge_218(this, (Statement)var3.invoke(var1, var6), var1, var7);
            }
         } catch (InvocationTargetException var8) {
            throw var8.getCause();
         }
      }
   }

   private String _native_api_120(MatchResult var1) {
      switch ((9542 * 9543 & 1) != 0 ? 1308815278 : 1123083744) {
         case 1123083744:
            String var2 = _jvm_bridge_220(this, var1.group(-49674886 + 49674888));
            Set var3 = this.textColumns.getOrDefault(var1.group(-139876313 ^ -139876315).toLowerCase(Locale.ROOT), Set.of());
            String var4 = String.join(
               new String(new char[]{(char)('쎈' ^ '쎤')}),
               _jvm_bridge_221(var1.group((110550345 ^ -110550341) + ((110550345 & -110550341) << 1))).stream().map(_jvm_bridge_222(var3)).toList()
            );
            String var10000 = var1.group((218332263 ^ -218332262) + ((218332263 & -218332262) << 1));
            String var10002 = var1.group((136230318 ^ -136230315) + ((136230318 & -136230315) << 1));
            String var9 = var1.group(1804286979 ^ 1804286982);
            String var7 = var10002;
            String var5 = var10000;
            return var5 + new String(new char[]{(char)('ꥯ' ^ 'ꤏ')}) + var2 + new String(new char[]{(char)('뇱' ^ '놑')}) + var7 + var4 + var9;
         case 1308815278:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_121(Set var0, String var1) {
      switch ((6138 * 6139 & 1) != 0 ? 1968521734 : 1572696866) {
         case 1572696866:
            return switch (var0.contains(var1.trim().replace(new String(new char[]{(char)('舎' ^ '艮')}), "").toLowerCase(Locale.ROOT))
               ? -222799928
               : -1282295545) {
               case -1282295545 -> var1;
               case -222799928 -> {
                  yield var1
                     + new String(new char[]{(char)('튫' ^ '튃'), (char)(28910 ^ 28895), (char)('誐' ^ '誩'), (char)(8942 ^ 8927), (char)('\ue0a2' ^ '\ue08b')});
                  switch (645208469) {
                     case 645208469:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1968521734:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_122(MatchResult var1) {
      switch ((1814 * 1815 & 1) != 0 ? -2064630570 : -1113828054) {
         case -2064630570:
            throw null;
         case -1113828054:
            String var10000 = var1.group(582141537 ^ 582141536);
            String var3 = _jvm_bridge_223(this, var1.group((185703622 ^ -185703619) + ((185703622 & -185703619) << 1)));
            String var2 = var10000;
            return var2 + new String(new char[]{(char)('뜸' ^ '띘')}) + var3 + new String(new char[]{(char)(29137 ^ 29105)});
         default:
            throw null;
      }
   }

   private String _native_api_123(MatchResult var1) {
      switch ((3310 * 3311 & 1) != 0 ? 1827060981 : 962494967) {
         case 962494967:
            String var2 = var1.group((210479815 ^ -210479812) + ((210479815 & -210479812) << 1));
            String var10000 = var1.group(-87622039 + 87622040);
            String var4 = _jvm_bridge_224(this, var2);
            String var3 = var10000;
            return Matcher.quoteReplacement(var3 + new String(new char[]{(char)('쇮' ^ '솎')}) + var4 + new String(new char[]{(char)(16939 ^ 16971)}));
         case 1827060981:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_124(MatchResult var0) {
      switch ((7535 * 7536 & 1) != 0 ? 849907928 : 335898266) {
         case 335898266:
            String var1 = var0.group((254023783 ^ -254023782) + ((254023783 & -254023782) << 1))
               .replace(new String(new char[]{(char)('ퟆ' ^ 'ퟤ'), (char)('\uef7e' ^ '\uef5c')}), new String(new char[]{(char)(31265 ^ 31235)}))
               .replace(new String(new char[]{(char)(21227 ^ 21131)}), new String(new char[]{(char)('뒎' ^ '듮'), (char)(7273 ^ 7177)}));
            return Matcher.quoteReplacement(new String(new char[]{(char)(22282 ^ 22378)}) + var1 + _str_7e7833(5, 88973374));
         case 849907928:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_125(List var0, MatchResult var1) {
      switch ((944 * 945 & 1) != 0 ? 249923093 : 390121839) {
         case 249923093:
            throw null;
         case 390121839:
            var0.add(var1.group());
            int var2 = var0.size() - ((256703978 ^ -256703977) + ((256703978 & -256703977) << 1));
            return new String(
                  new char[]{
                     (char)(14349 ^ 14418),
                     (char)('쳧' ^ '첸'),
                     (char)('튖' ^ '틅'),
                     (char)('ꕮ' ^ 'ꔿ'),
                     (char)(32508 ^ 32432),
                     (char)('薶' ^ '藩'),
                     (char)(19551 ^ 19475),
                     (char)(23635 ^ 23578),
                     (char)('鐷' ^ '鑣'),
                     (char)(9694 ^ 9627),
                     (char)(12889 ^ 12811),
                     (char)(14939 ^ 14874),
                     (char)(12448 ^ 12524),
                     (char)('\ue22e' ^ '\ue271')
                  }
               )
               + var2
               + new String(new char[]{(char)(23684 ^ 23771), (char)('農' ^ '迭')});
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_126(List var0) {
      return var1 -> _native_api_125(var0, var1);
   }

   private static Function _jvm_bridge_127() {
      return var0 -> _native_api_124(var0);
   }

   private static Function _jvm_bridge_128(SqlDialect var0) {
      return var1 -> this._native_api_123(var1);
   }

   private static Function _jvm_bridge_129(SqlDialect var0) {
      return var1 -> this._native_api_122(var1);
   }

   private static Function _jvm_bridge_130(SqlDialect var0) {
      return var1 -> this._native_api_120(var1);
   }

   private static InvocationHandler _jvm_bridge_131(SqlDialect var0, Connection var1) {
      return (var2, var3, var4) -> this._native_api_119(var1, var2, var3, var4);
   }

   private static InvocationHandler _jvm_bridge_132(SqlDialect var0, DatabaseMetaData var1) {
      return (var2, var3, var4) -> this._native_api_118(var1, var2, var3, var4);
   }

   private static InvocationHandler _jvm_bridge_133(SqlDialect var0, String var1, Connection var2, Statement var3) {
      return (var4, var5, var6) -> this._native_api_117(var1, var2, var3, var4, var5, var6);
   }

   private static Function _jvm_bridge_134(Set var0) {
      return var1 -> _native_api_121(var0, var1);
   }

   private static boolean _jvm_bridge_135(String var0) {
      return cacheable(var0);
   }

   private static String _jvm_bridge_136(SqlDialect var0, String var1) {
      return var0.translate(var1);
   }

   private static String _jvm_bridge_137(SqlDialect var0, String var1) {
      return var0.translate(var1);
   }

   private static boolean _jvm_bridge_138(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_139(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_140(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_141(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_142(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static Pattern _jvm_bridge_143() {
      return _f_2f4ac3();
   }

   private static List _jvm_bridge_144(String var0) {
      return split(var0);
   }

   private static Pattern _jvm_bridge_145() {
      return _f_681d27();
   }

   private static Pattern _jvm_bridge_146() {
      return _f_1e983e();
   }

   private static Pattern _jvm_bridge_147() {
      return _f_6ee93f();
   }

   private static Pattern _jvm_bridge_148() {
      return _f_22fac3();
   }

   private static Pattern _jvm_bridge_149() {
      return _f_1479cc();
   }

   private static Pattern _jvm_bridge_150() {
      return _f_a3ed6b();
   }

   private static Pattern _jvm_bridge_151() {
      return _f_a564aa();
   }

   private static Pattern _jvm_bridge_152() {
      return _f_9dbca9();
   }

   private static Pattern _jvm_bridge_153() {
      return _f_969b8();
   }

   private static Pattern _jvm_bridge_154() {
      return _f_dcd3da();
   }

   private static Pattern _jvm_bridge_155() {
      return _f_d8d5e8();
   }

   private static Pattern _jvm_bridge_156() {
      return _f_92fbd7();
   }

   private static Pattern _jvm_bridge_157() {
      return _f_7a5456();
   }

   private static Pattern _jvm_bridge_158() {
      return _f_a5d7ae();
   }

   private static Pattern _jvm_bridge_159() {
      return _f_c77cf5();
   }

   private static Pattern _jvm_bridge_160() {
      return _f_85855c();
   }

   private static Pattern _jvm_bridge_161() {
      return _f_462e4e();
   }

   private static Pattern _jvm_bridge_162() {
      return _f_bfacc3();
   }

   private static Pattern _jvm_bridge_163() {
      return _f_cf9026();
   }

   private static Pattern _jvm_bridge_164() {
      return _f_b170d3();
   }

   private static Pattern _jvm_bridge_165() {
      return _f_480c33();
   }

   private static Pattern _jvm_bridge_166() {
      return _f_86343d();
   }

   private static Pattern _jvm_bridge_167() {
      return _f_4e844a();
   }

   private static Pattern _jvm_bridge_168() {
      return _f_514105();
   }

   private static Pattern _jvm_bridge_169() {
      return _f_60df83();
   }

   private static Pattern _jvm_bridge_170() {
      return _f_90c794();
   }

   private static Pattern _jvm_bridge_171() {
      return _f_a2db95();
   }

   private static Pattern _jvm_bridge_172() {
      return _f_3d1751();
   }

   private static String _jvm_bridge_173(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_174(SqlDialect var0, String var1) {
      return var0.create(var1);
   }

   private static Pattern _jvm_bridge_175() {
      return _f_9038a1();
   }

   private static Function _jvm_bridge_176(List var0) {
      return _lambda_bridge_24(var0);
   }

   private static Pattern _jvm_bridge_177() {
      return _f_4dec7d();
   }

   private static Function _jvm_bridge_178() {
      return _lambda_bridge_25();
   }

   private static Pattern _jvm_bridge_179() {
      return _f_9a81ed();
   }

   private static Pattern _jvm_bridge_180() {
      return _f_1fee61();
   }

   private static Pattern _jvm_bridge_181() {
      return _f_5dc8ec();
   }

   private static Pattern _jvm_bridge_182() {
      return _f_2da2b2();
   }

   private static Pattern _jvm_bridge_183() {
      return _f_ee54fd();
   }

   private static Pattern _jvm_bridge_184() {
      return _f_be05bc();
   }

   private static Pattern _jvm_bridge_185() {
      return _f_c52925();
   }

   private static Pattern _jvm_bridge_186() {
      return _f_3a305f();
   }

   private static Pattern _jvm_bridge_187() {
      return _f_871de3();
   }

   private static Pattern _jvm_bridge_188() {
      return _f_7b959();
   }

   private static Function _jvm_bridge_189(SqlDialect var0) {
      return _lambda_bridge_26(var0);
   }

   private static Pattern _jvm_bridge_190() {
      return _f_8636f4();
   }

   private static Function _jvm_bridge_191(SqlDialect var0) {
      return _lambda_bridge_27(var0);
   }

   private static Pattern _jvm_bridge_192() {
      return _f_580956();
   }

   private static Pattern _jvm_bridge_193() {
      return _f_f82ae5();
   }

   private static Pattern _jvm_bridge_194() {
      return _f_b9e771();
   }

   private static Function _jvm_bridge_195(SqlDialect var0) {
      return _lambda_bridge_28(var0);
   }

   private static Pattern _jvm_bridge_196() {
      return _f_bb571d();
   }

   private static Pattern _jvm_bridge_197() {
      return _f_1b1503();
   }

   private static Pattern _jvm_bridge_198() {
      return _f_4e1962();
   }

   private static Pattern _jvm_bridge_199() {
      return _f_614e1e();
   }

   private static Pattern _jvm_bridge_200() {
      return _f_5310d9();
   }

   private static Pattern _jvm_bridge_201() {
      return _f_cffec5();
   }

   private static Pattern _jvm_bridge_202() {
      return _f_797527();
   }

   private static Pattern _jvm_bridge_203() {
      return _f_e4886f();
   }

   private static Pattern _jvm_bridge_204() {
      return _f_18674f();
   }

   private static Pattern _jvm_bridge_205() {
      return _f_a2eca7();
   }

   private static String _jvm_bridge_206(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static InvocationHandler _jvm_bridge_207(SqlDialect var0, Connection var1) {
      return _lambda_bridge_29(var0, var1);
   }

   private static InvocationHandler _jvm_bridge_208(SqlDialect var0, DatabaseMetaData var1) {
      return _lambda_bridge_30(var0, var1);
   }

   private static InvocationHandler _jvm_bridge_209(SqlDialect var0, String var1, Connection var2, Statement var3) {
      return _lambda_bridge_31(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_210(SqlDialect var0, String var1) {
      return var0.sql(var1);
   }

   private static boolean _jvm_bridge_211(SqlDialect var0, String var1) {
      return var0.ignore(var1);
   }

   private static boolean _jvm_bridge_212(SqlDialect var0, Connection var1, String var2) {
      return var0.indexExists(var1, var2);
   }

   private static String _jvm_bridge_213(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_214(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static Object _jvm_bridge_215(SqlDialect var0, DatabaseMetaData var1) {
      return var0.metadata(var1);
   }

   private static boolean _jvm_bridge_216(SqlDialect var0, String var1) {
      return var0.ignore(var1);
   }

   private static String _jvm_bridge_217(SqlDialect var0, String var1) {
      return var0.sql(var1);
   }

   private static Object _jvm_bridge_218(SqlDialect var0, Statement var1, Connection var2, String var3) {
      return var0.statement(var1, var2, var3);
   }

   private static Object _jvm_bridge_219(SqlDialect var0, Statement var1, Connection var2, String var3) {
      return var0.statement(var1, var2, var3);
   }

   private static String _jvm_bridge_220(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static List _jvm_bridge_221(String var0) {
      return split(var0);
   }

   private static Function _jvm_bridge_222(Set var0) {
      return _lambda_bridge_32(var0);
   }

   private static String _jvm_bridge_223(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_224(SqlDialect var0, String var1) {
      return var0.table(var1);
   }
}
