package t.me.bruhstudio.bruhfuncharges.settings;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.logging.Logger;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import t.me.bruhstudio.bruhfunsettings.api.BruhFunSettingsApi;
import t.me.bruhstudio.bruhfunsettings.api.SettingsDocuments;

public final class SettingsAccess {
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
   private static Plugin owner;
   private static SettingsDocuments documents;
   private static String[] _c_5b6d91;
   private static byte[][] _b_f8adf2;

   private SettingsAccess() {
   }

   public static boolean start(Plugin var0) {
      return _native_api_21(var0);
   }

   public static YamlConfiguration yaml(File var0) {
      return _native_api_22(var0);
   }

   public static void onReload(Runnable var0) {
      _native_api_23(var0);
   }

   public static void reload() {
      _native_api_24();
   }

   public static void close() {
      _native_api_25();
   }

   private static void _sec_557128() {
   }

   static {
      _native_clinit_26();
   }

   private static SettingsDocuments _f_4cf0e0() {
      return documents;
   }

   private static Plugin _f_fd5991() {
      return owner;
   }

   private static SettingsDocuments _f_185022() {
      return documents;
   }

   private static SettingsDocuments _f_b7ce24() {
      return documents;
   }

   private static SettingsDocuments _f_1782f8() {
      return documents;
   }

   private static SettingsDocuments _f_8057b1() {
      return documents;
   }

   private static SettingsDocuments _f_ac134e() {
      return documents;
   }

   private static SettingsDocuments _f_3ca865() {
      return documents;
   }

   private static SettingsDocuments _f_dd0a15() {
      return documents;
   }

