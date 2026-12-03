package t.me.bruhstudio.bruhfuncharges.gui;

import dev.by1337.item.ItemModel;
import dev.by1337.plc.PlaceholderResolver;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Supplier;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;
import t.me.bruhstudio.bruhfuncharges.shop.ShopService;
import t.me.bruhstudio.bruhfuncharges.shop.ShopView;
import t.me.bruhstudio.bruhfuncharges.text.Texts;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.menu.AbstractMenu;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuildReason;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotFactory;

abstract class BaseMenu extends AbstractMenu {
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
   protected final ChargesPlugin plugin;
   private static String[] _c_19b85c;
   private static byte[][] _b_6d1e83;

   protected BaseMenu(MenuConfig var1, Player var2, @Nullable Menu var3, ChargesPlugin var4) {
      super(var1, var2, var3);
      this.plugin = var4;
      this.addPlaceholderResolver(new LiveResolver(_lambda_bridge_18(this)));
   }

   @Nullable
   public SlotContent buildSlotContent(String var1, SlotFactory var2, SlotBuildReason var3) {
      return this._native_api_30(var1, var2, var3);
   }

   @Nullable
   public SlotContent buildSlotContent(String var1, SlotFactory var2, SlotBuildReason var3, int var4) {
      return this._native_api_31(var1, var2, var3, var4);
   }

   @Nullable
   private SlotContent content(String var1, SlotFactory var2, int var3, SlotBuildReason var4) {
      return this._native_api_32(var1, var2, var3, var4);
   }

   @Nullable
   protected BaseMenu.Rendered render(String var1, int var2) {
      return this._native_api_33(var1, var2);
   }

   protected void generate() {
      this._native_api_34();
   }

   public void executeCommand(ExecuteContext var1, String var2) {
      this._native_api_35(var1, var2);
   }

   protected void action(String var1, String[] var2) {
      this._native_api_36(var1, var2);
   }

   protected MenuResolver common() {
      return this._native_api_37();
   }

   @Nullable
   protected String arg(String var1) {
      return this._native_api_38(var1);
   }

   private static Supplier _lambda_bridge_18(BaseMenu var0) {
      return _jvm_bridge_47(var0);
   }

