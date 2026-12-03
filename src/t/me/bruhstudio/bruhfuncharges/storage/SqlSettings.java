package t.me.bruhstudio.bruhfuncharges.storage;

import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public record SqlSettings(
   Path root,
   boolean mysql,
   String host,
   int port,
   String database,
   String username,
   String password,
   String sslMode,
   String tablePrefix,
   Path sqliteDirectory,
   Map<String, String> sqliteFiles,
   int maximumPoolSize,
   long connectionTimeout,
   long idleTimeout,
   long maxLifetime,
   boolean importLegacy
) {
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
   private static String[] _c_6c36c;
   private static byte[][] _b_60aa9b;

   public static SqlSettings load(JavaPlugin var0) {
      return _native_api_36(var0);
   }

   public String backend() {
      return this._native_api_37();
   }

   public String dataset(File var1) {
      return this._native_api_38(var1);
   }

   public Path sqliteFile(File var1) {
      return this._native_api_39(var1);
   }

   public String url(File var1) {
      return this._native_api_40(var1);
   }

   public Properties properties() {
      return this._native_api_41();
   }

   public String driver() {
      return this._native_api_42();
   }

   @Override
   public final String toString() {
      return this._native_api_43();
   }

   @Override
   public final int hashCode() {
      return this._native_api_44();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_45(var1);
   }

   public Path root() {
      return this._native_api_46();
   }

   public boolean mysql() {
      return this._native_api_47();
   }

   public String host() {
      return this._native_api_48();
   }

   public int port() {
      return this._native_api_49();
   }

   public String database() {
      return this._native_api_50();
   }

   public String username() {
      return this._native_api_51();
   }

   public String password() {
      return this._native_api_52();
   }

   public String sslMode() {
      return this._native_api_53();
   }

   public String tablePrefix() {
      return this._native_api_54();
   }

   public Path sqliteDirectory() {
      return this._native_api_55();
   }

   public Map<String, String> sqliteFiles() {
      return this._native_api_56();
   }

   public int maximumPoolSize() {
      return this._native_api_57();
   }

   public long connectionTimeout() {
      return this._native_api_58();
   }

   public long idleTimeout() {
      return this._native_api_59();
   }

   public long maxLifetime() {
      return this._native_api_60();
   }

   public boolean importLegacy() {
      return this._native_api_61();
   }

   private static void _sec_cf0059() {
   }

   static {
      _native_clinit_62();
   }

   private static String _str_7eaf75(int var0, int var1) {
      String var2 = _c_6c36c[var0];
      switch (var2 != null ? -1545324724 : -918390129) {
         case -1545324724:
            return var2;
         case -918390129:
            byte[] var3 = _b_60aa9b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               5, 24, 89, 109, -32, 56, 70, 57, -64, 6, -11, -73, 79, -36, 32, 12, -115, -109, 86, -33, 78, 96, 89, -115, -26, 103, 49, -21, -94, -68, -17, 57
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1070517830 : 1373715293) {
                  case 1070517830:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-2042509566) {
                        case -2042509566:
                           continue;
                        default:
                           throw null;
                     }
                  case 1373715293:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6c36c[var0] = var7;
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
      _b_60aa9b[0] = new byte[]{-67, 72, -98, 126, 88, 124, -103, 115, 98, 73, 57, -6, -86, -124, -26, 94};
      _b_60aa9b[1] = new byte[]{92, -104, -89, -90, -66, -73, -65};
      _b_60aa9b[2] = new byte[]{-90, -89, -15, 6, 68, -109};
      _b_60aa9b[3] = new byte[]{-82, 51, 39, -8, 74};
      _b_60aa9b[4] = new byte[]{
         -118,
         70,
         77,
         6,
         111,
         114,
         74,
         11,
         85,
         71,
         -22,
         -126,
         -99,
         -118,
         53,
         38,
         75,
         -100,
         76,
         -8,
         -47,
         36,
         68,
         -91,
         126,
         104,
         36,
         -40,
         45,
         -25,
         -73,
         29,
         -100,
         23,
         82,
         90,
         112,
         126,
         74,
         26,
         28,
         70,
         -1,
         -47,
         -34,
         -118,
         43,
         59,
         29
      };
      _b_60aa9b[5] = new byte[]{-86, 37, -22, 53, 78, 82, -18, 127, 113, 54};
      _b_60aa9b[6] = new byte[]{10, -88, -119, -56, -18, -108, -111, -100, -49};
      _b_60aa9b[7] = new byte[]{-115, -35, 4, 113, 105, -86, 24, 59, 87, -50};
      _b_60aa9b[8] = new byte[]{110, 44, 56, -45, -118, 91, 48, -105, -78, 42, -123, 25, 58, -12};
      _b_60aa9b[9] = new byte[]{0, 52, 112, -83, -28, 67, 104, -23, -54, 63, -54, 43, 87, -5, 31, -37, -116, -66};
      _b_60aa9b[10] = new byte[]{-1};
      _b_60aa9b[11] = new byte[]{-99, 123, -67, -27, 98, 23, -43, -5, 46, 61, 18, 127, -48, -123, -75, -93, 17, -68, -62, 6};
      _b_60aa9b[12] = new byte[]{-54, -86, 71, 67, 53, -58, 47, 93, 121, -20, -103, -57, -10, 82, 104, 105, 53, 118, 81, -10};
      _b_60aa9b[13] = new byte[]{-19, 47, 15, 33, 18, 67, 103, 63, 94, 105, -47, -36, -121, -70, 119, 9, 12, -72};
      _b_60aa9b[14] = new byte[]{
         -114,
         -48,
         -105,
         -39,
         107,
         -28,
         -112,
         -44,
         81,
         -47,
         48,
         93,
         -103,
         28,
         -17,
         -7,
         79,
         10,
         -99,
         40,
         -64,
         -72,
         -105,
         125,
         122,
         -2,
         -34,
         11,
         9,
         84,
         1,
         -128,
         -107,
         -50,
         -120,
         -128,
         52,
         -95,
         -108,
         -49,
         74,
         -53,
         123,
         14,
         -45,
         4,
         -10,
         -12,
         23,
         75,
         -121,
         35,
         -106,
         -74,
         -119,
         52,
         106,
         -65,
         -15,
         30,
         63,
         40,
         61,
         -46,
         -104,
         -57,
         -110,
         -116
      };
   }

   private static void _str_chunk_1() {
      _b_60aa9b[15] = new byte[]{-40, 72, -64, 103, 60, 63, -33, 49, 28, 2, 114, -93, -101, -112};
      _b_60aa9b[16] = new byte[]{112, -34, -44, -15, -109, -5, -35, -96};
      _b_60aa9b[17] = new byte[]{-37, 60, 25, -108, 43, 28, 17, -61, 10};
      _b_60aa9b[18] = new byte[]{-66, 62, 69, 25, 64, 9, 78, 92};
      _b_60aa9b[19] = new byte[]{-78, 9, -65, -92, 71, 53, -83, -6, 96};
      _b_60aa9b[20] = new byte[]{27, 99, 11, 71, -18, 95, 25, 19, -52, 125, -69, -128, 78, -74, 121};
      _b_60aa9b[21] = new byte[]{
         20,
         78,
         18,
         -124,
         -15,
         122,
         21,
         -119,
         -53,
         79,
         -75,
         0,
         3,
         -126,
         106,
         -92,
         -43,
         -108,
         24,
         117,
         90,
         38,
         18,
         32,
         -32,
         96,
         101,
         92,
         -84,
         -74,
         -91,
         -110,
         3,
         90
      };
      _b_60aa9b[22] = new byte[]{119, -123, 91, -94, -107, -79, 6, -5, -88, -104, -2, 114, 58, 95, 60, -45};
      _b_60aa9b[23] = new byte[]{-56};
      _b_60aa9b[24] = new byte[]{-17, -6, -84, -17, 13, -50, -15, -76, 48, -7, 9, 47};
      _b_60aa9b[25] = new byte[]{-43, 126, -21, 81, 49, 9, -14, 7, 24, 107, 90, -101, -97, -90};
      _b_60aa9b[26] = new byte[]{124, 49, 35, 51, -104, 70, 63, 119, -89, 37, -117, -9, 41, -24};
      _b_60aa9b[27] = new byte[]{-39, -80, 66, -112, 98, -110, 83, -48, 5, -84, -12, 75, -50, 104, 61, -25, 68};
      _b_60aa9b[28] = new byte[]{56, 0, -115, 113, -125, 44, -110, 39, -29, 20, 45, -77, 107, -60, -11, 81, -76, -115, -128, -54, 108, 98, -106, -48, -58, 99};
      _b_60aa9b[29] = new byte[]{65, -92, -43, -45, -6, -126, -63, -121, -111, -8, 98, 12, 22, 106, -84, -85, -51, 109, -40, 126};
   }

   private static void _str_chunk_2() {
      _b_60aa9b[30] = new byte[]{119, 7, 29, -75, -52, 37, 12, -11, -85, 27, -85, 110, 96, -64, 98, -34, -22, -105, 20, 6, 41, 61, 31, 74};
      _b_60aa9b[31] = new byte[]{-33, 113, 32, 9, 54, 76, 49, 64, 25, 40, -126, -52, -120, -77, 76, 110, 23, -1, 45, -82, -104, 3, 62};
      _b_60aa9b[32] = new byte[]{91, 33, 114, -5, -110, 20, 35, -83, -78, 63, -44, 111, 33, -11, 9, -39, -29, -82, 103, 83, 58, 86, 123, 6, -43, 70, 25, 127};
      _b_60aa9b[33] = new byte[]{-5, -4, -76, 27, 63, -61, -25, 56, 85, -111, 64, -79, -63};
      _b_60aa9b[34] = new byte[]{59, -27, -122, 44, -33, -79, -106};
      _b_60aa9b[35] = new byte[]{114, -47, 88, -33, -10, -116, 48};
      _b_60aa9b[36] = new byte[]{
         -107,
         17,
         86,
         13,
         36,
         51,
         66,
         76,
         19,
         30,
         -41,
         -40,
         -102,
         -39,
         35,
         100,
         85,
         -98,
         12,
         -117,
         -84,
         76,
         19,
         -76,
         118,
         110,
         57,
         -124,
         122,
         -77,
         -21,
         76,
         -38,
         29,
         80,
         47,
         57,
         62,
         77,
         89,
         2,
         5,
         -3,
         -40,
         -60,
         -61,
         51,
         107,
         3,
         -108,
         83,
         -22,
         -89,
         104,
         87,
         -30,
         118,
         110,
         57,
         -124,
         122,
         -77,
         -21,
         76,
         -25,
         27,
         83,
         9,
         57,
         39,
         85,
         5
      };
      _b_60aa9b[37] = new byte[]{104, 125, -103, -18, -64, 75, -99, -115, -30, 125, 63, 56, 113, -66, -78};
      _b_60aa9b[38] = new byte[]{-93, 111, -94, 67, 15, 89, -100, 14, 44, 100, 11, -92, -70, -81, -59, 39, 104, -10, -4, -5, -81, 26, -67, -86};
      _b_60aa9b[39] = new byte[]{-83, 14, -10, 44};
      _b_60aa9b[40] = new byte[]{-73, 26, 63, -114, 17, 47, 43, -42, 61, 95, -98, 85, -89, -49};
      _b_60aa9b[41] = new byte[]{105, -118, 101, 108, -108, -82, 46, 56, -84, -127, -40, -72, 63, 70, 28, 29, -81, 6, 127, -34, 32, -26, 99, -128};
      _b_60aa9b[42] = new byte[]{113, -93, -97, -45, -41, -111, -106, -123, -23};
      _b_60aa9b[43] = new byte[]{41, 114, -63, -91, -125, 95, -35};
      _b_60aa9b[44] = new byte[]{-36, -119, 24, 3, 45};
   }

   private static void _str_chunk_3() {
      _b_60aa9b[45] = new byte[]{114, 66, 70, -12, -105, 99};
   }

   private static SqlSettings _native_api_36(JavaPlugin var0) {
      if ((217 * 218 & 1) != 0) {
         throw null;
      } else {
         Path var1 = var0.getDataFolder().toPath().toAbsolutePath().normalize();

         try {
            Files.createDirectories(var1);
            Path var2 = var1.resolve(_str_7eaf75(0, 1051402699));
            if (!Files.exists(var2)) {
               var0.saveResource(_str_7eaf75(0, 1051402699), ((101544958 ^ 101544958) != 0));
            }

            YamlConfiguration var3 = _jvm_bridge_63(var2.toFile());
            String var4 = var3.getString(_str_7eaf75(1, -1600265925), _str_7eaf75(2, 46452432)).toLowerCase(Locale.ROOT);
            if (!Set.of(_str_7eaf75(2, 46452432), _str_7eaf75(3, -468888890)).contains(var4)) {
               throw new IllegalArgumentException(_str_7eaf75(4, 1182281724));
            } else {
               String var5 = var3.getString(_str_7eaf75(5, 700466370), _str_7eaf75(6, -1947762114));
               int var6 = var3.getInt(_str_7eaf75(7, 1831779557), -62734518 + 62737824);
               String var7 = var3.getString(_str_7eaf75(8, -820884218), var0.getName().toLowerCase(Locale.ROOT));
               String var10001 = _str_7eaf75(9, -1319479960);
               String var16 = var0.getName().toLowerCase(Locale.ROOT);
               String var8 = var3.getString(var10001, var16 + _str_7eaf75(10, 276926629));
               if (var5.matches(_str_7eaf75(11, -221707581))
                  && var6 >= -236037650 + 236037651
                  && var6 <= (-746633707 ^ -746604054)
                  && var7.matches(_str_7eaf75(12, 1412682644))
                  && var8.matches(_str_7eaf75(13, 914052787))) {
                  String var9 = var3.getString(_str_7eaf75(15, 2078943664), _str_7eaf75(16, -572616911)).toUpperCase(Locale.ROOT);
                  if (!Set.of(
                        _str_7eaf75(16, -572616911),
                        _str_7eaf75(17, -1090161010),
                        _str_7eaf75(18, 558719977),
                        _str_7eaf75(19, -2135665439),
                        _str_7eaf75(20, 1660960328)
                     )
                     .contains(var9)) {
                     throw new IllegalArgumentException(_str_7eaf75(21, -1004066974));
                  } else {
                     String var10 = var3.getString(_str_7eaf75(22, -1502680063), _str_7eaf75(23, 139604963));
                     Path var11 = Path.of(var10);
                     if (!var11.isAbsolute()) {
                        var11 = var1.resolve(var11);
                     }

                     var11 = var11.normalize();
                     LinkedHashMap var12 = new LinkedHashMap();
                     ConfigurationSection var13 = var3.getConfigurationSection(_str_7eaf75(24, -342256743));
                     if (var13 != null) {
                        for (String var15 : var13.getKeys(((-265329871 + 265329871) != 0))) {
                           var12.put(var15, var13.getString(var15));
                        }
                     }

                     return new SqlSettings(
                        var1,
                        var4.equals(_str_7eaf75(3, -468888890)),
                        var5,
                        var6,
                        var7,
                        var3.getString(_str_7eaf75(25, 1304502205), ""),
                        var3.getString(_str_7eaf75(26, 789139476), ""),
                        var9,
                        var8,
                        var11,
                        Map.copyOf(var12),
                        Math.max(-154030653 + 154030654, Math.min(351930702 ^ 351930638, var3.getInt(_str_7eaf75(27, -1854617684), -23710718 + 23710722))),
                        Math.max(
                           8658390295899568106L ^ 8658390295899567106L, var3.getLong(_str_7eaf75(28, 1891333965), 2103713224130584845L ^ 2103713224130577949L)
                        ),
                        Math.max(
                           -8223230456562699921L ^ -8223230456562706817L,
                           var3.getLong(_str_7eaf75(29, -756821196), 4085143508326406059L ^ 4085143508325822571L)
                        ),
                        Math.max(
                           3316002924451558386L ^ 3316002924451530434L,
                           var3.getLong(_str_7eaf75(30, -1272221694), -7744209933657475466L ^ -7744209933657177802L)
                        ),
                        var3.getBoolean(_str_7eaf75(31, 371065015), ((-207192358 + 207192359) != 0))
                     );
                  }
               } else {
                  throw new IllegalArgumentException(_str_7eaf75(14, -1717388808));
               }
            }
         } catch (IOException var17) {
            throw new SqlStorageException(_str_7eaf75(32, -129673187), var17);
         }
      }
   }

   private String _native_api_37() {
      switch ((8103 * 8104 & 1) != 0 ? 663406462 : 180150973) {
         case 180150973:
            return switch (this.mysql ? -791845201 : -1974882646) {
               case -1974882646 -> new String(
               new char[]{
                  (char)(30381 ^ 30430),
                  (char)('\ude27' ^ '\ude56'),
                  (char)('\ue52a' ^ '\ue546'),
                  (char)(12993 ^ 12968),
                  (char)(17575 ^ 17619),
                  (char)('봢' ^ '뵇')
               }
            );
               case -791845201 -> {
                  yield new String(new char[]{(char)('꩕' ^ '\uaa38'), (char)('킽' ^ '탄'), (char)(30415 ^ 30396), (char)(9102 ^ 9215), (char)('쒵' ^ '쓙')});
                  switch (1918259334) {
                     case 1918259334:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 663406462:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_38(File var1) {
      if ((6937 * 6938 & 1) != 0) {
         throw null;
      } else {
         Path var2 = var1.toPath().toAbsolutePath().normalize();
         String var3 = var2.startsWith(this.root) ? this.root.relativize(var2).toString() : var2.getFileName().toString();
         var3 = var3.replace((char)((187977291 ^ -187977199) + ((187977291 & -187977199) << 1)), (char)(-22174669 ^ -22174692)).toLowerCase(Locale.ROOT);
         String var4 = var3.replaceFirst(
               new String(
                  new char[]{
                     (char)(12139 ^ 12099),
                     (char)('꼙' ^ '꼦'),
                     (char)(30584 ^ 30481),
                     (char)(31578 ^ 31603),
                     (char)('ꐩ' ^ 'ꑵ'),
                     (char)(28206 ^ 28160),
                     (char)('쬇' ^ '쬯'),
                     (char)('酕' ^ '鄱'),
                     (char)(29328 ^ 29426),
                     (char)(9284 ^ 9272),
                     (char)(4405 ^ 4422),
                     (char)('뚟' ^ '뛮'),
                     (char)(10051 ^ 10031),
                     (char)('脬' ^ '腅'),
                     (char)(30536 ^ 30524),
                     (char)('퀎' ^ '큫'),
                     (char)(22922 ^ 23030),
                     (char)(21851 ^ 21800),
                     (char)('콀' ^ '켱'),
                     (char)('\udebe' ^ '\uded2'),
                     (char)(29429 ^ 29340),
                     (char)(19431 ^ 19347),
                     (char)(20946 ^ 20919),
                     (char)(28272 ^ 28227),
                     (char)('謢' ^ '譞'),
                     (char)(5048 ^ 5077),
                     (char)(30043 ^ 29997),
                     (char)(19766 ^ 19818),
                     (char)(30936 ^ 30966),
                     (char)(8863 ^ 8955),
                     (char)(9506 ^ 9536),
                     (char)('\ue51b' ^ '\ue532'),
                     (char)(17308 ^ 17336)
                  }
               ),
               ""
            )
            .replaceAll(_str_7eaf75(33, 1535949477), _str_7eaf75(10, 276926629))
            .replaceAll(_str_7eaf75(34, 1039442528), "");

         try {
            String var5 = HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(_str_7eaf75(35, -1623162588)).digest(var3.getBytes(StandardCharsets.UTF_8)),
                  763208068 ^ 763208068,
                  (148705612 ^ -148705606) + ((148705612 & -148705606) << 1)
               );
            String var6 = var4.substring(-249331415 ^ -249331415, Math.min((164940648 ^ -164940624) + ((164940648 & -164940624) << 1), var4.length()));
            return var6 + _str_7eaf75(10, 276926629) + var5;
         } catch (Exception var8) {
            throw new IllegalStateException(var8);
         }
      }
   }

   private Path _native_api_39(File var1) {
      switch ((6811 * 6812 & 1) != 0 ? -149053393 : 1807684875) {
         case -149053393:
            throw null;
         case 1807684875:
            String var2 = _jvm_bridge_64(this, var1);
            String var3 = this.sqliteFiles.get(var2);
            switch (var3 != null ? -1537354445 : -595452568) {
               case -1537354445:
                  switch (!var3.isBlank() ? -2024864610 : 251045782) {
                     case -2024864610:
                        Path var6 = Path.of(var3);

                        return (switch (var6.isAbsolute() ? -224664780 : 714034167) {
                           case -224664780 -> {
                              yield var6;
                              switch (-636567116) {
                                 case -636567116:
                                 default:
                                    throw null;
                              }
                           }
                           case 714034167 -> this.sqliteDirectory.resolve(var6);
                           default -> throw null;
                        }).normalize();
                     case 251045782:
                        break;
                     default:
                        throw null;
                  }
               case -595452568:
                  Path var4 = var1.toPath().toAbsolutePath().normalize();

                  Path var5 = switch (var4.startsWith(this.root) ? -1302213436 : 955739550) {
                     case -1302213436 -> {
                        yield this.root.relativize(var4);
                        switch (-1732007397) {
                           case -1732007397:
                           default:
                              throw null;
                        }
                     }
                     case 955739550 -> var4.getFileName();
                     default -> throw null;
                  };
                  return this.sqliteDirectory.resolve(var5).normalize();
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_40(File var1) {
      switch ((4026 * 4027 & 1) != 0 ? -2106482987 : 1848956858) {
         case -2106482987:
            throw null;
         case 1848956858:
            switch (!this.mysql ? 205156813 : 630328154) {
               case 205156813:
                  String var10 = String.valueOf(_jvm_bridge_65(this, var1));
                  return new String(
                        new char[]{
                           (char)('쐌' ^ '쑦'),
                           (char)(7027 ^ 6935),
                           (char)(21936 ^ 21970),
                           (char)('\ue537' ^ '\ue554'),
                           (char)(7815 ^ 7869),
                           (char)(25118 ^ 25197),
                           (char)('臅' ^ '膴'),
                           (char)(9387 ^ 9415),
                           (char)('벉' ^ '볠'),
                           (char)(12748 ^ 12728),
                           (char)('뢷' ^ '룒'),
                           (char)('鼅' ^ '鼿')
                        }
                     )
                     + var10;
               case 630328154:
                  String var10000 = this.host;
                  int var10001 = this.port;
                  String var10002 = this.database;
                  String var10003 = this.sslMode;
                  long var10004 = this.connectionTimeout;
                  long var8 = Math.max(this.connectionTimeout, -6478458360922173849L ^ -6478458360922145961L);
                  long var6 = var10004;
                  String var5 = var10003;
                  String var4 = var10002;
                  int var3 = var10001;
                  String var2 = var10000;
                  return new String(
                        new char[]{
                           (char)(16603 ^ 16561),
                           (char)(26774 ^ 26866),
                           (char)('ힼ' ^ 'ퟞ'),
                           (char)(30991 ^ 31084),
                           (char)('\ue13a' ^ '\ue100'),
                           (char)('\uec3c' ^ '\uec51'),
                           (char)('끢' ^ '뀛'),
                           (char)(27950 ^ 27997),
                           (char)(4629 ^ 4708),
                           (char)('룦' ^ '뢊'),
                           (char)('謮' ^ '謔'),
                           (char)('뷆' ^ '뷩'),
                           (char)(10157 ^ 10114)
                        }
                     )
                     + var2
                     + new String(new char[]{(char)('蝍' ^ '蝷')})
                     + var3
                     + new String(new char[]{(char)(14244 ^ 14219)})
                     + var4
                     + new String(
                        new char[]{
                           (char)('\ue830' ^ '\ue80f'),
                           (char)('蓪' ^ '蒙'),
                           (char)('뙽' ^ '똎'),
                           (char)('키' ^ '탈'),
                           (char)(9754 ^ 9815),
                           (char)(8315 ^ 8212),
                           (char)('訁' ^ '詥'),
                           (char)('쵰' ^ '촕'),
                           (char)('肜' ^ '股')
                        }
                     )
                     + var5
                     + _str_7eaf75(36, 23554742)
                     + var6
                     + _str_7eaf75(37, -525396405)
                     + var8
                     + _str_7eaf75(38, 1117197952);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Properties _native_api_41() {
      switch ((8024 * 8025 & 1) != 0 ? 851808669 : -130658174) {
         case -130658174:
            Properties var1 = new Properties();
            switch (this.mysql ? 1343314920 : 734301524) {
               case 734301524:
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)('鲅' ^ '鳧'),
                           (char)(22279 ^ 22386),
                           (char)(4162 ^ 4145),
                           (char)(16688 ^ 16713),
                           (char)(29175 ^ 29096),
                           (char)('뀞' ^ '끪'),
                           (char)('ꏖ' ^ 'ꎿ'),
                           (char)('\uea04' ^ '\uea69'),
                           (char)('\udebd' ^ '\uded8'),
                           (char)('\udce1' ^ '\udc8e'),
                           (char)(21760 ^ 21877),
                           (char)('캸' ^ '컌')
                        }
                     ),
                     new String(new char[]{(char)('쓔' ^ '쓥'), (char)(14751 ^ 14767), (char)(32606 ^ 32622), (char)('靔' ^ '靤'), (char)(15586 ^ 15570)})
                  );
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)(12122 ^ 12092),
                           (char)(18797 ^ 18690),
                           (char)('飂' ^ '颰'),
                           (char)(10839 ^ 10802),
                           (char)(18297 ^ 18192),
                           (char)('蹊' ^ '踭'),
                           (char)('蝸' ^ '蜖'),
                           (char)('\uda92' ^ '\udacd'),
                           (char)(18992 ^ 19035),
                           (char)(21665 ^ 21700),
                           (char)('\ue09b' ^ '\ue0e2'),
                           (char)(18799 ^ 18716)
                        }
                     ),
                     _str_7eaf75(39, 618292444)
                  );
                  return var1;
               case 1343314920:
                  var1.setProperty(new String(new char[]{(char)(8654 ^ 8635), (char)(18197 ^ 18278), (char)('벌' ^ '볩'), (char)(23112 ^ 23098)}), this.username);
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)(23166 ^ 23054),
                           (char)(21915 ^ 22010),
                           (char)(20168 ^ 20155),
                           (char)(6889 ^ 6810),
                           (char)('\uedb2' ^ '\uedc5'),
                           (char)('\udaff' ^ '\uda90'),
                           (char)('둼' ^ '됎'),
                           (char)('쮪' ^ '쯎')
                        }
                     ),
                     this.password
                  );
                  switch (1340425139) {
                     case 1340425139:
                        return var1;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 851808669:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_42() {
      switch ((8050 * 8051 & 1) != 0 ? 768413067 : -2064907637) {
         case -2064907637:
            return switch (this.mysql ? 1726383899 : -1555853268) {
               case -1555853268 -> new String(
               new char[]{
                  (char)('냃' ^ '났'),
                  (char)('뾪' ^ '뿘'),
                  (char)('퍤' ^ '팃'),
                  (char)(7650 ^ 7628),
                  (char)('蔇' ^ '蕴'),
                  (char)('\ue725' ^ '\ue754'),
                  (char)('췷' ^ '춛'),
                  (char)('\ued07' ^ '\ued6e'),
                  (char)(18001 ^ 17957),
                  (char)(25789 ^ 25816),
                  (char)('놈' ^ '놦'),
                  (char)(10975 ^ 10901),
                  (char)(24623 ^ 24683),
                  (char)(18909 ^ 18847),
                  (char)('\udf44' ^ '\udf07')
               }
            );
               case 1726383899 -> {
                  yield new String(
                     new char[]{
                        (char)('襵' ^ '褖'),
                        (char)(23547 ^ 23444),
                        (char)('\udccd' ^ '\udca0'),
                        (char)(32120 ^ 32086),
                        (char)(20464 ^ 20381),
                        (char)(8002 ^ 7995),
                        (char)(16241 ^ 16130),
                        (char)(6076 ^ 6093),
                        (char)(30534 ^ 30506),
                        (char)('膐' ^ '膾'),
                        (char)(30054 ^ 29957),
                        (char)('꼯' ^ '꽅'),
                        (char)(20388 ^ 20362),
                        (char)('뽚' ^ '뼰'),
                        (char)('쌞' ^ '썺'),
                        (char)(12926 ^ 12828),
                        (char)('붓' ^ '뷰'),
                        (char)(22968 ^ 22934),
                        (char)(12096 ^ 12036),
                        (char)(7011 ^ 6929),
                        (char)('꩜' ^ 'ꨵ'),
                        (char)(18906 ^ 18860),
                        (char)('쑓' ^ '쐶'),
                        (char)(15392 ^ 15442)
                     }
                  );
                  switch (-318411639) {
                     case -318411639:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 768413067:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_43() {
      switch ((6897 * 6898 & 1) != 0 ? -465283514 : -2116524818) {
         case -2116524818:
            return _jvm_bridge_66(this);
         case -465283514:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_44() {
      switch ((1732 * 1733 & 1) != 0 ? 840794574 : 1662435893) {
         case 840794574:
            throw null;
         case 1662435893:
            return _jvm_bridge_67(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_45(Object var1) {
      switch ((7281 * 7282 & 1) != 0 ? -1944999369 : 670716757) {
         case -1944999369:
            throw null;
         case 670716757:
            return _jvm_bridge_68(this, var1);
         default:
            throw null;
      }
   }

   private Path _native_api_46() {
      switch ((1216 * 1217 & 1) != 0 ? -2041044054 : -468590647) {
         case -2041044054:
            throw null;
         case -468590647:
            return this.root;
         default:
            throw null;
      }
   }

   private boolean _native_api_47() {
      switch ((7917 * 7918 & 1) != 0 ? 722417235 : -1666139791) {
         case -1666139791:
            return this.mysql;
         case 722417235:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_48() {
      switch ((3913 * 3914 & 1) != 0 ? 1705943979 : 1759452776) {
         case 1705943979:
            throw null;
         case 1759452776:
            return this.host;
         default:
            throw null;
      }
   }

   private int _native_api_49() {
      switch ((8987 * 8988 & 1) != 0 ? 1312171942 : -280636152) {
         case -280636152:
            return this.port;
         case 1312171942:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_50() {
      switch ((7780 * 7781 & 1) != 0 ? 1267677120 : 1059593802) {
         case 1059593802:
            return this.database;
         case 1267677120:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_51() {
      switch ((5348 * 5349 & 1) != 0 ? -1104256469 : 973756078) {
         case -1104256469:
            throw null;
         case 973756078:
            return this.username;
         default:
            throw null;
      }
   }

   private String _native_api_52() {
      switch ((3119 * 3120 & 1) != 0 ? 1412242090 : 694580385) {
         case 694580385:
            return this.password;
         case 1412242090:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_53() {
      switch ((8164 * 8165 & 1) != 0 ? 1471605577 : -1068923050) {
         case -1068923050:
            return this.sslMode;
         case 1471605577:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_54() {
      switch ((1449 * 1450 & 1) != 0 ? -1272007296 : 1296197150) {
         case -1272007296:
            throw null;
         case 1296197150:
            return this.tablePrefix;
         default:
            throw null;
      }
   }

   private Path _native_api_55() {
      switch ((9266 * 9267 & 1) != 0 ? -1685858743 : -345028333) {
         case -1685858743:
            throw null;
         case -345028333:
            return this.sqliteDirectory;
         default:
            throw null;
      }
   }

   private Map<String, String> _native_api_56() {
      switch ((740 * 741 & 1) != 0 ? 1740327161 : -2129639894) {
         case -2129639894:
            return this.sqliteFiles;
         case 1740327161:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_57() {
      switch ((3031 * 3032 & 1) != 0 ? 94799332 : -1660178555) {
         case -1660178555:
            return this.maximumPoolSize;
         case 94799332:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_58() {
      switch ((8290 * 8291 & 1) != 0 ? 1981704910 : -1364619779) {
         case -1364619779:
            return this.connectionTimeout;
         case 1981704910:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_59() {
      switch ((6743 * 6744 & 1) != 0 ? 1820975109 : 255273205) {
         case 255273205:
            return this.idleTimeout;
         case 1820975109:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_60() {
      switch ((5843 * 5844 & 1) != 0 ? 1477858974 : -217916282) {
         case -217916282:
            return this.maxLifetime;
         case 1477858974:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_61() {
      switch ((3282 * 3283 & 1) != 0 ? -1364930900 : -960612521) {
         case -1364930900:
            throw null;
         case -960612521:
            return this.importLegacy;
         default:
            throw null;
      }
   }

   private static void _native_clinit_62() {
      _c_6c36c = new String[46];
      _b_60aa9b = new byte[46][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _sec_cf0059();
   }

   private static YamlConfiguration _jvm_bridge_63(File var0) {
      return ConfigApi.loadConfiguration(var0);
   }

   private static String _jvm_bridge_64(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static Path _jvm_bridge_65(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_66(SqlSettings var0) {
      return ("SqlSettings[root=" + (var0).root() + ", mysql=" + (var0).mysql() + ", host=" + (var0).host() + ", port=" + (var0).port() + ", database=" + (var0).database() + ", username=" + (var0).username() + ", password=" + (var0).password() + ", sslMode=" + (var0).sslMode() + ", tablePrefix=" + (var0).tablePrefix() + ", sqliteDirectory=" + (var0).sqliteDirectory() + ", sqliteFiles=" + (var0).sqliteFiles() + ", maximumPoolSize=" + (var0).maximumPoolSize() + ", connectionTimeout=" + (var0).connectionTimeout() + ", idleTimeout=" + (var0).idleTimeout() + ", maxLifetime=" + (var0).maxLifetime() + ", importLegacy=" + (var0).importLegacy() + "]");
   }

   private static int _jvm_bridge_67(SqlSettings var0) {
      return java.util.Objects.hash((var0).root(), (var0).mysql(), (var0).host(), (var0).port(), (var0).database(), (var0).username(), (var0).password(), (var0).sslMode(), (var0).tablePrefix(), (var0).sqliteDirectory(), (var0).sqliteFiles(), (var0).maximumPoolSize(), (var0).connectionTimeout(), (var0).idleTimeout(), (var0).maxLifetime(), (var0).importLegacy());
   }

   private static boolean _jvm_bridge_68(SqlSettings var0, Object var1) {
      return ((var1) instanceof SqlSettings _o && java.util.Objects.equals((var0).root(), _o.root()) && java.util.Objects.equals((var0).mysql(), _o.mysql()) && java.util.Objects.equals((var0).host(), _o.host()) && java.util.Objects.equals((var0).port(), _o.port()) && java.util.Objects.equals((var0).database(), _o.database()) && java.util.Objects.equals((var0).username(), _o.username()) && java.util.Objects.equals((var0).password(), _o.password()) && java.util.Objects.equals((var0).sslMode(), _o.sslMode()) && java.util.Objects.equals((var0).tablePrefix(), _o.tablePrefix()) && java.util.Objects.equals((var0).sqliteDirectory(), _o.sqliteDirectory()) && java.util.Objects.equals((var0).sqliteFiles(), _o.sqliteFiles()) && java.util.Objects.equals((var0).maximumPoolSize(), _o.maximumPoolSize()) && java.util.Objects.equals((var0).connectionTimeout(), _o.connectionTimeout()) && java.util.Objects.equals((var0).idleTimeout(), _o.idleTimeout()) && java.util.Objects.equals((var0).maxLifetime(), _o.maxLifetime()) && java.util.Objects.equals((var0).importLegacy(), _o.importLegacy()));
   }
}
