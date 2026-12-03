package t.me.bruhstudio.bruhfuncharges;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;
import t.me.bruhstudio.bruhfuncharges.gui.Guis;
import t.me.bruhstudio.bruhfuncharges.hook.ChargesExpansion;
import t.me.bruhstudio.bruhfuncharges.settings.SettingsAccess;
import t.me.bruhstudio.bruhfuncharges.shop.Catalog;
import t.me.bruhstudio.bruhfuncharges.shop.ShopService;
import t.me.bruhstudio.bruhfuncharges.shop.ShopView;
import t.me.bruhstudio.bruhfuncharges.storage.SqlSettings;
import t.me.bruhstudio.bruhfuncharges.storage.SqlStorage;
import t.me.bruhstudio.bruhfuncharges.storage.SqlYamlConfiguration;
import t.me.bruhstudio.bruhfuncharges.text.Texts;
import t.me.bruhstudio.bruhfunsettings.config.bridge.PluginConfig;

public final class ChargesPlugin extends JavaPlugin {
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
   private PluginConfig commonPluginConfig;
   final ChargesPluginSchedule chargesPluginSchedule = new ChargesPluginSchedule(this);
   final ChargesPluginStartup chargesPluginStartup = new ChargesPluginStartup(this);
   Settings settings;
   Texts texts;
   Catalog catalog;
   ChargesService service;
   ShopService shop;
   ShopView view;
   Guis guis;
   ChargesExpansion expansion;
   BukkitTask burnTask;
   BukkitTask weeklyTask;
   private static String[] _c_4fe4ff;
   private static byte[][] _b_eaf1b2;

   private synchronized PluginConfig commonPluginConfig() {
      return this._native_api_25();
   }

   public void saveConfig() {
      this._native_api_26();
   }

   public void saveDefaultConfig() {
      this._native_api_27();
   }

   public void onEnable() {
      t.me.bruhstudio.bruhfuncharges.config.KeyNumberGate.register(this);
      this._native_api_28();
   }

   public void onDisable() {
      this._native_api_29();
   }

   public void reloadAll() {
      this._native_api_30();
   }

   public String source(CommandSender var1, String var2) {
      return this._native_api_31(var1, var2);
   }

   public Settings settings() {
      return this._native_api_32();
   }

   public Texts texts() {
      return this._native_api_33();
   }

   public Catalog catalog() {
      return this._native_api_34();
   }

   public ChargesService service() {
      return this._native_api_35();
   }

   public ShopService shop() {
      return this._native_api_36();
   }

   public ShopView view() {
      return this._native_api_37();
   }

   public Guis guis() {
      return this._native_api_38();
   }

   public FileConfiguration getConfig() {
      return this._native_api_39();
   }

   public void reloadConfig() {
      this._native_api_40();
   }

   public void onLoad() {
      this._native_api_41();
   }

   private static Function _lambda_bridge_18() {
      return _jvm_bridge_42();
   }

   private static void _sec_5fd5cc() {
   }

   static {
      _native_clinit_43();
   }

