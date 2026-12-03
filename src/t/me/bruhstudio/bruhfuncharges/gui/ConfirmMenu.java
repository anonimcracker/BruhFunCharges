package t.me.bruhstudio.bruhfuncharges.gui;

import com.destroystokyo.paper.profile.ProfileProperty;
import dev.by1337.item.ItemModel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.shop.Catalog;
import t.me.bruhstudio.bruhfuncharges.shop.Product;
import t.me.bruhstudio.bruhfuncharges.shop.ShopService;
import t.me.bruhstudio.bruhfuncharges.text.Texts;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

final class ConfirmMenu extends BaseMenu {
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
   private static String[] _c_74dd7a;
   private static byte[][] _b_bba6dc;

   ConfirmMenu(MenuConfig var1, Player var2, @Nullable Menu var3, ChargesPlugin var4) {
      super(var1, var2, var3, var4);
   }

   @Nullable
   private Product product() {
      return this._native_api_15();
   }

   @Nullable
   @Override
   protected BaseMenu.Rendered render(String var1, int var2) {
      return this._native_api_16(var1, var2);
   }

   private static MenuResolver describe(ItemStack var0) {
      return _native_api_17(var0);
   }

   @Override
   protected void action(String var1, String[] var2) {
      this._native_api_18(var1, var2);
   }

   private static Consumer _lambda_bridge_7() {
      return _jvm_bridge_21();
   }