   private static Supplier _lambda_bridge_19(BaseMenu var0, String var1, int var2) {
      switch ((8139 * 8140 & 1) != 0 ? -1718340718 : 1861592711) {
         case -1718340718:
            throw null;
         case 1861592711:
            return _jvm_bridge_48(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_20(BaseMenu var0) {
      return _jvm_bridge_49(var0);
   }

   private static Supplier _lambda_bridge_21(BaseMenu var0, ShopView var1) {
      switch ((9188 * 9189 & 1) != 0 ? 824667488 : 1284094994) {
         case 824667488:
            throw null;
         case 1284094994:
            return _jvm_bridge_50(var0, var1);
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_22(BaseMenu var0, ShopView var1) {
      switch ((4721 * 4722 & 1) != 0 ? 1780164678 : -204956510) {
         case -204956510:
            return _jvm_bridge_51(var0, var1);
         case 1780164678:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_23(BaseMenu var0) {
      return _jvm_bridge_52(var0);
   }

   private static Supplier _lambda_bridge_24(BaseMenu var0) {
      return _jvm_bridge_53(var0);
   }

   private static Supplier _lambda_bridge_25(BaseMenu var0, String var1, String var2) {
      switch ((6306 * 6307 & 1) != 0 ? 1352286941 : 1164346829) {
         case 1164346829:
            return _jvm_bridge_54(var0, var1, var2);
         case 1352286941:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_3b69a7() {
   }

   static {
      _native_clinit_55();
   }

   private static String _str_85d20b(int var0, int var1) {
      String var2 = _c_19b85c[var0];
      switch (var2 != null ? 1180421628 : 1760445896) {
         case 1180421628:
            return var2;
         case 1760445896:
            byte[] var3 = _b_6d1e83[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               55,
               14,
               -86,
               -60,
               -51,
               91,
               84,
               -90,
               106,
               86,
               -101,
               110,
               93,
               -19,
               -113,
               87,
               94,
               38,
               -16,
               -95,
               48,
               -69,
               79,
               5,
               -117,
               -49,
               -110,
               31,
               88,
               -104,
               -6,
               -5
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -823079305 : 430734134) {
                  case -823079305:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2042919491) {
                        case 2042919491:
                           continue;
                        default:
                           throw null;
                     }
                  case 430734134:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_19b85c[var0] = var7;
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
      _b_6d1e83[0] = new byte[]{
         -105,
         125,
         11,
         11,
         109,
         15,
         -11,
         105,
         -53,
         60,
         58,
         -127,
         -4,
         -124,
         46,
         -97,
         -2,
         112,
         81,
         109,
         -111,
         -33,
         -18,
         -59,
         43,
         -103,
         51,
         -38,
         -8,
         -64,
         91,
         49,
         -105,
         88
      };
      _b_6d1e83[1] = new byte[]{38, -8, 60, -107, -36, -118, -62, -9, 122, -71, 13, 21, 77, 1, 25, 11, 79, -8, 102, -10};
      _b_6d1e83[2] = new byte[]{83, -18, 90, 55, -87, -100, -92, 85, 15, -81, -28};
      _b_6d1e83[3] = new byte[]{-2, -34, -94, -36, 5, -107, 92, -79, -93, -86, 28};
      _b_6d1e83[4] = new byte[]{109, 65, 96, -82, -44, 1, -107, -64, 127, 66, 92, 5, 93, -77};
      _b_6d1e83[5] = new byte[]{46, -52, -70, -51, -52, -99, 16, -81, 115, -127, -102, 105, 88, 39, -97, 78, 9, -29, -11, -88, 43, 109, 89, 0};
      _b_6d1e83[6] = new byte[]{94, 26, -26, 115, -25, 93, 14, 19, 94};
      _b_6d1e83[7] = new byte[]{86, -9, 59, -123, -29, -81, -58};
      _b_6d1e83[8] = new byte[]{45, 65, 2, 35, -61};
      _b_6d1e83[9] = new byte[]{33, -71, 92, 84, -37, -19};
   }

   private SlotContent _native_api_30(String var1, SlotFactory var2, SlotBuildReason var3) {
      switch ((599 * 600 & 1) != 0 ? -66509690 : 234200282) {
         case -66509690:
            throw null;
         case 234200282:
            return _jvm_bridge_56(this, var1, var2, (200577119 ^ -200577120) + ((200577119 & -200577120) << 1), var3);
         default:
            throw null;
      }
   }

   private SlotContent _native_api_31(String var1, SlotFactory var2, SlotBuildReason var3, int var4) {
      switch ((5869 * 5870 & 1) != 0 ? 1624168957 : 1946294820) {
         case 1624168957:
            throw null;
         case 1946294820:
            return _jvm_bridge_57(this, var1, var2, var4, var3);
         default:
            throw null;
      }
   }

   private SlotContent _native_api_32(String var1, SlotFactory var2, int var3, SlotBuildReason var4) {
      switch ((7896 * 7897 & 1) != 0 ? 862762582 : 1062731784) {
         case 862762582:
            throw null;
         case 1062731784:
            BaseMenu.Rendered var5 = _jvm_bridge_58(this, var1, var3);
            switch (var5 == null ? -155798173 : 110005284) {
               case -155798173:
                  return super.buildSlotContent(var1, var2, var4);
               case 110005284:
                  final MenuResolver resolved = _jvm_bridge_59(var5);
                  if (resolved == null) {
                     return null;
                  }
                  return _jvm_bridge_62(var2, _jvm_bridge_60(var5), new LiveResolver(() -> resolved));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private BaseMenu.Rendered _native_api_33(String var1, int var2) {
      switch ((8020 * 8021 & 1) != 0 ? -330517075 : -914878929) {
         case -914878929:
            return null;
         case -330517075:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_34() {
   }

   private void _native_api_35(ExecuteContext var1, String var2) {
      switch ((997 * 998 & 1) != 0 ? -831760671 : 132072381) {
         case -831760671:
            throw null;
         case 132072381:
            switch (var2 != null ? 1008017624 : 252217878) {
               case 1008017624:
                  switch (var2.trim()
                        .toUpperCase()
                        .startsWith(
                           new String(
                              new char[]{
                                 (char)('ꪔ' ^ '\uaacf'),
                                 (char)(32582 ^ 32534),
                                 (char)(22494 ^ 22418),
                                 (char)(24145 ^ 24068),
                                 (char)('飑' ^ '颖'),
                                 (char)('\uee9c' ^ '\ueed5'),
                                 (char)(24005 ^ 23947),
                                 (char)(5641 ^ 5716)
                              }
                           )
                        )
                     ? 1866435662
                     : 1687333746) {
                     case 1687333746:
                        break;
                     case 1866435662:
                        String[] var3 = var2.trim()
                           .substring(
                              new String(
                                    new char[]{
                                       (char)(25964 ^ 25911),
                                       (char)(25995 ^ 26075),
                                       (char)(16803 ^ 16879),
                                       (char)(6509 ^ 6456),
                                       (char)(12977 ^ 13046),
                                       (char)(12622 ^ 12551),
                                       (char)('ꗎ' ^ 'ꖀ'),
                                       (char)('슪' ^ '싷')
                                    }
                                 )
                                 .length()
                           )
                           .trim()
                           .split(new String(new char[]{(char)('꩔' ^ 'ꨈ'), (char)('첲' ^ '쳁'), (char)(30776 ^ 30739)}));
                        switch (!var3[-181410936 + 181410936].isEmpty() ? -1845406482 : -683811884) {
                           case -1845406482:
                              _jvm_bridge_63(
                                 this, var3[-642824420 ^ -642824420].toLowerCase(Locale.ROOT), Arrays.copyOfRange(var3, -264971108 + 264971109, var3.length)
                              );
                           case -683811884:
                              switch (-1045129502) {
                                 case -1045129502:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 252217878:
                  super.executeCommand(var1, var2);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_36(String var1, String[] var2) {
   }

   private MenuResolver _native_api_37() {
      switch ((1702 * 1703 & 1) != 0 ? -560452162 : -964123420) {
         case -964123420:
            Settings var1 = _jvm_bridge_64(this.plugin);
            ShopView var2 = _jvm_bridge_65(this.plugin);
            MenuResolver var3 = _jvm_bridge_75(
               _jvm_bridge_73(
                  _jvm_bridge_71(
                     _jvm_bridge_69(
                        _jvm_bridge_67(
                           new MenuResolver(),
                           new String(
                              new char[]{
                                 (char)(11596 ^ 10589),
                                 (char)(12650 ^ 13658),
                                 (char)('ꕹ' ^ 'ꅂ'),
                                 (char)(16424 ^ 17432),
                                 (char)(26699 ^ 27766),
                                 (char)(8271 ^ 9230)
                              }
                           ),
                           _jvm_bridge_66(this)
                        ),
                        new String(
                           new char[]{
                              (char)('삟' ^ '쒎'),
                              (char)('괱' ^ 'ꤊ'),
                              (char)(26239 ^ 25153),
                              (char)('ꅊ' ^ 'ꕰ'),
                              (char)(11992 ^ 11001),
                              (char)('芀' ^ '蚳'),
                              (char)(27683 ^ 26653),
                              (char)('薱' ^ '臱'),
                              (char)('Ꞩ' ^ 'ꎘ'),
                              (char)(19397 ^ 20472),
                              (char)('\ue53c' ^ '\ue104'),
                              (char)('蠇' ^ '豈')
                           }
                        ),
                        _jvm_bridge_68(this, var2)
                     ),
                     new String(
                        new char[]{
                           (char)('뤊' ^ '봛'),
                           (char)('쇀' ^ '엻'),
                           (char)(10067 ^ 9069),
                           (char)('ꔓ' ^ 'ꄩ'),
                           (char)(22586 ^ 23586),
                           (char)(6672 ^ 7761),
                           (char)('녾' ^ '딼'),
                           (char)('赡' ^ '襟'),
                           (char)('\udb0e' ^ '\udf4e'),
                           (char)(14578 ^ 15562),
                           (char)('뇅' ^ '떊')
                        }
                     ),
                     _jvm_bridge_70(this, var2)
                  ),
                  _str_85d20b(0, 2003953776),
                  _jvm_bridge_72(this)
               ),
               _str_85d20b(1, -381260351),
               _jvm_bridge_74(this)
            );
            String var4 = _jvm_bridge_77(_jvm_bridge_76(this.plugin), this.viewer);
            Iterator var5 = _jvm_bridge_78(var1).entrySet().iterator();

            while (true) {
               switch (var5.hasNext() ? -978977158 : -800513086) {
                  case -978977158:
                     Entry var6 = (Entry)var5.next();
                     String var7 = (String)var6.getKey();
                     _jvm_bridge_79(var3, _str_85d20b(2, 1260420020) + var7, String.valueOf(var6.getValue()));
                     _jvm_bridge_81(var3, _str_85d20b(3, -1378333671) + var7, _jvm_bridge_80(this, var7, var4));
                     switch (-1942542490) {
                        case -1942542490:
                           continue;
                        default:
                           throw null;
                     }
                  case -800513086:
                     return var3;
                  default:
                     throw null;
               }
            }
         case -560452162:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_38(String var1) {
      switch ((651 * 652 & 1) != 0 ? 1629686602 : 1958246676) {
         case 1629686602:
            throw null;
         case 1958246676:
            String var2 = switch (this.args == null ? 1335392279 : -1266777389) {
               case -1266777389 -> (String)this.args.get(var1);
               case 1335392279 -> {
                  yield null;
                  switch (1777721577) {
                     case 1777721577:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };

            return switch (var2 != null ? 291314884 : 1668400300) {
               case 291314884 -> {
                  switch (!var2.isEmpty() ? -1575736851 : 1936745438) {
                     case -1575736851:
                        yield var2;
                        switch (1108132679) {
                           case 1108132679:
                           default:
                              throw null;
                        }
                     case 1936745438:
                        break;
                     default:
                        throw null;
                  }
               }
               case 1668400300 -> null;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_39(Object var1, String var2) {
      switch ((2726 * 2727 & 1) != 0 ? -211294943 : -1266604615) {
         case -1266604615:
            _jvm_bridge_82(this, (ExecuteContext)var1, var2);
            return;
         case -211294943:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_40(String var1, String var2) {
      switch ((3415 * 3416 & 1) != 0 ? 1458853291 : -63925307) {
         case -63925307:
            return switch (var1.equals(var2) ? -1888935051 : -64001075) {
               case -1888935051 -> {
                  yield _jvm_bridge_84(
                     _jvm_bridge_83(this.plugin),
                     this.viewer,
                     new String(
                        new char[]{
                           (char)('욘' ^ '웵'),
                           (char)('뭚' ^ '묿'),
                           (char)(22138 ^ 22036),
                           (char)(23115 ^ 23102),
                           (char)('ꅲ' ^ 'ꅜ'),
                           (char)('받' ^ '뱶'),
                           (char)('ꠓ' ^ '\ua87a'),
                           (char)(27175 ^ 27209),
                           (char)('생' ^ '삸')
                        }
                     )
                  );
                  switch (950210393) {
                     case 950210393:
                     default:
                        throw null;
                  }
               }
               case -64001075 -> "";
               default -> throw null;
            };
         case 1458853291:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_41() {
      switch ((542 * 543 & 1) != 0 ? -1020303318 : 2095507020) {
         case -1020303318:
            throw null;
         case 2095507020:
            return String.valueOf(_jvm_bridge_86(_jvm_bridge_85(this.plugin), this.viewer));
         default:
            throw null;
      }
   }

   private String _native_api_42() {
      switch ((9103 * 9104 & 1) != 0 ? -1603330702 : -79718207) {
         case -1603330702:
            throw null;
         case -79718207:
            return String.valueOf(_jvm_bridge_88(_jvm_bridge_87(this.plugin), this.viewer.getUniqueId()));
         default:
            throw null;
      }
   }

   private String _native_api_43(ShopView var1) {
      switch ((9069 * 9070 & 1) != 0 ? 843630945 : -948432132) {
         case -948432132:
            return String.join(new String(new char[]{(char)('꒻' ^ '꒱')}), _jvm_bridge_89(var1, this.viewer));
         case 843630945:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_44(ShopView var1) {
      switch ((3127 * 3128 & 1) != 0 ? -158049779 : -418620446) {
         case -418620446:
            return String.join(new String(new char[]{(char)('꧶' ^ 'ꧼ')}), _jvm_bridge_90(var1, this.viewer));
         case -158049779:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_45() {
      switch ((8068 * 8069 & 1) != 0 ? 693807632 : 517833603) {
         case 517833603:
            return _jvm_bridge_93(_jvm_bridge_92(_jvm_bridge_91(this.plugin), this.viewer.getUniqueId()));
         case 693807632:
            throw null;
         default:
            throw null;
      }
   }

   private MenuResolver _native_api_46(String var1, int var2) {
      switch ((2362 * 2363 & 1) != 0 ? -1760557612 : 942525682) {
         case -1760557612:
            throw null;
         case 942525682:
            BaseMenu.Rendered var3 = _jvm_bridge_94(this, var1, var2);

            return switch (var3 != null ? -278140443 : -1762377329) {
               case -278140443 -> {
                  switch (_jvm_bridge_95(var3) != null ? 824205099 : 197541666) {
                     case 197541666:
                        break;
                     case 824205099:
                        yield _jvm_bridge_96(var3);
                        switch (1031923303) {
                           case 1031923303:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -1762377329 -> new MenuResolver();
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_47(BaseMenu var0) {
      return var0::common;
   }

   private static Supplier _jvm_bridge_48(BaseMenu var0, String var1, int var2) {
      return () -> this._native_api_46(var1, var2);
   }

   private static Supplier _jvm_bridge_49(BaseMenu var0) {
      return () -> this._native_api_45();
   }

   private static Supplier _jvm_bridge_50(BaseMenu var0, ShopView var1) {
      return () -> this._native_api_44(var1);
   }

   private static Supplier _jvm_bridge_51(BaseMenu var0, ShopView var1) {
      return () -> this._native_api_43(var1);
   }

   private static Supplier _jvm_bridge_52(BaseMenu var0) {
      return () -> this._native_api_42();
   }

   private static Supplier _jvm_bridge_53(BaseMenu var0) {
      return () -> this._native_api_41();
   }

   private static Supplier _jvm_bridge_54(BaseMenu var0, String var1, String var2) {
      return () -> this._native_api_40(var1, var2);
   }

   private static void _native_clinit_55() {
      _c_19b85c = new String[10];
      _b_6d1e83 = new byte[10][];
      _str_chunk_0();
      _sec_3b69a7();
   }

   private static SlotContent _jvm_bridge_56(BaseMenu var0, String var1, SlotFactory var2, int var3, SlotBuildReason var4) {
      return var0.content(var1, var2, var3, var4);
   }

   private static SlotContent _jvm_bridge_57(BaseMenu var0, String var1, SlotFactory var2, int var3, SlotBuildReason var4) {
      return var0.content(var1, var2, var3, var4);
   }

   private static BaseMenu.Rendered _jvm_bridge_58(BaseMenu var0, String var1, int var2) {
      return var0.render(var1, var2);
   }

   private static MenuResolver _jvm_bridge_59(BaseMenu.Rendered var0) {
      return var0.resolver();
   }

   private static ItemModel _jvm_bridge_60(BaseMenu.Rendered var0) {
      return var0.model();
   }

   private static Supplier _jvm_bridge_61(BaseMenu var0, String var1, int var2) {
      return _lambda_bridge_19(var0, var1, var2);
   }

   private static SlotContent _jvm_bridge_62(SlotFactory var0, ItemModel var1, PlaceholderResolver var2) {
      return var0.build(var1, var2);
   }

   private static void _jvm_bridge_63(BaseMenu var0, String var1, String[] var2) {
      var0.action(var1, var2);
   }

   private static Settings _jvm_bridge_64(ChargesPlugin var0) {
      return var0.settings();
   }

   private static ShopView _jvm_bridge_65(ChargesPlugin var0) {
      return var0.view();
   }

   private static Supplier _jvm_bridge_66(BaseMenu var0) {
      return _lambda_bridge_20(var0);
   }

   private static MenuResolver _jvm_bridge_67(MenuResolver var0, String var1, Supplier var2) {
      return var0.put(var1, var2);
   }

   private static Supplier _jvm_bridge_68(BaseMenu var0, ShopView var1) {
      return _lambda_bridge_21(var0, var1);
   }

   private static MenuResolver _jvm_bridge_69(MenuResolver var0, String var1, Supplier var2) {
      return var0.put(var1, var2);
   }

   private static Supplier _jvm_bridge_70(BaseMenu var0, ShopView var1) {
      return _lambda_bridge_22(var0, var1);
   }

   private static MenuResolver _jvm_bridge_71(MenuResolver var0, String var1, Supplier var2) {
      return var0.put(var1, var2);
   }

   private static Supplier _jvm_bridge_72(BaseMenu var0) {
      return _lambda_bridge_23(var0);
   }

   private static MenuResolver _jvm_bridge_73(MenuResolver var0, String var1, Supplier var2) {
      return var0.put(var1, var2);
   }

   private static Supplier _jvm_bridge_74(BaseMenu var0) {
      return _lambda_bridge_24(var0);
   }

   private static MenuResolver _jvm_bridge_75(MenuResolver var0, String var1, Supplier var2) {
      return var0.put(var1, var2);
   }

   private static ShopService _jvm_bridge_76(ChargesPlugin var0) {
      return var0.shop();
   }

   private static String _jvm_bridge_77(ShopService var0, Player var1) {
      return var0.statusId(var1);
   }

   private static Map _jvm_bridge_78(Settings var0) {
      return var0.totalLimits();
   }

   private static MenuResolver _jvm_bridge_79(MenuResolver var0, String var1, String var2) {
      return var0.put(var1, var2);
   }

   private static Supplier _jvm_bridge_80(BaseMenu var0, String var1, String var2) {
      return _lambda_bridge_25(var0, var1, var2);
   }

   private static MenuResolver _jvm_bridge_81(MenuResolver var0, String var1, Supplier var2) {
      return var0.put(var1, var2);
   }

   private static void _jvm_bridge_82(BaseMenu var0, ExecuteContext var1, String var2) {
      var0.executeCommand(var1, var2);
   }

   private static Texts _jvm_bridge_83(ChargesPlugin var0) {
      return var0.texts();
   }

   private static String _jvm_bridge_84(Texts var0, CommandSender var1, String var2) {
      return var0.raw(var1, var2);
   }

   private static ShopService _jvm_bridge_85(ChargesPlugin var0) {
      return var0.shop();
   }

   private static int _jvm_bridge_86(ShopService var0, Player var1) {
      return var0.totalMax(var1);
   }

   private static ChargesService _jvm_bridge_87(ChargesPlugin var0) {
      return var0.service();
   }

   private static int _jvm_bridge_88(ChargesService var0, UUID var1) {
      return var0.purchasedTotal(var1);
   }

   private static List _jvm_bridge_89(ShopView var0, Player var1) {
      return var0.history(var1);
   }

   private static List _jvm_bridge_90(ShopView var0, Player var1) {
      return var0.burns(var1);
   }

   private static ChargesService _jvm_bridge_91(ChargesPlugin var0) {
      return var0.service();
   }

   private static long _jvm_bridge_92(ChargesService var0, UUID var1) {
      return var0.balance(var1);
   }

   private static String _jvm_bridge_93(long var0) {
      return Texts.number(var0);
   }

   private static BaseMenu.Rendered _jvm_bridge_94(BaseMenu var0, String var1, int var2) {
      return var0.render(var1, var2);
   }

   private static MenuResolver _jvm_bridge_95(BaseMenu.Rendered var0) {
      return var0.resolver();
   }

   private static MenuResolver _jvm_bridge_96(BaseMenu.Rendered var0) {
      return var0.resolver();
   }

   static record Rendered(@Nullable MenuResolver resolver, @Nullable ItemModel model) {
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
      private static String[] _c_c3a013;
      private static byte[][] _b_db5215;

      static BaseMenu.Rendered of(MenuResolver var0) {
         return _native_api_12(var0);
      }

      static BaseMenu.Rendered hidden() {
         return _native_api_13();
      }

      @Override
      public final String toString() {
         return this._native_api_14();
      }

      @Override
      public final int hashCode() {
         return this._native_api_15();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_16(var1);
      }

      @Nullable
      public MenuResolver resolver() {
         return this._native_api_17();
      }

      @Nullable
      public ItemModel model() {
         return this._native_api_18();
      }

      private static void _sec_286e20() {
      }

      static {
         _native_clinit_19();
      }

      private static String _str_c42ae3(int var0, int var1) {
         String var2 = _c_c3a013[var0];
         switch (var2 != null ? -2113058304 : -238927934) {
            case -2113058304:
               return var2;
            case -238927934:
               byte[] var3 = _b_db5215[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -30,
                  -96,
                  46,
                  -122,
                  -28,
                  -99,
                  84,
                  14,
                  -126,
                  98,
                  113,
                  49,
                  -78,
                  41,
                  15,
                  -11,
                  58,
                  -79,
                  -71,
                  -7,
                  116,
                  -78,
                  2,
                  -32,
                  -105,
                  -103,
                  -27,
                  1,
                  56,
                  123,
                  -70,
                  -42
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 698368927 : -2007266688) {
                     case -2007266688:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_c3a013[var0] = var7;
                        return var7;
                     case 698368927:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (264589866) {
                           case 264589866:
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
         _b_db5215[0] = new byte[]{121, 85, -43, -102, 60, 125, -92, 30, 86, -52, -121, 44, 115, -51};
         _b_db5215[1] = new byte[]{-23, 119, -10, 8, -9, 78, -40, -128, -119, -96, -72, -79, -91, -10, -41, 107, 127, 97, 116, 119, 125, 113, -36, 98};
         _b_db5215[2] = new byte[]{43, -90, -82, -74, 110, -119, -62, 60, 22};
         _b_db5215[3] = new byte[]{43, -56, 113, 64, 98, -8, 8};
         _b_db5215[4] = new byte[]{105, 87, 12, -26, 123};
         _b_db5215[5] = new byte[]{-2, 113, -48, -128, -8, 77};
      }

      private static BaseMenu.Rendered _native_api_12(MenuResolver var0) {
         switch ((1165 * 1166 & 1) != 0 ? 1859913720 : -813430344) {
            case -813430344:
               return new BaseMenu.Rendered(var0, null);
            case 1859913720:
               throw null;
            default:
               throw null;
         }
      }

      private static BaseMenu.Rendered _native_api_13() {
         switch ((4840 * 4841 & 1) != 0 ? -384192989 : -2137251026) {
            case -2137251026:
               return new BaseMenu.Rendered(null, null);
            case -384192989:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((4849 * 4850 & 1) != 0 ? -890393318 : 215358524) {
            case -890393318:
               throw null;
            case 215358524:
               return _jvm_bridge_20(this);
            default:
               throw null;
         }
      }

      private int _native_api_15() {
         switch ((2393 * 2394 & 1) != 0 ? -1042946377 : -1247825225) {
            case -1247825225:
               return _jvm_bridge_21(this);
            case -1042946377:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_16(Object var1) {
         switch ((4293 * 4294 & 1) != 0 ? 997034744 : 2111496743) {
            case 997034744:
               throw null;
            case 2111496743:
               return _jvm_bridge_22(this, var1);
            default:
               throw null;
         }
      }

      private MenuResolver _native_api_17() {
         switch ((2843 * 2844 & 1) != 0 ? -1815716878 : 1025650713) {
            case -1815716878:
               throw null;
            case 1025650713:
               return this.resolver;
            default:
               throw null;
         }
      }

      private ItemModel _native_api_18() {
         switch ((6410 * 6411 & 1) != 0 ? -291373474 : 152901768) {
            case -291373474:
               throw null;
            case 152901768:
               return this.model;
            default:
               throw null;
         }
      }

      private static void _native_clinit_19() {
         _c_c3a013 = new String[6];
         _b_db5215 = new byte[6][];
         _str_chunk_0();
         _sec_286e20();
      }

      private static String _jvm_bridge_20(BaseMenu.Rendered var0) {
         return ("BaseMenu.Rendered[resolver=" + (var0).resolver() + ", model=" + (var0).model() + "]");
      }

      private static int _jvm_bridge_21(BaseMenu.Rendered var0) {
         return java.util.Objects.hash((var0).resolver(), (var0).model());
      }

      private static boolean _jvm_bridge_22(BaseMenu.Rendered var0, Object var1) {
         return ((var1) instanceof BaseMenu.Rendered _o && java.util.Objects.equals((var0).resolver(), _o.resolver()) && java.util.Objects.equals((var0).model(), _o.model()));
      }
   }
}