   private static String _str_6e95de(int var0, int var1) {
      String var2 = _c_4fe4ff[var0];
      switch (var2 != null ? 2059851879 : 1600231239) {
         case 1600231239:
            byte[] var3 = _b_eaf1b2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               18,
               97,
               -128,
               17,
               -102,
               -3,
               -27,
               97,
               13,
               -59,
               114,
               -100,
               38,
               -68,
               -74,
               -28,
               58,
               91,
               -115,
               -99,
               -20,
               -39,
               66,
               90,
               44,
               108,
               -20,
               110,
               -84,
               -107,
               62,
               -118
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1000364425 : -378033143) {
                  case -378033143:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4fe4ff[var0] = var7;
                     return var7;
                  case 1000364425:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1037009822) {
                        case 1037009822:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 2059851879:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_eaf1b2[0] = new byte[]{-9, -44, 113, 64, 60, 93, 31, 60, -89, 43, -114, -52, -103, 24};
      _b_eaf1b2[1] = new byte[]{37, 21, 87, -46, -75, -115, 102, -94, 58, -92, -76, 81, 13, -64, 97, 55, 67, 40, 79, 94, -39, -71, -109, -107};
      _b_eaf1b2[2] = new byte[]{-112, 35, 9, 108, 91, -83, 122, 30, -46};
      _b_eaf1b2[3] = new byte[]{-30, 87, -48, -102, 37, -58, -74};
      _b_eaf1b2[4] = new byte[]{41, -52, -85, 60, -75};
      _b_eaf1b2[5] = new byte[]{-15, 29, 117, 90, 121, -128};
   }

   private PluginConfig _native_api_25() {
      switch ((6134 * 6135 & 1) != 0 ? 1530720065 : -761788877) {
         case -761788877:
            switch (this.commonPluginConfig == null ? -206321765 : 516405133) {
               case -206321765:
                  this.commonPluginConfig = new PluginConfig(this, _jvm_bridge_44());
               case 516405133:
                  return this.commonPluginConfig;
               default:
                  throw null;
            }
         case 1530720065:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_26() {
      switch ((6725 * 6726 & 1) != 0 ? -839518015 : -1257853630) {
         case -1257853630:
            _jvm_bridge_46(_jvm_bridge_45(this));
            return;
         case -839518015:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_27() {
      switch ((4290 * 4291 & 1) != 0 ? 1907679350 : -56552135) {
         case -56552135:
            _jvm_bridge_48(_jvm_bridge_47(this));
            return;
         case 1907679350:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_28() {
      switch ((702 * 703 & 1) != 0 ? 704675098 : 2113138205) {
         case 704675098:
            throw null;
         case 2113138205:
            _jvm_bridge_49();
            _jvm_bridge_50(this.chargesPluginStartup);
            _jvm_bridge_51(this);
            return;
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_29() {
      if ((4440 * 4441 & 1) != 0) {
         throw null;
      } else {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            boolean var8 = false /* VF: Semaphore variable */;

            try {
               var8 = true;
               var5 = true;
               if (this.burnTask != null) {
                  this.burnTask.cancel();
               }

               if (this.weeklyTask != null) {
                  this.weeklyTask.cancel();
               }

               if (this.expansion != null) {
                  _jvm_bridge_52(this.expansion);
               }

               if (this.guis != null) {
                  _jvm_bridge_53(this.guis);
               }

               Bukkit.getServicesManager().unregisterAll(this);
               if (this.service != null) {
                  _jvm_bridge_54(this.service);
                  var8 = false;
               } else {
                  var8 = false;
               }
            } finally {
               if (var8) {
                  _jvm_bridge_56();
               }
            }

            _jvm_bridge_55();
            var5 = false;
         } finally {
            if (var5) {
               _jvm_bridge_58();
            }
         }

         _jvm_bridge_57();
      }
   }

   private void _native_api_30() {
      switch ((5199 * 5200 & 1) != 0 ? 888313947 : -1311410558) {
         case -1311410558:
            _jvm_bridge_59();
            _jvm_bridge_60(this.settings);
            _jvm_bridge_61(this.catalog);
            _jvm_bridge_63(this.service, _jvm_bridge_62(this.catalog));
            _jvm_bridge_64(this.guis);
            _jvm_bridge_65(this.chargesPluginSchedule);
            _jvm_bridge_66(this.chargesPluginSchedule);
            return;
         case 888313947:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_31(CommandSender var1, String var2) {
      switch ((463 * 464 & 1) != 0 ? -251826326 : 110023812) {
         case -251826326:
            throw null;
         case 110023812:
            return _jvm_bridge_67(this.chargesPluginSchedule, var1, var2);
         default:
            throw null;
      }
   }

   private Settings _native_api_32() {
      switch ((6068 * 6069 & 1) != 0 ? 989067642 : -214234213) {
         case -214234213:
            return this.settings;
         case 989067642:
            throw null;
         default:
            throw null;
      }
   }

   private Texts _native_api_33() {
      switch ((3530 * 3531 & 1) != 0 ? -1953775165 : -1970529232) {
         case -1970529232:
            return this.texts;
         case -1953775165:
            throw null;
         default:
            throw null;
      }
   }

   private Catalog _native_api_34() {
      switch ((7462 * 7463 & 1) != 0 ? 358156216 : 817185350) {
         case 358156216:
            throw null;
         case 817185350:
            return this.catalog;
         default:
            throw null;
      }
   }

   private ChargesService _native_api_35() {
      switch ((139 * 140 & 1) != 0 ? 727187379 : -1297617411) {
         case -1297617411:
            return this.service;
         case 727187379:
            throw null;
         default:
            throw null;
      }
   }

   private ShopService _native_api_36() {
      switch ((437 * 438 & 1) != 0 ? 1539052005 : 139743228) {
         case 139743228:
            return this.shop;
         case 1539052005:
            throw null;
         default:
            throw null;
      }
   }

   private ShopView _native_api_37() {
      switch ((8662 * 8663 & 1) != 0 ? 1054531652 : 2056406612) {
         case 1054531652:
            throw null;
         case 2056406612:
            return this.view;
         default:
            throw null;
      }
   }

   private Guis _native_api_38() {
      switch ((5223 * 5224 & 1) != 0 ? 1665831692 : -947629206) {
         case -947629206:
            return this.guis;
         case 1665831692:
            throw null;
         default:
            throw null;
      }
   }

   private FileConfiguration _native_api_39() {
      switch ((2394 * 2395 & 1) != 0 ? 823449254 : 549234533) {
         case 549234533:
            return _jvm_bridge_69(
               new File(
                  _jvm_bridge_68(this),
                  new String(
                     new char[]{
                        (char)(7827 ^ 7920),
                        (char)('鋁' ^ '銮'),
                        (char)(11394 ^ 11500),
                        (char)(26969 ^ 26943),
                        (char)('쥄' ^ '줭'),
                        (char)('赎' ^ '贩'),
                        (char)('뛓' ^ '뛽'),
                        (char)(10478 ^ 10391),
                        (char)(18484 ^ 18521),
                        (char)(30357 ^ 30457)
                     }
                  )
               )
            );
         case 823449254:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_40() {
      switch ((9109 * 9110 & 1) != 0 ? -1955354216 : 249110628) {
         case -1955354216:
            throw null;
         case 249110628:
            _jvm_bridge_70();
            _jvm_bridge_71(this);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_41() {
      switch ((5915 * 5916 & 1) != 0 ? 1123637170 : 691233289) {
         case 691233289:
            super.onLoad();
            return;
         case 1123637170:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_42() {
      return SqlYamlConfiguration::loadConfiguration;
   }

   private static void _native_clinit_43() {
      _c_4fe4ff = new String[6];
      _b_eaf1b2 = new byte[6][];
      _str_chunk_0();
      _sec_5fd5cc();
   }

   private static Function _jvm_bridge_44() {
      return _lambda_bridge_18();
   }

   private static PluginConfig _jvm_bridge_45(ChargesPlugin var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_46(PluginConfig var0) {
      var0.saveConfig();
   }

   private static PluginConfig _jvm_bridge_47(ChargesPlugin var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_48(PluginConfig var0) {
      var0.saveDefaultConfig();
   }

   private static SqlSettings _jvm_bridge_49() {
      return SqlStorage.settings();
   }

   private static void _jvm_bridge_50(ChargesPluginStartup var0) {
      var0.onEnable();
   }

   private static void _jvm_bridge_51(ChargesPlugin var0) {
      SettingsReloadBinding.install(var0);
   }

   private static boolean _jvm_bridge_52(ChargesExpansion var0) {
      return var0.unregister();
   }

   private static void _jvm_bridge_53(Guis var0) {
      var0.disable();
   }

   private static void _jvm_bridge_54(ChargesService var0) {
      var0.close();
   }

   private static void _jvm_bridge_55() {
      SettingsAccess.close();
   }

   private static void _jvm_bridge_56() {
      SettingsAccess.close();
   }

   private static void _jvm_bridge_57() {
      SqlStorage.close();
   }

   private static void _jvm_bridge_58() {
      SqlStorage.close();
   }

   private static void _jvm_bridge_59() {
      SettingsAccess.reload();
   }

   private static void _jvm_bridge_60(Settings var0) {
      var0.load();
   }

   private static void _jvm_bridge_61(Catalog var0) {
      var0.load();
   }

   private static List _jvm_bridge_62(Catalog var0) {
      return var0.limitedIds();
   }

   private static void _jvm_bridge_63(ChargesService var0, Collection var1) {
      var0.countedProducts(var1);
   }

   private static void _jvm_bridge_64(Guis var0) {
      var0.reload();
   }

   private static void _jvm_bridge_65(ChargesPluginSchedule var0) {
      var0.scheduleBurn();
   }

   private static void _jvm_bridge_66(ChargesPluginSchedule var0) {
      var0.scheduleWeekly();
   }

   private static String _jvm_bridge_67(ChargesPluginSchedule var0, CommandSender var1, String var2) {
      return var0.source(var1, var2);
   }

   private static File _jvm_bridge_68(ChargesPlugin var0) {
      return var0.getDataFolder();
   }

   private static YamlConfiguration _jvm_bridge_69(File var0) {
      return SettingsAccess.yaml(var0);
   }

   private static void _jvm_bridge_70() {
      SettingsAccess.reload();
   }

   private static FileConfiguration _jvm_bridge_71(ChargesPlugin var0) {
      return var0.getConfig();
   }
}
