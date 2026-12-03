package t.me.bruhstudio.bruhfuncharges.gui;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.settings.SettingsMenus;
import t.me.bruhstudio.bruhfuncharges.text.Texts;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.loader.MenuSupplier;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public final class Guis {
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
   private static final String[] FILES = new String[]{_str_aba15b(1, -1467586382), _str_aba15b(2, 182238101)};
   private final ChargesPlugin plugin;
   private final MenuLoader loader;
   private final Map<UUID, ShopMenu> open = new HashMap<>();
   private static String[] _c_de0b64 = new String[9];
   private static byte[][] _b_f0727e = new byte[9][];

   public Guis(ChargesPlugin var1) {
      this.plugin = var1;

      for (String var5 : FILES) {
         String var6 = new String(
               new char[]{
                  (char)('\ue12f' ^ '\ue168'),
                  (char)('램' ^ '럝'),
                  (char)(28893 ^ 28852),
                  (char)('흀' ^ '휳'),
                  (char)(23451 ^ 23476),
                  (char)('\ue82c' ^ '\ue85e'),
                  (char)(13934 ^ 13854),
                  (char)('\ud933' ^ '\ud91c')
               }
            )
            + var5;
         if (!new File(var1.getDataFolder(), var6).exists()) {
            var1.saveResource(var6, false);
         }
      }

      this.loader = new MenuLoader(
         SettingsMenus.folder(
            new File(
               var1.getDataFolder(), new String(new char[]{(char)(23038 ^ 22969), (char)(24633 ^ 24652), (char)('\ue777' ^ '\ue71e'), (char)(18673 ^ 18562)})
            )
         ),
         var1
      );
      this.loader
         .codecRegistry()
         .register(
            var1.settings().menu(new String(new char[]{(char)('鍆' ^ '錕'), (char)(22571 ^ 22595), (char)(20843 ^ 20740), (char)('벉' ^ '볹')})),
            _lambda_bridge_11(var1)
         );
      this.loader
         .codecRegistry()
         .register(
            var1.settings()
               .menu(
                  new String(
                     new char[]{
                        (char)('톣' ^ '퇠'),
                        (char)('ꙭ' ^ 'ꘂ'),
                        (char)(28644 ^ 28554),
                        (char)(18379 ^ 18349),
                        (char)(21454 ^ 21415),
                        (char)(13290 ^ 13208),
                        (char)('둍' ^ '될')
                     }
                  )
               ),
            _lambda_bridge_12(var1)
         );
   }

   public void enable() {
      this._native_api_19();
   }

   public void reload() {
      this._native_api_20();
   }

   public void disable() {
      this._native_api_21();
   }

   public void open(Player var1, String var2, @Nullable Menu var3, Map<String, String> var4) {
      this._native_api_22(var1, var2, var3, var4);
   }

   void track(Player var1, ShopMenu var2) {
      this._native_api_23(var1, var2);
   }

   void untrack(Player var1, ShopMenu var2) {
      this._native_api_24(var1, var2);
   }

   public void refresh(UUID var1) {
      this._native_api_25(var1);
   }

   static {
      _str_chunk_0();
      _sec_a51a18();
   }

   private static MenuSupplier _lambda_bridge_11(ChargesPlugin var0) {
      return _jvm_bridge_28(var0);
   }

   private static MenuSupplier _lambda_bridge_12(ChargesPlugin var0) {
      return _jvm_bridge_29(var0);
   }

   private static BiConsumer _lambda_bridge_13(Menu var0) {
      return _jvm_bridge_30(var0);
   }

   private static void _sec_a51a18() {
   }

   private static String _str_aba15b(int var0, int var1) {
      String var2 = _c_de0b64[var0];
      switch (var2 != null ? 751491152 : -1808379515) {
         case -1808379515:
            byte[] var3 = _b_f0727e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               120, -24, -98, 45, 83, 1, 127, 107, -94, 79, -88, 83, 15, -69, -59, -26, 21, 75, 126, 23, 106, 56, -66, 126, 100, 93, 22, -23, 32, -63, 95, -122
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1036839071 : 164381675) {
                  case 164381675:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_de0b64[var0] = var7;
                     return var7;
                  case 1036839071:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (737565870) {
                        case 737565870:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 751491152:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_f0727e[0] = new byte[]{122, -45, 95, 116, 70, 102, -95, 56, -85, 115};
      _b_f0727e[1] = new byte[]{-119, -24, 121, -9, -122, 12, -86, -85, 127, 87, 105, -114, -44, -3, 58, 35, -53};
      _b_f0727e[2] = new byte[]{-82, 59, 35, 85, -95, -33, -32, 14, 89, -110, 29, 43, -9, 71, 108, -123, -82, -119, -49, 113};
      _b_f0727e[3] = new byte[]{-86, -34, -20, -92, -62, 34, 6, -18, 63, 34, -41, -37, -121, -100};
      _b_f0727e[4] = new byte[]{-6, -2, -123, 10, -55, 19, 48, 76, 32, 76, -94, 122, -111, -91, -34, -47, -39, 90, 112, 48, -22, 58, -93, 85};
      _b_f0727e[5] = new byte[]{79, -66, 68, 121, 39, 69, -77, 61, -56};
      _b_f0727e[6] = new byte[]{-76, -33, 4, -53, -48, 59, -26};
      _b_f0727e[7] = new byte[]{-21, 119, -53, 41, -44};
      _b_f0727e[8] = new byte[]{55, 35, -29, -126, 28, -53};
   }

   private void _native_api_19() {
      switch ((8565 * 8566 & 1) != 0 ? -1892122989 : -1624362702) {
         case -1892122989:
            throw null;
         case -1624362702:
            _jvm_bridge_31();
            _jvm_bridge_32(this.loader);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_20() {
      switch ((3987 * 3988 & 1) != 0 ? 1380473517 : 111182013) {
         case 111182013:
            _jvm_bridge_33();
            _jvm_bridge_34(this.loader);
            return;
         case 1380473517:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_21() {
      switch ((2309 * 2310 & 1) != 0 ? -1440362702 : -2104565247) {
         case -2104565247:
            _jvm_bridge_35(this.loader);
            return;
         case -1440362702:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_22(Player var1, String var2, Menu var3, Map<String, String> var4) {
      if ((9777 * 9778 & 1) != 0) {
         throw null;
      } else {
         try {
            Menu var5 = _jvm_bridge_36(this.loader, var2, var1, var3);
            if (var5 == null) {
               _jvm_bridge_37(this.plugin)
                  .warning(
                     new String(new char[]{(char)(18689 ^ 19773), (char)('\ue5b2' ^ '\ue187'), (char)('趋' ^ '覶'), (char)(14763 ^ 15845), (char)(26542 ^ 26510)})
                        + var2
                        + new String(
                           new char[]{
                              (char)(25739 ^ 25771),
                              (char)('\ued39' ^ '\ue904'),
                              (char)('\udfec' ^ '\udbd9'),
                              (char)(27987 ^ 28019),
                              (char)(23210 ^ 24215),
                              (char)('\ue1b4' ^ '\ue584'),
                              (char)(30805 ^ 31852),
                              (char)(26829 ^ 27897),
                              (char)(29572 ^ 30641),
                              (char)(6052 ^ 5017),
                              (char)('뇡' ^ '뗟')
                           }
                        )
                  );
               _jvm_bridge_39(
                  _jvm_bridge_38(this.plugin),
                  var1,
                  new String(
                     new char[]{
                        (char)('즦' ^ '짃'),
                        (char)('萦' ^ '葔'),
                        (char)(19811 ^ 19729),
                        (char)('銂' ^ '鋭'),
                        (char)('\udd2f' ^ '\udd5d'),
                        (char)('麻' ^ '麕'),
                        (char)('\ue789' ^ '\ue7e4'),
                        (char)('앒' ^ '씷'),
                        (char)('躶' ^ '軘'),
                        (char)(32735 ^ 32682)
                     }
                  )
               );
               return;
            }

            Objects.requireNonNull(var5);
            var4.forEach(_jvm_bridge_40(var5));
            var5.open();
         } catch (Throwable var7) {
            _jvm_bridge_41(this.plugin)
               .log(
                  Level.SEVERE,
                  new String(
                        new char[]{
                           (char)('뢶' ^ '벋'),
                           (char)('꺼' ^ 'ꪉ'),
                           (char)('ꇟ' ^ 'ꇿ'),
                           (char)(25099 ^ 26184),
                           (char)('뻄' ^ '뫰'),
                           (char)('襠' ^ '赐'),
                           (char)('폠' ^ 'ퟛ'),
                           (char)('ꬾ' ^ '꼀'),
                           (char)('\ue500' ^ '\ue141'),
                           (char)(16495 ^ 17443),
                           (char)('靵' ^ '靕'),
                           (char)('鐙' ^ '逧'),
                           (char)(4722 ^ 5680),
                           (char)('젎' ^ '찴'),
                           (char)('\ue234' ^ '\ue674'),
                           (char)(10568 ^ 11523),
                           (char)(18735 ^ 19821),
                           (char)('\udde8' ^ '\ud9a4'),
                           (char)(11116 ^ 11084),
                           (char)(8558 ^ 9554),
                           (char)('饓' ^ '鵦'),
                           (char)(7169 ^ 6204),
                           (char)(23593 ^ 22631),
                           (char)('쒪' ^ '쒊')
                        }
                     )
                     + var2,
                  var7
               );
            _jvm_bridge_43(_jvm_bridge_42(this.plugin), var1, _str_aba15b(0, 917719399));
         }
      }
   }

   private void _native_api_23(Player var1, ShopMenu var2) {
      switch ((8610 * 8611 & 1) != 0 ? 335610724 : -1046805741) {
         case -1046805741:
            this.open.put(var1.getUniqueId(), var2);
            return;
         case 335610724:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_24(Player var1, ShopMenu var2) {
      switch ((147 * 148 & 1) != 0 ? -363815413 : -617910530) {
         case -617910530:
            this.open.remove(var1.getUniqueId(), var2);
            return;
         case -363815413:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_25(UUID var1) {
      switch ((1346 * 1347 & 1) != 0 ? 1120939799 : -965961318) {
         case -965961318:
            ShopMenu var2 = this.open.get(var1);

            Player var3 = switch (var2 == null ? -26078047 : -1585526044) {
               case -1585526044 -> _jvm_bridge_44(var2);
               case -26078047 -> {
                  yield null;
                  switch (-112953604) {
                     case -112953604:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            switch (var3 != null ? -198894817 : 1981786287) {
               case -198894817:
                  switch (var3.getOpenInventory().getTopInventory().equals(_jvm_bridge_45(var2)) ? -1449316406 : 1374249945) {
                     case -1449316406:
                        _jvm_bridge_46(var2);
                     case 1374249945:
                        break;
                     default:
                        throw null;
                  }
               case 1981786287:
                  return;
               default:
                  throw null;
            }
         case 1120939799:
            throw null;
         default:
            throw null;
      }
   }

   private static Menu _native_api_26(ChargesPlugin var0, MenuConfig var1, Player var2, Menu var3) {
      switch ((7659 * 7660 & 1) != 0 ? -641194386 : -2028596325) {
         case -2028596325:
            return new ConfirmMenu(var1, var2, var3, var0);
         case -641194386:
            throw null;
         default:
            throw null;
      }
   }

   private static Menu _native_api_27(ChargesPlugin var0, MenuConfig var1, Player var2, Menu var3) {
      switch ((2504 * 2505 & 1) != 0 ? -505937987 : 1487288727) {
         case -505937987:
            throw null;
         case 1487288727:
            return new ShopMenu(var1, var2, var3, var0);
         default:
            throw null;
      }
   }

   private static MenuSupplier _jvm_bridge_28(ChargesPlugin var0) {
      return (var1, var2, var3) -> _native_api_27(var0, var1, var2, var3);
   }

   private static MenuSupplier _jvm_bridge_29(ChargesPlugin var0) {
      return (var1, var2, var3) -> _native_api_26(var0, var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_30(Menu var0) {
      return var0::addArgument;
   }

   private static void _jvm_bridge_31() {
      SettingsMenus.refresh();
   }

   private static void _jvm_bridge_32(MenuLoader var0) {
      var0.enable();
   }

   private static void _jvm_bridge_33() {
      SettingsMenus.refresh();
   }

   private static void _jvm_bridge_34(MenuLoader var0) {
      var0.reload();
   }

   private static void _jvm_bridge_35(MenuLoader var0) {
      var0.disable();
   }

   private static Menu _jvm_bridge_36(MenuLoader var0, String var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static Logger _jvm_bridge_37(ChargesPlugin var0) {
      return var0.getLogger();
   }

   private static Texts _jvm_bridge_38(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_39(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static BiConsumer _jvm_bridge_40(Menu var0) {
      return _lambda_bridge_13(var0);
   }

   private static Logger _jvm_bridge_41(ChargesPlugin var0) {
      return var0.getLogger();
   }

   private static Texts _jvm_bridge_42(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_43(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static Player _jvm_bridge_44(ShopMenu var0) {
      return var0.viewer();
   }

   private static Inventory _jvm_bridge_45(ShopMenu var0) {
      return var0.getInventory();
   }

   private static void _jvm_bridge_46(ShopMenu var0) {
      var0.refresh();
   }
}
