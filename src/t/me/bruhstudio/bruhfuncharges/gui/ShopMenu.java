package t.me.bruhstudio.bruhfuncharges.gui;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.shop.Catalog;
import t.me.bruhstudio.bruhfuncharges.shop.Product;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

final class ShopMenu extends BaseMenu {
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
   private static String[] _c_429034;
   private static byte[][] _b_1f0dd1;

   ShopMenu(MenuConfig var1, Player var2, @Nullable Menu var3, ChargesPlugin var4) {
      super(var1, var2, var3, var4);
      var4.guis().track(var2, this);
   }

   @Nullable
   ItemStack stack(Product var1) {
      return this._native_api_11(var1);
   }

   @Nullable
   @Override
   protected BaseMenu.Rendered render(String var1, int var2) {
      return this._native_api_12(var1, var2);
   }

   @Override
   protected void action(String var1, String[] var2) {
      this._native_api_13(var1, var2);
   }

   public void onClose(InventoryCloseEvent var1) {
      this._native_api_14(var1);
   }

   private static void _sec_861066() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_a81e67(int var0, int var1) {
      String var2 = _c_429034[var0];
      switch (var2 != null ? -497778343 : -117867944) {
         case -497778343:
            return var2;
         case -117867944:
            byte[] var3 = _b_1f0dd1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               109, -73, 107, -32, 111, -104, 115, -90, 67, 7, 22, -100, 53, -39, 91, 100, 29, -111, -50, 4, -96, 17, -55, 47, -77, -51, 91, 114, 0, 9, 8, -9
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2049258092 : -212425054) {
                  case -2049258092:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2058240721) {
                        case 2058240721:
                           continue;
                        default:
                           throw null;
                     }
                  case -212425054:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_429034[var0] = var7;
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
      _b_1f0dd1[0] = new byte[]{54, -49, 33, -18, 119, -11, 50, -92, 87, 36, 81, -109, 52, -80};
      _b_1f0dd1[1] = new byte[]{-34, 84, 3, 124, -60, 127, 79, 58, -16, -15, 111, 14, -102, 50, 51, -24, -32, 117, -77, -104, 17, -26, -89, -65};
      _b_1f0dd1[2] = new byte[]{9, 82, 91, -62, 72, 111, 85, -122, 122};
      _b_1f0dd1[3] = new byte[]{-71, 64, -124, 52, -12, 98, -97};
      _b_1f0dd1[4] = new byte[]{-4, 70, -7, -110, -22};
      _b_1f0dd1[5] = new byte[]{32, -17, 37, -12, 34, -63};
   }

   private ItemStack _native_api_11(Product var1) {
      switch ((4461 * 4462 & 1) != 0 ? 538502567 : -1626592088) {
         case -1626592088:
            return _jvm_bridge_16(this).getItem(_jvm_bridge_17(var1));
         case 538502567:
            throw null;
         default:
            throw null;
      }
   }