   private static String _str_9a1399(int var0, int var1) {
      String var2 = _c_5b6d91[var0];
      switch (var2 != null ? -1529908250 : -596490693) {
         case -1529908250:
            return var2;
         case -596490693:
            byte[] var3 = _b_f8adf2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -83,
               66,
               105,
               115,
               -105,
               -78,
               63,
               -6,
               120,
               -45,
               109,
               -98,
               -38,
               17,
               82,
               -47,
               0,
               -94,
               122,
               -55,
               88,
               -117,
               59,
               -56,
               50,
               -90,
               -59,
               -8,
               -67,
               88,
               -29,
               -60
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1517889799 : -1471109397) {
                  case -1471109397:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5b6d91[var0] = var7;
                     return var7;
                  case 1517889799:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1595838442) {
                        case -1595838442:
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
      _b_f8adf2[0] = new byte[]{
         90,
         -48,
         -53,
         -69,
         -112,
         77,
         -6,
         87,
         -17,
         44,
         -84,
         50,
         125,
         -17,
         -93,
         124,
         -111,
         93,
         -67,
         100,
         -62,
         117,
         -62,
         -107,
         -59,
         52,
         103,
         53,
         75,
         -10,
         64,
         59,
         91,
         -19,
         -53,
         -80,
         96,
         36,
         -99,
         61,
         -113,
         68,
         37,
         -61
      };
      _b_f8adf2[1] = new byte[]{
         -60,
         112,
         -2,
         32,
         -1,
         -68,
         -87,
         -101,
         16,
         -36,
         -6,
         -61,
         -77,
         39,
         -59,
         -120,
         105,
         -107,
         29,
         -6,
         83,
         -44,
         -63,
         -5,
         62,
         9,
         82,
         -92,
         -44,
         103,
         116,
         -104,
         -60,
         119,
         -2,
         40,
         14,
         -19,
         -54,
         -55,
         122,
         -116,
         -102,
         -83,
         -41,
         78,
         -96,
         -30,
         2,
         -4,
         -79,
         -5,
         103,
         -44,
         -52
      };
      _b_f8adf2[2] = new byte[]{3, 92, 17, 87, 122, -71, 76, -46, -103, -106, 24, -69, 46, 30};
      _b_f8adf2[3] = new byte[]{105, -91, -59, -67, 75, 81, -57, 52, -68, 33, -48, 94, 2, -2, -2, 15, -118, 66, -61, 7, -98, 120, -111, 10};
      _b_f8adf2[4] = new byte[]{124, -1, -73, 3, 5, 29, -9, -120, -12};
      _b_f8adf2[5] = new byte[]{-61, 17, 104, 124, -74, -20, 61};
      _b_f8adf2[6] = new byte[]{104, 79, 55, -38, 70};
      _b_f8adf2[7] = new byte[]{-31, 7, -21, 53, -37, -10};
   }

   private static boolean _native_api_21(Plugin var0) {
      if ((1227 * 1228 & 1) != 0) {
         throw null;
      } else {
         try {
            RegisteredServiceProvider var1 = var0.getServer().getServicesManager().getRegistration(BruhFunSettingsApi.class);
            if (var1 != null && var1.getPlugin().isEnabled()) {
               owner = var0;
               documents = new SettingsDocuments(var0, (BruhFunSettingsApi)var1.getProvider());
               _jvm_bridge_27(var0);
               return ((2037890846 ^ 2037890847) != 0);
            } else {
               throw new IllegalStateException(
                  new String(
                     new char[]{
                        (char)('쳁' ^ '철'),
                        (char)(11494 ^ 11414),
                        (char)(19713 ^ 19816),
                        (char)(11229 ^ 11261),
                        (char)(26576 ^ 26546),
                        (char)('\ue805' ^ '\ue877'),
                        (char)('붧' ^ '뷒'),
                        (char)('\udd10' ^ '\udd78'),
                        (char)('턧' ^ '텁'),
                        (char)(9904 ^ 9925),
                        (char)(23102 ^ 23120),
                        (char)('덖' ^ '댥'),
                        (char)('\ue9a5' ^ '\ue9c0'),
                        (char)(27384 ^ 27276),
                        (char)(23766 ^ 23714),
                        (char)(8208 ^ 8313),
                        (char)('\ue61f' ^ '\ue671'),
                        (char)('\ue6b9' ^ '\ue6de'),
                        (char)('ꂭ' ^ 'ꃞ'),
                        (char)('\ue132' ^ '\ue112'),
                        (char)('찪' ^ '젗'),
                        (char)(10768 ^ 11813),
                        (char)(13724 ^ 12712),
                        (char)('폎' ^ 'ퟰ'),
                        (char)(21608 ^ 20521),
                        (char)(31358 ^ 32316),
                        (char)(31230 ^ 32189),
                        (char)(26765 ^ 27826),
                        (char)('꽿' ^ 'ꭊ'),
                        (char)(25152 ^ 26237)
                     }
                  )
               );
            }
         } catch (LinkageError | RuntimeException var3) {
            Logger var10000 = var0.getLogger();
            String var2 = var3.getMessage();
            var10000.severe(_str_9a1399(0, 2104635175) + var2);
            var0.getServer().getPluginManager().disablePlugin(var0);
            return ((-99760898 + 99760898) != 0);
         }
      }
   }

   private static YamlConfiguration _native_api_22(File var0) {
      switch ((455 * 456 & 1) != 0 ? -1541712730 : -149396441) {
         case -1541712730:
            throw null;
         case -149396441:
            switch (_jvm_bridge_28() == null ? -316873291 : 721467525) {
               case -316873291:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(5850 ^ 4839),
                           (char)('옏' ^ '숿'),
                           (char)('릞' ^ '뷟'),
                           (char)('밺' ^ '롸'),
                           (char)('뭋' ^ '뼋'),
                           (char)(14070 ^ 13000),
                           (char)(4520 ^ 5521),
                           (char)(27322 ^ 28288),
                           (char)(12606 ^ 13574),
                           (char)('蠺' ^ '蠚'),
                           (char)(27348 ^ 28393),
                           (char)(13725 ^ 12712),
                           (char)(6326 ^ 6294),
                           (char)('녂' ^ '땽'),
                           (char)(26127 ^ 25137),
                           (char)('\udc96' ^ '\ud8a2'),
                           (char)(32403 ^ 31401),
                           (char)('襚' ^ '赡'),
                           (char)(12307 ^ 13405),
                           (char)('쵄' ^ '줃'),
                           (char)('蠬' ^ '谙'),
                           (char)(29847 ^ 28842),
                           (char)('薝' ^ '臖'),
                           (char)(6475 ^ 6507),
                           (char)('鑼' ^ '遃'),
                           (char)('\ue281' ^ '\ue6c1'),
                           (char)(10412 ^ 11412),
                           (char)(20061 ^ 20093),
                           (char)(9097 ^ 10174),
                           (char)(15169 ^ 16241),
                           (char)(17802 ^ 16821),
                           (char)('왤' ^ '숧'),
                           (char)('푤' ^ '퀥'),
                           (char)(8954 ^ 9920),
                           (char)('뽰' ^ '뭅')
                        }
                     )
                  );
               case 721467525:
                  Path var1 = _jvm_bridge_29().getDataFolder().toPath().toAbsolutePath().normalize();
                  Path var2 = var0.toPath().toAbsolutePath().normalize();
                  switch (!var2.startsWith(var1) ? 1279576088 : 1789193546) {
                     case 1279576088:
                        throw new IllegalArgumentException(_str_9a1399(1, -481849415));
                     case 1789193546:
                        String var3 = var1.relativize(var2).toString().replace((char)(576216064 ^ 576216156), (char)(-159292552 + 159292599));
                        return _jvm_bridge_31(_jvm_bridge_30(), var3, var0);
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

   private static void _native_api_23(Runnable var0) {
      switch ((6126 * 6127 & 1) != 0 ? -2009881788 : 2066966279) {
         case -2009881788:
            throw null;
         case 2066966279:
            switch (_jvm_bridge_32() == null ? -2040257996 : -286950525) {
               case -2040257996:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)('\ua7e0' ^ 'ꏝ'),
                           (char)(11374 ^ 10334),
                           (char)('\uda18' ^ '\ude59'),
                           (char)('챡' ^ '젣'),
                           (char)(4117 ^ 5205),
                           (char)(13060 ^ 14138),
                           (char)('ꊷ' ^ 'Ꚏ'),
                           (char)(5557 ^ 4495),
                           (char)(13965 ^ 12981),
                           (char)('링' ^ '맡'),
                           (char)(19321 ^ 20292),
                           (char)(19950 ^ 18907),
                           (char)(8080 ^ 8112),
                           (char)(19919 ^ 18928),
                           (char)('赜' ^ '襢'),
                           (char)('삯' ^ '쒛'),
                           (char)('\ue910' ^ '\ued2a'),
                           (char)('얥' ^ '솞'),
                           (char)('뎯' ^ '럡'),
                           (char)(13754 ^ 12797),
                           (char)('떵' ^ '놀'),
                           (char)(20477 ^ 19392),
                           (char)('\ueba3' ^ '\uefe8'),
                           (char)('튕' ^ '튵'),
                           (char)('땏' ^ '녰'),
                           (char)('잊' ^ '쏊'),
                           (char)(31419 ^ 32387),
                           (char)(29748 ^ 29716),
                           (char)('켪' ^ '쬝'),
                           (char)(14632 ^ 15640),
                           (char)('ꦲ' ^ '궍'),
                           (char)(14784 ^ 15747),
                           (char)('Ꚉ' ^ 'ꋉ'),
                           (char)('萯' ^ '耕'),
                           (char)('\ue3d4' ^ '\ue7e1')
                        }
                     )
                  );
               case -286950525:
                  _jvm_bridge_34(_jvm_bridge_33(), var0);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_24() {
      switch ((4483 * 4484 & 1) != 0 ? 950272451 : 57744908) {
         case 57744908:
            switch (_jvm_bridge_35() == null ? -1766330983 : -1454887623) {
               case -1766330983:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(13086 ^ 14115),
                           (char)('\uda44' ^ '\ude74'),
                           (char)(17480 ^ 16393),
                           (char)('팝' ^ '흟'),
                           (char)(12555 ^ 13643),
                           (char)('顧' ^ '鱙'),
                           (char)(4845 ^ 5844),
                           (char)(13544 ^ 12498),
                           (char)(10377 ^ 11441),
                           (char)(4368 ^ 4400),
                           (char)(10530 ^ 11551),
                           (char)(23459 ^ 24470),
                           (char)('\uaafb' ^ 'ꫛ'),
                           (char)('쁺' ^ '쑅'),
                           (char)('낅' ^ '뒻'),
                           (char)(11206 ^ 12274),
                           (char)('\ue148' ^ '\ue572'),
                           (char)(5054 ^ 6021),
                           (char)('닊' ^ '뚄'),
                           (char)(20780 ^ 21867),
                           (char)(24299 ^ 23262),
                           (char)(10147 ^ 9118),
                           (char)(25244 ^ 26327),
                           (char)('핺' ^ '핚'),
                           (char)('賀' ^ '裿'),
                           (char)(32075 ^ 30987),
                           (char)(17259 ^ 18259),
                           (char)('눰' ^ '눐'),
                           (char)('\ue7c3' ^ '\ue3f4'),
                           (char)('긮' ^ 'ꨞ'),
                           (char)('\ue4f6' ^ '\ue0c9'),
                           (char)(20020 ^ 19063),
                           (char)(28389 ^ 27300),
                           (char)('먋' ^ '븱'),
                           (char)(31644 ^ 32681)
                        }
                     )
                  );
               case -1454887623:
                  _jvm_bridge_37(_jvm_bridge_36());
                  return;
               default:
                  throw null;
            }
         case 950272451:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_25() {
      switch ((3636 * 3637 & 1) != 0 ? 1145507780 : -376996072) {
         case -376996072:
            _jvm_bridge_38();
            switch (_jvm_bridge_39() != null ? -156740193 : -1177688147) {
               case -156740193:
                  _jvm_bridge_41(_jvm_bridge_40());
               case -1177688147:
                  documents = null;
                  owner = null;
                  return;
               default:
                  throw null;
            }
         case 1145507780:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_26() {
      _c_5b6d91 = new String[8];
      _b_f8adf2 = new byte[8][];
      _str_chunk_0();
      _sec_557128();
   }

   private static void _jvm_bridge_27(Plugin var0) {
      kolbasa2804673915.kolbasa4123580697(var0);
   }

   private static SettingsDocuments _jvm_bridge_28() {
      return _f_4cf0e0();
   }

   private static Plugin _jvm_bridge_29() {
      return _f_fd5991();
   }

   private static SettingsDocuments _jvm_bridge_30() {
      return _f_185022();
   }

   private static YamlConfiguration _jvm_bridge_31(SettingsDocuments var0, String var1, File var2) {
      return var0.yaml(var1, var2);
   }

   private static SettingsDocuments _jvm_bridge_32() {
      return _f_b7ce24();
   }

   private static SettingsDocuments _jvm_bridge_33() {
      return _f_1782f8();
   }

   private static void _jvm_bridge_34(SettingsDocuments var0, Runnable var1) {
      var0.onReload(var1);
   }

   private static SettingsDocuments _jvm_bridge_35() {
      return _f_8057b1();
   }

   private static SettingsDocuments _jvm_bridge_36() {
      return _f_ac134e();
   }

   private static void _jvm_bridge_37(SettingsDocuments var0) {
      var0.reload();
   }

   private static void _jvm_bridge_38() {
      SettingsMenus.close();
   }

   private static SettingsDocuments _jvm_bridge_39() {
      return _f_3ca865();
   }

   private static SettingsDocuments _jvm_bridge_40() {
      return _f_dd0a15();
   }

   private static void _jvm_bridge_41(SettingsDocuments var0) {
      var0.close();
   }
}
