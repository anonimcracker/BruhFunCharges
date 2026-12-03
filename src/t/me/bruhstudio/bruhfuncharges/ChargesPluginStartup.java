package t.me.bruhstudio.bruhfuncharges;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import t.me.bruhstudio.bruhfuncharges.api.ChargesApi;
import t.me.bruhstudio.bruhfuncharges.command.ChargeShopCommand;
import t.me.bruhstudio.bruhfuncharges.command.ChargesCommand;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;
import t.me.bruhstudio.bruhfuncharges.gui.Guis;
import t.me.bruhstudio.bruhfuncharges.hook.ChargesExpansion;
import t.me.bruhstudio.bruhfuncharges.settings.SettingsAccess;
import t.me.bruhstudio.bruhfuncharges.shop.Catalog;
import t.me.bruhstudio.bruhfuncharges.shop.Delivery;
import t.me.bruhstudio.bruhfuncharges.shop.ShopService;
import t.me.bruhstudio.bruhfuncharges.shop.ShopView;
import t.me.bruhstudio.bruhfuncharges.text.Texts;
import t.me.bruhstudio.bruhfunsettings.api.BruhFunSettingsApi;

final class ChargesPluginStartup {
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
   private final ChargesPlugin owner;
   private static String[] _c_f5744b;
   private static byte[][] _b_75f2da;

   ChargesPluginStartup(ChargesPlugin var1) {
      this.owner = var1;
   }

   void onEnable() {
      this._native_api_9();
   }

   private static ChargesService.Listener _lambda_bridge_2(ChargesPluginSchedule var0) {
      return _jvm_bridge_10(var0);
   }