   private BaseMenu.Rendered _native_api_12(String var1, int var2) {
      switch ((389 * 390 & 1) != 0 ? -1516552422 : 2016369204) {
         case -1516552422:
            throw null;
         case 2016369204:
            Product var3 = _jvm_bridge_19(_jvm_bridge_18(this.plugin), var1);

            return switch (var3 == null ? -1994119189 : -251791356) {
               case -1994119189 -> {
                  yield null;
                  switch (191786590) {
                     case 191786590:
                     default:
                        throw null;
                  }
               }
               case -251791356 -> _jvm_bridge_21(_jvm_bridge_20(this.plugin, this.viewer, var3));
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_13(String var1, String[] var2) {
      switch ((7903 * 7904 & 1) != 0 ? 1795440328 : -316914898) {
         case -316914898:
            switch (var1.equals(
                  new String(
                     new char[]{
                        (char)('뫹' ^ '몚'),
                        (char)(25897 ^ 25926),
                        (char)('ꛇ' ^ 'ꚩ'),
                        (char)(18947 ^ 19045),
                        (char)(31079 ^ 30990),
                        (char)('\ue00e' ^ '\ue07c'),
                        (char)(18272 ^ 18189)
                     }
                  )
               )
               ? -197965463
               : 112990202) {
               case -197965463:
                  switch (var2.length > 0 ? -86089311 : 2100995924) {
                     case -86089311:
                        switch (_jvm_bridge_23(_jvm_bridge_22(this.plugin), var2[(51125723 ^ -51125723) + ((51125723 & -51125723) << 1)]) != null
                           ? 286088972
                           : -559855754) {
                           case -559855754:
                              break;
                           case 286088972:
                              _jvm_bridge_27(
                                 _jvm_bridge_24(this.plugin),
                                 this.viewer,
                                 _jvm_bridge_26(
                                    _jvm_bridge_25(this.plugin),
                                    new String(
                                       new char[]{
                                          (char)('ꣁ' ^ 'ꢂ'),
                                          (char)('엔' ^ '얻'),
                                          (char)(27900 ^ 27794),
                                          (char)('\ue97d' ^ '\ue91b'),
                                          (char)('\ue607' ^ '\ue66e'),
                                          (char)('ꠡ' ^ 'ꡓ'),
                                          (char)(9692 ^ 9649)
                                       }
                                    )
                                 ),
                                 this,
                                 Map.of(
                                    new String(
                                       new char[]{
                                          (char)(22948 ^ 22996),
                                          (char)('쑦' ^ '쐔'),
                                          (char)('\uedad' ^ '\uedc2'),
                                          (char)('镍' ^ '锩'),
                                          (char)(15865 ^ 15756),
                                          (char)(18832 ^ 18931),
                                          (char)(18567 ^ 18675)
                                       }
                                    ),
                                    var2[-214112245 + 214112245]
                                 )
                              );
                              break;
                           default:
                              throw null;
                        }
                     case 2100995924:
                        break;
                     default:
                        throw null;
                  }
               case 112990202:
                  return;
               default:
                  throw null;
            }
         case 1795440328:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14(InventoryCloseEvent var1) {
      switch ((2455 * 2456 & 1) != 0 ? 1346201468 : 1568152044) {
         case 1346201468:
            throw null;
         case 1568152044:
            _jvm_bridge_29(_jvm_bridge_28(this.plugin), this.viewer, this);
            super.onClose(var1);
            return;
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_429034 = new String[6];
      _b_1f0dd1 = new byte[6][];
      _str_chunk_0();
      _sec_861066();
   }

   private static Inventory _jvm_bridge_16(ShopMenu var0) {
      return var0.getInventory();
   }

   private static int _jvm_bridge_17(Product var0) {
      return var0.slot();
   }

   private static Catalog _jvm_bridge_18(ChargesPlugin var0) {
      return var0.catalog();
   }

   private static Product _jvm_bridge_19(Catalog var0, String var1) {
      return var0.get(var1);
   }

   private static MenuResolver _jvm_bridge_20(ChargesPlugin var0, Player var1, Product var2) {
      return ProductResolver.of(var0, var1, var2);
   }

   private static BaseMenu.Rendered _jvm_bridge_21(MenuResolver var0) {
      return BaseMenu.Rendered.of(var0);
   }

   private static Catalog _jvm_bridge_22(ChargesPlugin var0) {
      return var0.catalog();
   }

   private static Product _jvm_bridge_23(Catalog var0, String var1) {
      return var0.get(var1);
   }

   private static Guis _jvm_bridge_24(ChargesPlugin var0) {
      return var0.guis();
   }

   private static Settings _jvm_bridge_25(ChargesPlugin var0) {
      return var0.settings();
   }

   private static String _jvm_bridge_26(Settings var0, String var1) {
      return var0.menu(var1);
   }

   private static void _jvm_bridge_27(Guis var0, Player var1, String var2, Menu var3, Map var4) {
      var0.open(var1, var2, var3, var4);
   }

   private static Guis _jvm_bridge_28(ChargesPlugin var0) {
      return var0.guis();
   }

   private static void _jvm_bridge_29(Guis var0, Player var1, ShopMenu var2) {
      var0.untrack(var1, var2);
   }
}
