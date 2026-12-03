package t.me.bruhstudio.bruhfuncharges.storage;

import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.BoostedConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public class SqlYamlConfiguration extends BoostedConfiguration {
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
   private static String[] _c_47cd2f;
   private static byte[][] _b_4f693c;

   public static YamlConfiguration loadConfiguration(File var0) {
      return _native_api_10(var0);
   }

   public static YamlConfiguration loadConfiguration(Reader var0) {
      return _native_api_11(var0);
   }

   public void load(File var1) throws IOException, InvalidConfigurationException {
      this._native_api_12(var1);
   }

   public void save(File var1) throws IOException {
      this._native_api_13(var1);
   }

   private static void _sec_603bc7() {
   }

   static {
      _native_clinit_14();
   }

   private static String _str_9996d8(int var0, int var1) {
      String var2 = _c_47cd2f[var0];
      switch (var2 != null ? 597671370 : -850706808) {
         case -850706808:
            byte[] var3 = _b_4f693c[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -56,
               76,
               56,
               -65,
               106,
               123,
               -113,
               -37,
               -99,
               -114,
               24,
               -119,
               -119,
               49,
               73,
               -46,
               11,
               -25,
               -116,
               119,
               114,
               -115,
               -12,
               -40,
               104,
               -52,
               58,
               -79,
               -21,
               3,
               75,
               17
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -181745474 : 1610508862) {
                  case -181745474:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-642989774) {
                        case -642989774:
                           continue;
                        default:
                           throw null;
                     }
                  case 1610508862:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_47cd2f[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 597671370:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_4f693c[0] = new byte[]{98, 90, 27, -22, -125, 120, -89, -126, 120, -61, 54, -35, 121, 54};
      _b_4f693c[1] = new byte[]{-117, 124, 56, 120, 49, 79, -37, 28, -34, -85, 9, 64, -42, 9, 73, 5, 6, -48, -103, -80, 51, -87, -14, 19};
      _b_4f693c[2] = new byte[]{93, -36, 97, -58, -68, -7, -64, -96, 85};
      _b_4f693c[3] = new byte[]{-6, 2, -65, 48, 23, 56, 11};
      _b_4f693c[4] = new byte[]{123, -17, -63, -106, -51};
      _b_4f693c[5] = new byte[]{-72, -29, 29, -16, 26, -43};
   }

   private static YamlConfiguration _native_api_10(File var0) {
      if ((4380 * 4381 & 1) != 0) {
         throw null;
      } else if (!_jvm_bridge_15(var0)) {
         return _jvm_bridge_16(var0);
      } else {
         SqlYamlConfiguration var1 = new SqlYamlConfiguration();

         try {
            _jvm_bridge_17(var1, var0);
            return var1;
         } catch (InvalidConfigurationException | IOException var4) {
            String var3 = var0.getName();
            throw new SqlStorageException(
               new String(
                     new char[]{
                        (char)('\ua4cf' ^ 'ꒌ'),
                        (char)(13244 ^ 13277),
                        (char)(20275 ^ 20317),
                        (char)('鼖' ^ '齸'),
                        (char)('뽱' ^ '뼞'),
                        (char)(8906 ^ 8894),
                        (char)(10039 ^ 10007),
                        (char)(10419 ^ 10433),
                        (char)(19355 ^ 19454),
                        (char)('\ue312' ^ '\ue373'),
                        (char)(7212 ^ 7240),
                        (char)(9418 ^ 9450),
                        (char)(12178 ^ 12278),
                        (char)('듥' ^ '뒄'),
                        (char)('\ua48e' ^ 'ꓺ'),
                        (char)(24742 ^ 24775),
                        (char)(27552 ^ 27520),
                        (char)(32711 ^ 32675),
                        (char)('괾' ^ '굑'),
                        (char)('蓄' ^ '蒧'),
                        (char)('\ued1e' ^ '\ued6b'),
                        (char)('貹' ^ '賔'),
                        (char)('ꥮ' ^ 'ꤋ'),
                        (char)(26787 ^ 26829),
                        (char)('郓' ^ '邧'),
                        (char)('쬚' ^ '쬺')
                     }
                  )
                  + var3,
               var4
            );
         }
      }
   }

   private static YamlConfiguration _native_api_11(Reader var0) {
      if ((5541 * 5542 & 1) != 0) {
         throw null;
      } else {
         SqlYamlConfiguration var1 = new SqlYamlConfiguration();

         try {
            _jvm_bridge_18(var1, var0);
            return var1;
         } catch (InvalidConfigurationException | IOException var3) {
            throw new SqlStorageException(
               new String(
                  new char[]{
                     (char)('行' ^ '蠏'),
                     (char)(9956 ^ 9861),
                     (char)('\uab6d' ^ 'ꬃ'),
                     (char)(22704 ^ 22750),
                     (char)('칄' ^ '츫'),
                     (char)('驙' ^ '騭'),
                     (char)(18865 ^ 18833),
                     (char)(23405 ^ 23305),
                     (char)('镮' ^ '锋'),
                     (char)(30047 ^ 30012),
                     (char)('굩' ^ '괆'),
                     (char)(21830 ^ 21794),
                     (char)(11391 ^ 11290),
                     (char)('\udc96' ^ '\udcb6'),
                     (char)(6568 ^ 6604),
                     (char)('\ue217' ^ '\ue276'),
                     (char)('胾' ^ '肊'),
                     (char)('\ude03' ^ '\ude62'),
                     (char)('헊' ^ '헪'),
                     (char)(7151 ^ 7051),
                     (char)(10509 ^ 10594),
                     (char)('꼸' ^ '꽛'),
                     (char)('韙' ^ '鞬'),
                     (char)('闓' ^ '閾'),
                     (char)('붳' ^ '뷖'),
                     (char)(14966 ^ 14872),
                     (char)(12332 ^ 12376)
                  }
               ),
               var3
            );
         }
      }
   }

   private void _native_api_12(File var1) {
      switch ((72 * 73 & 1) != 0 ? -1591954485 : -1554704988) {
         case -1591954485:
            throw null;
         case -1554704988:
            switch (!_jvm_bridge_19(var1) ? 49686686 : 38812955) {
               case 38812955:
                  String var2 = _jvm_bridge_20(var1);

                  _jvm_bridge_21(this, switch (var2 == null ? 380366383 : -592224842) {
                     case -592224842 -> var2;
                     case 380366383 -> {
                        yield "";
                        switch (-2126169712) {
                           case -2126169712:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  });
                  return;
               case 49686686:
                  super.load(var1);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_13(File var1) {
      switch ((5494 * 5495 & 1) != 0 ? -876978205 : -6235770) {
         case -876978205:
            throw null;
         case -6235770:
            switch (!_jvm_bridge_22(var1) ? 1189688083 : -1155566057) {
               case -1155566057:
                  _jvm_bridge_24(var1, _jvm_bridge_23(this));
                  return;
               case 1189688083:
                  super.save(var1);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_14() {
      _c_47cd2f = new String[6];
      _b_4f693c = new byte[6][];
      _str_chunk_0();
      _sec_603bc7();
   }

   private static boolean _jvm_bridge_15(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static YamlConfiguration _jvm_bridge_16(File var0) {
      return ConfigApi.loadConfiguration(var0);
   }

   private static void _jvm_bridge_17(SqlYamlConfiguration var0, File var1) {
      var0.load(var1);
   }

   private static void _jvm_bridge_18(SqlYamlConfiguration var0, Reader var1) {
      var0.load(var1);
   }

   private static boolean _jvm_bridge_19(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static String _jvm_bridge_20(File var0) {
      return SqlDocuments.readText(var0);
   }

   private static void _jvm_bridge_21(SqlYamlConfiguration var0, String var1) {
      var0.loadFromString(var1);
   }

   private static boolean _jvm_bridge_22(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static String _jvm_bridge_23(SqlYamlConfiguration var0) {
      return var0.saveToString();
   }

   private static void _jvm_bridge_24(File var0, String var1) {
      SqlDocuments.writeText(var0, var1);
   }
}