   private static void _sec_236f94() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_24a502(int var0, int var1) {
      String var2 = _c_f5744b[var0];
      switch (var2 != null ? 1859983895 : -718158839) {
         case -718158839:
            byte[] var3 = _b_75f2da[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               81,
               6,
               76,
               62,
               -36,
               -119,
               119,
               -36,
               104,
               30,
               75,
               -96,
               -36,
               -9,
               13,
               110,
               -86,
               -50,
               -69,
               103,
               -67,
               95,
               59,
               102,
               27,
               -114,
               60,
               -61,
               16,
               -18,
               109,
               108
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 734756517 : -45826508) {
                  case -45826508:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_f5744b[var0] = var7;
                     return var7;
                  case 734756517:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1182967869) {
                        case -1182967869:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1859983895:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_75f2da[0] = new byte[]{-45, 60, 125, 53, 109, -95, 5, -63, -44, 36, 100, -71, 109, -33, 126, 105, 19, -7};
      _b_75f2da[1] = new byte[]{61, -121, 71, -84, -76, 5, 110};
      _b_75f2da[2] = new byte[]{-107, -87, 25, 14, 28, 43, 48, -10, -96, -87};
      _b_75f2da[3] = new byte[]{
         -94,
         -116,
         96,
         47,
         -33,
         111,
         8,
         -88,
         -1,
         -7,
         7,
         -44,
         68,
         16,
         79,
         27,
         8,
         40,
         -53,
         -29,
         78,
         -38,
         23,
         120,
         -24,
         2,
         17,
         -23,
         -30,
         94,
         65,
         112,
         -93,
         -77,
         97,
         22,
         -33,
         110,
         52,
         -88,
         -16,
         -7,
         7,
         -44,
         76,
         16,
         73,
         26,
         52
      };
      _b_75f2da[4] = new byte[]{110, -71, -86, 93, -96, 35, -102, -77, 24, -6, -96, -62, -71, 89};
      _b_75f2da[5] = new byte[]{-31, -84, 112, 62, 116, 39, 31, -36, -40, -95, 102, -82, 112, 85, 49, 126, 84, 99, -110, 103, 15, -31, 1, 106};
      _b_75f2da[6] = new byte[]{104, 4, 44, -128, -90, -103, 1, 96, 12};
      _b_75f2da[7] = new byte[]{-24, 76, -14, 118, 42, -50, -54};
      _b_75f2da[8] = new byte[]{21, 6, -56, -48, -116};
      _b_75f2da[9] = new byte[]{22, -23, -106, -89, -101, 103};
   }

   private void _native_api_9() {
      if ((2685 * 2686 & 1) != 0) {
         throw null;
      } else {
         if (_jvm_bridge_12(this.owner)) {
            BruhFunSettingsApi var1 = (BruhFunSettingsApi)Bukkit.getServicesManager().load(BruhFunSettingsApi.class);
            if (var1 == null) {
               _jvm_bridge_13(this.owner)
                  .severe(
                     new String(
                        new char[]{
                           (char)(31132 ^ 31198),
                           (char)(18436 ^ 18550),
                           (char)(20272 ^ 20293),
                           (char)(32709 ^ 32685),
                           (char)('鄘' ^ '酞'),
                           (char)(20844 ^ 20761),
                           (char)(15577 ^ 15543),
                           (char)('誋' ^ '諘'),
                           (char)(16652 ^ 16745),
                           (char)(28739 ^ 28727),
                           (char)(16178 ^ 16198),
                           (char)(30842 ^ 30739),
                           (char)('ꉺ' ^ 'ꈔ'),
                           (char)(21533 ^ 21626),
                           (char)('\uee87' ^ '\ueef4'),
                           (char)(24716 ^ 24748),
                           (char)(13519 ^ 12530),
                           (char)(31175 ^ 32242),
                           (char)('귩' ^ '귉'),
                           (char)(18964 ^ 20009),
                           (char)(11293 ^ 10285),
                           (char)(13994 ^ 12947),
                           (char)(5559 ^ 4483),
                           (char)(16264 ^ 15293),
                           (char)(28317 ^ 27296),
                           (char)('貆' ^ '貪'),
                           (char)(9881 ^ 9913),
                           (char)('줥' ^ '촚'),
                           (char)(13233 ^ 14218),
                           (char)('靥' ^ '鍕'),
                           (char)(5990 ^ 4949),
                           (char)('ꯂ' ^ '꿺'),
                           (char)(31178 ^ 32247),
                           (char)('뚦' ^ '뚆'),
                           (char)('\ue88b' ^ '\uecb9'),
                           (char)('蕰' ^ '脻'),
                           (char)(31012 ^ 32030),
                           (char)(21563 ^ 20480),
                           (char)(32063 ^ 31089),
                           (char)(18953 ^ 20046),
                           (char)('違' ^ '鑠'),
                           (char)('\uefe4' ^ '\uebd9')
                        }
                     )
                  );
               Bukkit.getPluginManager().disablePlugin(this.owner);
            } else {
               try {
                  _jvm_bridge_14(this.owner).mkdirs();
                  this.owner.settings = new Settings(this.owner);
                  _jvm_bridge_15(this.owner.settings);
                  this.owner.texts = new Texts(var1.scope(this.owner, _str_24a502(0, 2120047572), _str_24a502(1, -529864433)));
                  this.owner.catalog = new Catalog(this.owner);
                  _jvm_bridge_16(this.owner.catalog);
                  this.owner.service = new ChargesService(this.owner, this.owner.settings);
                  _jvm_bridge_18(this.owner.service, _jvm_bridge_17(this.owner.catalog));
                  ChargesService var10000 = this.owner.service;
                  ChargesPluginSchedule var10001 = this.owner.chargesPluginSchedule;
                  Objects.requireNonNull(this.owner.chargesPluginSchedule);
                  _jvm_bridge_20(var10000, _jvm_bridge_19(var10001));
                  this.owner.shop = new ShopService(this.owner.settings, this.owner.catalog, this.owner.service, new Delivery(this.owner));
                  this.owner.view = new ShopView(this.owner);
                  this.owner.guis = new Guis(this.owner);
                  _jvm_bridge_21(this.owner.guis);
                  _jvm_bridge_22(this.owner).getServicesManager().register(ChargesApi.class, this.owner.service, this.owner, ServicePriority.Normal);
                  ChargesCommand var2 = new ChargesCommand(this.owner);
                  _jvm_bridge_23(this.owner, _str_24a502(1, -529864433)).setExecutor(var2);
                  _jvm_bridge_24(this.owner, _str_24a502(1, -529864433)).setTabCompleter(var2);
                  _jvm_bridge_25(this.owner, _str_24a502(2, 1110755239)).setExecutor(new ChargeShopCommand(this.owner));
                  this.owner.expansion = new ChargesExpansion(this.owner);
                  _jvm_bridge_26(this.owner.expansion);
                  _jvm_bridge_27(this.owner.chargesPluginSchedule);
                  _jvm_bridge_28(this.owner.chargesPluginSchedule);
               } catch (Exception var3) {
                  _jvm_bridge_29(this.owner).log(Level.SEVERE, _str_24a502(3, -1526974685), (Throwable)var3);
                  Bukkit.getPluginManager().disablePlugin(this.owner);
               }
            }
         }
      }
   }

   private static ChargesService.Listener _jvm_bridge_10(ChargesPluginSchedule var0) {
      return var0::changed;
   }

   private static void _native_clinit_11() {
      _c_f5744b = new String[10];
      _b_75f2da = new byte[10][];
      _str_chunk_0();
      _sec_236f94();
   }

   private static boolean _jvm_bridge_12(Plugin var0) {
      return SettingsAccess.start(var0);
   }

   private static Logger _jvm_bridge_13(ChargesPlugin var0) {
      return var0.getLogger();
   }

   private static File _jvm_bridge_14(ChargesPlugin var0) {
      return var0.getDataFolder();
   }

   private static void _jvm_bridge_15(Settings var0) {
      var0.load();
   }

   private static void _jvm_bridge_16(Catalog var0) {
      var0.load();
   }

   private static List _jvm_bridge_17(Catalog var0) {
      return var0.limitedIds();
   }

   private static void _jvm_bridge_18(ChargesService var0, Collection var1) {
      var0.countedProducts(var1);
   }

   private static ChargesService.Listener _jvm_bridge_19(ChargesPluginSchedule var0) {
      return _lambda_bridge_2(var0);
   }

   private static void _jvm_bridge_20(ChargesService var0, ChargesService.Listener var1) {
      var0.onChange(var1);
   }

   private static void _jvm_bridge_21(Guis var0) {
      var0.enable();
   }

   private static Server _jvm_bridge_22(ChargesPlugin var0) {
      return var0.getServer();
   }

   private static PluginCommand _jvm_bridge_23(ChargesPlugin var0, String var1) {
      return var0.getCommand(var1);
   }

   private static PluginCommand _jvm_bridge_24(ChargesPlugin var0, String var1) {
      return var0.getCommand(var1);
   }

   private static PluginCommand _jvm_bridge_25(ChargesPlugin var0, String var1) {
      return var0.getCommand(var1);
   }

   private static boolean _jvm_bridge_26(ChargesExpansion var0) {
      return var0.register();
   }

   private static void _jvm_bridge_27(ChargesPluginSchedule var0) {
      var0.scheduleBurn();
   }

   private static void _jvm_bridge_28(ChargesPluginSchedule var0) {
      var0.scheduleWeekly();
   }

   private static Logger _jvm_bridge_29(ChargesPlugin var0) {
      return var0.getLogger();
   }
}