   private static Consumer _lambda_bridge_8(ArrayList var0, MiniMessage var1) {
      switch ((4053 * 4054 & 1) != 0 ? -167987591 : -1691377874) {
         case -1691377874:
            return _jvm_bridge_22(var0, var1);
         case -167987591:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_2be482() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_dc0f39(int var0, int var1) {
      String var2 = _c_74dd7a[var0];
      switch (var2 != null ? -2039159131 : -420122625) {
         case -2039159131:
            return var2;
         case -420122625:
            byte[] var3 = _b_bba6dc[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               15, -49, 60, 39, -54, -47, 122, 83, -112, -33, -11, -72, -16, 66, 43, 78, -36, 84, -19, -109, 20, -5, 6, -4, 9, 52, -63, 54, -79, -86, -101, -40
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -404200109 : -1965570181) {
                  case -1965570181:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_74dd7a[var0] = var7;
                     return var7;
                  case -404200109:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1945051597) {
                        case -1945051597:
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
      _b_bba6dc[0] = new byte[]{91, 117, 79, -38, -98, 65, 9, -84, -60, 72, -122, 72, -92, -35, 88, -74};
      _b_bba6dc[1] = new byte[]{90, 46, 122, 74, -98, 43};
      _b_bba6dc[2] = new byte[]{-109};
      _b_bba6dc[3] = new byte[]{-62, 119, 85};
      _b_bba6dc[4] = new byte[]{125, -128, 44, 98};
      _b_bba6dc[5] = new byte[]{87, 87, -20, 24, -47, 92, -95, 96, -121, 28, 40, -122, -14, -53};
      _b_bba6dc[6] = new byte[]{-61, -24, -90, -74, 30, -14, -76, -62, 92, -19, 126, 39, 32, 109, -79, -49, 94, 116, 98, 2, -38, -56, -102, 97};
      _b_bba6dc[7] = new byte[]{-100, -91, 105, 76, 26, -87, 57, 58, 94};
      _b_bba6dc[8] = new byte[]{-50, -4, 65, -2, 68, -17, 4};
      _b_bba6dc[9] = new byte[]{-71, -5, 13, -124, 104};
      _b_bba6dc[10] = new byte[]{-47, -45, -64, 44, 20, -52};
   }

   private Product _native_api_15() {
      switch ((6100 * 6101 & 1) != 0 ? 893583955 : 207647786) {
         case 207647786:
            String var1 = _jvm_bridge_24(
               this,
               new String(
                  new char[]{
                     (char)('\ud8da' ^ '\ud8aa'),
                     (char)('ꬱ' ^ 'ꭃ'),
                     (char)('胥' ^ '肊'),
                     (char)(17590 ^ 17618),
                     (char)(27617 ^ 27540),
                     (char)(32189 ^ 32222),
                     (char)('테' ^ '털')
                  }
               )
            );

            return switch (var1 == null ? -1751376825 : 210901258) {
               case -1751376825 -> {
                  yield null;
                  switch (917151075) {
                     case 917151075:
                     default:
                        throw null;
                  }
               }
               case 210901258 -> _jvm_bridge_26(_jvm_bridge_25(this.plugin), var1);
               default -> throw null;
            };
         case 893583955:
            throw null;
         default:
            throw null;
      }
   }

   private BaseMenu.Rendered _native_api_16(String var1, int var2) {
      switch ((8380 * 8381 & 1) != 0 ? -1929560558 : -1360927107) {
         case -1929560558:
            throw null;
         case -1360927107:
            switch (!var1.equals(new String(new char[]{(char)(5026 ^ 5067), (char)('냭' ^ '낎'), (char)('쌑' ^ '썾'), (char)(7271 ^ 7177)}))
               ? -103723448
               : 65012242) {
               case -103723448:
                  return null;
               case 65012242:
                  Product var3 = _jvm_bridge_27(this);

                  ItemStack var4 = switch (var3 != null ? -629493160 : -1746799102) {
                     case -629493160 -> {
                        Menu var6 = _jvm_bridge_28(this);
                        switch (var6 instanceof ShopMenu ? -420939548 : 604006597) {
                           case -420939548:
                              ShopMenu var5 = (ShopMenu)var6;
                              yield _jvm_bridge_29(var5, var3);
                              switch (-278583917) {
                                 case -278583917:
                                 default:
                                    throw null;
                              }
                           case 604006597:
                              break;
                           default:
                              throw null;
                        }
                     }
                     case -1746799102 -> null;
                     default -> throw null;
                  };
                  switch (var4 != null ? 270234801 : 2045818701) {
                     case 270234801:
                        switch (!var4.getType().isAir() ? -376188187 : -1773334699) {
                           case -1773334699:
                              break;
                           case -376188187:
                              MenuResolver var7 = _jvm_bridge_30(var4);
                              ItemStack var8 = var4.clone();
                              var8.editMeta(_jvm_bridge_31());
                              return new BaseMenu.Rendered(_jvm_bridge_33(_jvm_bridge_32(this.plugin, this.viewer, var3), var7), _jvm_bridge_34(var8));
                           default:
                              throw null;
                        }
                     case 2045818701:
                        return _jvm_bridge_35();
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

   private static MenuResolver _native_api_17(ItemStack var0) {
      switch ((881 * 882 & 1) != 0 ? 110309515 : -349111890) {
         case -349111890:
            MiniMessage var1;
            ItemMeta var2;
            String var3;
            var1 = _jvm_bridge_36();
            var2 = var0.getItemMeta();
            var3 = var0.getType().name().toLowerCase(Locale.ROOT);
            label108:
            switch (var2 instanceof SkullMeta ? 795839090 : -1050042388) {
               case -1050042388:
                  break;
               case 795839090:
                  SkullMeta var4 = (SkullMeta)var2;
                  switch (var4.getPlayerProfile() != null ? -511786522 : -1404806338) {
                     case -1404806338:
                        break label108;
                     case -511786522:
                        Iterator var5 = var4.getPlayerProfile().getProperties().iterator();

                        while (true) {
                           switch (var5.hasNext() ? 529213224 : -768567794) {
                              case -768567794:
                                 break label108;
                              case 529213224:
                                 ProfileProperty var6 = (ProfileProperty)var5.next();
                                 switch (_jvm_bridge_37(var6)
                                       .equals(
                                          new String(
                                             new char[]{
                                                (char)(26450 ^ 26406),
                                                (char)('ꓒ' ^ '꒷'),
                                                (char)(7452 ^ 7524),
                                                (char)(15200 ^ 15124),
                                                (char)('\ue156' ^ '\ue123'),
                                                (char)(28244 ^ 28198),
                                                (char)('\ue5ef' ^ '\ue58a'),
                                                (char)(7689 ^ 7802)
                                             }
                                          )
                                       )
                                    ? 67930035
                                    : -1639124167) {
                                    case 67930035:
                                       String var7 = _jvm_bridge_38(var6);
                                       var3 = new String(
                                             new char[]{
                                                (char)('茉' ^ '荫'),
                                                (char)(20060 ^ 20029),
                                                (char)('鸙' ^ '鹪'),
                                                (char)('ꌐ' ^ 'ꍵ'),
                                                (char)('鵖' ^ '鴾'),
                                                (char)(27199 ^ 27226),
                                                (char)('\ud9ff' ^ '\ud99e'),
                                                (char)('텲' ^ '턖'),
                                                (char)(17885 ^ 17904)
                                             }
                                          )
                                          + var7;
                                    case -1639124167:
                                       switch (1864351739) {
                                          case 1864351739:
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
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            ArrayList var8 = new ArrayList();
            switch (var2 != null ? -487945282 : -1694376667) {
               case -487945282:
                  switch (var2.lore() != null ? -379829092 : 1784709667) {
                     case -379829092:
                        var2.lore().forEach(_jvm_bridge_39(var8, var1));
                     case 1784709667:
                        break;
                     default:
                        throw null;
                  }
               case -1694376667:
                  String var9 = switch (var2 != null ? 878160903 : 693356133) {
                     case 878160903 -> {
                        switch (var2.displayName() != null ? -1643590040 : 1897185401) {
                           case -1643590040:
                              yield (String)var1.serialize(var2.displayName());
                              switch (-1288335140) {
                                 case -1288335140:
                                 default:
                                    throw null;
                              }
                           case 1897185401:
                              break;
                           default:
                              throw null;
                        }
                     }
                     case 693356133 -> "";
                     default -> throw null;
                  };
                  return _jvm_bridge_42(
                     _jvm_bridge_41(
                        _jvm_bridge_40(
                           new MenuResolver(),
                           new String(
                              new char[]{
                                 (char)('訯' ^ '踳'),
                                 (char)('\uda57' ^ '\ude67'),
                                 (char)('쌀' ^ '읂'),
                                 (char)('鷻' ^ '駎'),
                                 (char)(14191 ^ 13103),
                                 (char)(24637 ^ 25605),
                                 (char)('螇' ^ '获'),
                                 (char)('蕁' ^ '腺')
                              }
                           ),
                           var3
                        ),
                        _str_dc0f39(0, 1302538116),
                        var9
                     ),
                     _str_dc0f39(1, -745112955),
                     String.join(_str_dc0f39(2, 1909262486), var8)
                  );
               default:
                  throw null;
            }
         case 110309515:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_18(String var1, String[] var2) {
      switch ((4646 * 4647 & 1) != 0 ? 514896396 : -100895786) {
         case -100895786:
            switch (var1.equals(new String(new char[]{(char)('萼' ^ '葞'), (char)(5611 ^ 5534), (char)('蔅' ^ '蕼')})) ? -647202989 : -1299238107) {
               case -647202989:
                  Product var3 = _jvm_bridge_43(this);
                  switch (var3 != null ? -1446609867 : -810587018) {
                     case -1446609867:
                        ShopService.Result var4 = _jvm_bridge_45(_jvm_bridge_44(this.plugin), this.viewer, var3);

                        String var5 = _jvm_bridge_47(
                           _jvm_bridge_46(this.plugin),
                           switch (var4 == ShopService.Result.OK ? 993335057 : 1675423318) {
                              case 993335057 -> {
                                 yield new String(
                                    new char[]{
                                       (char)(16539 ^ 16584),
                                       (char)(24912 ^ 24869),
                                       (char)(23764 ^ 23735),
                                       (char)('馨' ^ '駋'),
                                       (char)(26424 ^ 26461),
                                       (char)('薏' ^ '藼'),
                                       (char)('꿠' ^ '꾓')
                                    }
                                 );
                                 switch (942366175) {
                                    case 942366175:
                                    default:
                                       throw null;
                                 }
                              }
                              case 1675423318 -> new String(
                              new char[]{(char)('貮' ^ '賫'), (char)(26680 ^ 26698), (char)(24331 ^ 24441), (char)(8221 ^ 8306), (char)('슧' ^ '싕')}
                           );
                              default -> throw null;
                           }
                        );
                        Texts var7 = _jvm_bridge_48(this.plugin);
                        Player var8 = this.viewer;
                        String var6 = _jvm_bridge_49(var4).toLowerCase(Locale.ROOT);
                        _jvm_bridge_53(
                           var7,
                           var8,
                           new String(new char[]{(char)(9053 ^ 9023), (char)('쮒' ^ '쯧'), (char)('춃' ^ '췺'), (char)(13693 ^ 13651)}) + var6,
                           Map.of(
                              new String(
                                 new char[]{(char)('ꔺ' ^ 'ꕝ'), (char)('편' ^ '폗'), (char)(12329 ^ 12358), (char)(32230 ^ 32130), (char)('\ue614' ^ '\ue667')}
                              ),
                              _jvm_bridge_50(var3),
                              _str_dc0f39(3, -1761292866),
                              _jvm_bridge_52(_jvm_bridge_51(var3))
                           )
                        );
                        _jvm_bridge_54(this.viewer, var5);
                        _jvm_bridge_58(
                           _jvm_bridge_55(this.plugin), this.viewer, _jvm_bridge_57(_jvm_bridge_56(this.plugin), _str_dc0f39(4, 897525537)), null, Map.of()
                        );
                     case -810587018:
                        break;
                     default:
                        throw null;
                  }
               case -1299238107:
                  return;
               default:
                  throw null;
            }
         case 514896396:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_19(ArrayList var0, MiniMessage var1, Component var2) {
      switch ((3295 * 3296 & 1) != 0 ? -438032829 : 101689728) {
         case -438032829:
            throw null;
         case 101689728:
            var0.add(var1.serialize(var2));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_20(ItemMeta var0) {
      switch ((3120 * 3121 & 1) != 0 ? -1430105043 : -803821216) {
         case -1430105043:
            throw null;
         case -803821216:
            var0.displayName(null);
            var0.lore(null);
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_21() {
      return var0 -> _native_api_20(var0);
   }

   private static Consumer _jvm_bridge_22(ArrayList var0, MiniMessage var1) {
      return var2 -> _native_api_19(var0, var1, var2);
   }

   private static void _native_clinit_23() {
      _c_74dd7a = new String[11];
      _b_bba6dc = new byte[11][];
      _str_chunk_0();
      _sec_2be482();
   }

   private static String _jvm_bridge_24(ConfirmMenu var0, String var1) {
      return var0.arg(var1);
   }

   private static Catalog _jvm_bridge_25(ChargesPlugin var0) {
      return var0.catalog();
   }

   private static Product _jvm_bridge_26(Catalog var0, String var1) {
      return var0.get(var1);
   }

   private static Product _jvm_bridge_27(ConfirmMenu var0) {
      return var0.product();
   }

   private static Menu _jvm_bridge_28(ConfirmMenu var0) {
      return var0.previousMenu();
   }

   private static ItemStack _jvm_bridge_29(ShopMenu var0, Product var1) {
      return var0.stack(var1);
   }

   private static MenuResolver _jvm_bridge_30(ItemStack var0) {
      return describe(var0);
   }

   private static Consumer _jvm_bridge_31() {
      return _lambda_bridge_7();
   }

   private static MenuResolver _jvm_bridge_32(ChargesPlugin var0, Player var1, Product var2) {
      return ProductResolver.of(var0, var1, var2);
   }

   private static MenuResolver _jvm_bridge_33(MenuResolver var0, MenuResolver var1) {
      return var0.merge(var1);
   }

   private static ItemModel _jvm_bridge_34(ItemStack var0) {
      return ItemModel.fromItemStack(var0);
   }

   private static BaseMenu.Rendered _jvm_bridge_35() {
      return BaseMenu.Rendered.hidden();
   }

   private static MiniMessage _jvm_bridge_36() {
      return MiniMessage.miniMessage();
   }

   private static String _jvm_bridge_37(ProfileProperty var0) {
      return var0.getName();
   }

   private static String _jvm_bridge_38(ProfileProperty var0) {
      return var0.getValue();
   }

   private static Consumer _jvm_bridge_39(ArrayList var0, MiniMessage var1) {
      return _lambda_bridge_8(var0, var1);
   }

   private static MenuResolver _jvm_bridge_40(MenuResolver var0, String var1, String var2) {
      return var0.put(var1, var2);
   }

   private static MenuResolver _jvm_bridge_41(MenuResolver var0, String var1, String var2) {
      return var0.put(var1, var2);
   }

   private static MenuResolver _jvm_bridge_42(MenuResolver var0, String var1, String var2) {
      return var0.put(var1, var2);
   }

   private static Product _jvm_bridge_43(ConfirmMenu var0) {
      return var0.product();
   }

   private static ShopService _jvm_bridge_44(ChargesPlugin var0) {
      return var0.shop();
   }

   private static ShopService.Result _jvm_bridge_45(ShopService var0, Player var1, Product var2) {
      return var0.buy(var1, var2);
   }

   private static Settings _jvm_bridge_46(ChargesPlugin var0) {
      return var0.settings();
   }

   private static String _jvm_bridge_47(Settings var0, String var1) {
      return var0.sound(var1);
   }

   private static Texts _jvm_bridge_48(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_49(ShopService.Result var0) {
      return var0.name();
   }

   private static String _jvm_bridge_50(Product var0) {
      return var0.title();
   }

   private static long _jvm_bridge_51(Product var0) {
      return var0.price();
   }

   private static String _jvm_bridge_52(long var0) {
      return Texts.number(var0);
   }

   private static void _jvm_bridge_53(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_54(Player var0, String var1) {
      Texts.play(var0, var1);
   }

   private static Guis _jvm_bridge_55(ChargesPlugin var0) {
      return var0.guis();
   }

   private static Settings _jvm_bridge_56(ChargesPlugin var0) {
      return var0.settings();
   }

   private static String _jvm_bridge_57(Settings var0, String var1) {
      return var0.menu(var1);
   }

   private static void _jvm_bridge_58(Guis var0, Player var1, String var2, Menu var3, Map var4) {
      var0.open(var1, var2, var3, var4);
   }
}
