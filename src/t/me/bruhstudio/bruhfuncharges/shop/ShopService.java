package t.me.bruhstudio.bruhfuncharges.shop;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.db.ChargesService;

public final class ShopService {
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
   private final Settings settings;
   private final Catalog catalog;
   private final ChargesService charges;
   private final Delivery delivery;
   private static String[] _c_6ed112 = new String[10];
   private static byte[][] _b_addbed = new byte[10][];
   static {
      _str_chunk_0();
      _sec_d75bcc();
   }
   private static final java.util.Map<UUID, CachedPlaceholder> STATUS_CACHE = new java.util.concurrent.ConcurrentHashMap<>();
   private static final NamespacedKey WIPE_COUNT = new NamespacedKey(_str_4e6a17(2, 1751455914), _str_4e6a17(3, -1901220114));

   private record CachedPlaceholder(String placeholder, String value, long at) {
      boolean valid(String ph, long now) {
         return now - this.at < 2000L && this.placeholder.equals(ph);
      }
   }

   private static String cachedPlaceholder(Player player, String ph) {
      if (player == null) {
         return "";
      }
      UUID id = player.getUniqueId();
      long now = System.currentTimeMillis();
      CachedPlaceholder cached = STATUS_CACHE.get(id);
      if (cached != null && cached.valid(ph, now)) {
         return cached.value();
      }
      String val = PlaceholderAPI.setPlaceholders(player, ph);
      STATUS_CACHE.put(id, new CachedPlaceholder(ph, val, now));
      return val;
   }

   public ShopService(Settings var1, Catalog var2, ChargesService var3, Delivery var4) {
      this.settings = var1;
      this.catalog = var2;
      this.charges = var3;
      this.delivery = var4;
   }

   public Catalog catalog() {
      return this._native_api_17();
   }

   public int totalMax(Player var1) {
      return this._native_api_18(var1);
   }

   private int subscriptionWeekly(Player var1) {
      return this._native_api_19(var1);
   }

   private int wipeCount(Player var1) {
      return this._native_api_20(var1);
   }

   public String statusId(Player var1) {
      return this._native_api_21(var1);
   }

   public int available(Player var1, Product var2) {
      return this._native_api_22(var1, var2);
   }

   public ShopService.Result buy(Player var1, Product var2) {
      return this._native_api_23(var1, var2);
   }

   private static int freeSlots(Player var0) {
      return _native_api_24(var0);
   }

   private static void _sec_d75bcc() {
   }

   private static NamespacedKey _f_246e42() {
      return WIPE_COUNT;
   }

   private static NamespacedKey _f_a27805() {
      return WIPE_COUNT;
   }

   private static String _str_4e6a17(int var0, int var1) {
      String var2 = _c_6ed112[var0];
      switch (var2 != null ? 447547206 : 1269584060) {
         case 447547206:
            return var2;
         case 1269584060:
            byte[] var3 = _b_addbed[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -67, -61, 55, 27, -3, -23, 82, -63, 41, -3, 57, 8, 24, 31, -84, -73, 22, 49, -39, 107, -10, 64, -66, 62, 72, -52, 56, -27, 104, 17, 72, -67
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -95738130 : -1584487720) {
                  case -1584487720:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6ed112[var0] = var7;
                     return var7;
                  case -95738130:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-2132849325) {
                        case -2132849325:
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
      _b_addbed[0] = new byte[]{23, -11, 73, 39, 83, -40, 55, -26, -108, -37, 28, 61, -77, 47, -50, -107, -69, 91, -95, 74, 78, 118, -48, 7, -27};
      _b_addbed[1] = new byte[]{58, -37, 124, -71, 126, -10, 2, 120, -71, -11, 41, -93, -98, 1, -5, 11, -106, 117, -105, -45, 118, 71, -23, -127, -64};
      _b_addbed[2] = new byte[]{117, -87, 39, 27, 49, -124, 89, -38, -10, -121};
      _b_addbed[3] = new byte[]{33, 12, -24, -16, 76, 55, -118, 61, -92, 59, -11, -11, -109, -62};
      _b_addbed[4] = new byte[]{-67, -42, -121, 82, -66, -23, -23, -124, 102, -77, -124, 64, 66, 27};
      _b_addbed[5] = new byte[]{-101, -101, 99, 49, -61, -75, 82, -21, 15, -80, 124, 44, 34, 79, -8, -115, 126, 110, -104, 65, -46, 12, -20, 24};
      _b_addbed[6] = new byte[]{7, 104, 3, -113, 4, 80, 112, 87, -50};
      _b_addbed[7] = new byte[]{-103, 126, -35, 121, -106, 89, -69};
      _b_addbed[8] = new byte[]{-61, 42, -27, -33, -105};
      _b_addbed[9] = new byte[]{119, 68, -70, -88, 55, 111};
   }

   private Catalog _native_api_17() {
      switch ((1021 * 1022 & 1) != 0 ? -1420124938 : -842344234) {
         case -1420124938:
            throw null;
         case -842344234:
            return this.catalog;
         default:
            throw null;
      }
   }

   private int _native_api_18(Player var1) {
      switch ((7816 * 7817 & 1) != 0 ? 2087235045 : 1599563015) {
         case 1599563015:
            String var2 = _jvm_bridge_25(this.settings);
            String var3 = _jvm_bridge_27(var1, _jvm_bridge_26(this.settings));
            if (!var3.isBlank() && var3.indexOf(2127231122 ^ 2127231159) < 0) {
               var2 = var3;
            }
            if (var1.isPermissionSet(
                        new String(
                           new char[]{
                              (char)('뉩' ^ '눋'),
                              (char)(14295 ^ 14245),
                              (char)('\ue35d' ^ '\ue328'),
                              (char)(19579 ^ 19475),
                              (char)('ꈓ' ^ 'ꉵ'),
                              (char)('蓪' ^ '蒟'),
                              (char)('\udbbd' ^ '\udbd3'),
                              (char)(7481 ^ 7498),
                              (char)('踐' ^ '蹥'),
                              (char)(24586 ^ 24680),
                              (char)('赴' ^ '赚'),
                              (char)(31789 ^ 31820),
                              (char)('랹' ^ '럚'),
                              (char)(19820 ^ 19736),
                              (char)(26276 ^ 26317),
                              (char)('ꅬ' ^ 'ꄚ'),
                              (char)('퍽' ^ '팘'),
                              (char)(8862 ^ 8880),
                              (char)('\uedad' ^ '\uedc8'),
                              (char)(15108 ^ 15208),
                              (char)('\ue6e8' ^ '\ue681'),
                              (char)('ꐮ' ^ 'ꑚ'),
                              (char)(25426 ^ 25399)
                           }
                        )
                  )) {
                     if (var1.hasPermission(
                           new String(
                              new char[]{
                                 (char)(14300 ^ 14270),
                                 (char)('\uefbf' ^ '\uefcd'),
                                 (char)(26065 ^ 26020),
                                 (char)(17639 ^ 17551),
                                 (char)(14535 ^ 14497),
                                 (char)(8262 ^ 8243),
                                 (char)(9635 ^ 9677),
                                 (char)(16684 ^ 16735),
                                 (char)(11474 ^ 11431),
                                 (char)('앐' ^ '씲'),
                                 (char)(4912 ^ 4894),
                                 (char)('誝' ^ '諼'),
                                 (char)(13502 ^ 13533),
                                 (char)('\ud8dd' ^ '\ud8a9'),
                                 (char)('\ud8d3' ^ '\ud8ba'),
                                 (char)(23395 ^ 23317),
                                 (char)(21740 ^ 21641),
                                 (char)('金' ^ '釿'),
                                 (char)('삇' ^ '샢'),
                                 (char)(26525 ^ 26609),
                                 (char)(10130 ^ 10235),
                                 (char)('鵚' ^ '鴮'),
                                 (char)('鮧' ^ '鯂')
                              }
                           )
                        )) {
                        return -452779145 ^ -452779174;
                     }
                  }
                  if (var1.isPermissionSet(_str_4e6a17(0, 1410024648)) && var1.hasPermission(_str_4e6a17(0, 1410024648))) {
                     return -227869064 + 227869094;
                  }
                  if (var1.isPermissionSet(_str_4e6a17(1, -901879067)) && var1.hasPermission(_str_4e6a17(1, -901879067))) {
                     return 821248568 ^ 821248556;
                  }
                  return _jvm_bridge_29(this.settings).getOrDefault(var2, 1475022633 ^ 1475022633);
         case 2087235045:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_19(Player var1) {
      switch ((3817 * 3818 & 1) != 0 ? 782429475 : -45678398) {
         case -45678398:
            switch (var1.isPermissionSet(
                  new String(
                     new char[]{
                        (char)('\uaac8' ^ 'ꪪ'),
                        (char)('랿' ^ '럍'),
                        (char)('讁' ^ '说'),
                        (char)(20930 ^ 20906),
                        (char)(26744 ^ 26654),
                        (char)('긮' ^ '깛'),
                        (char)('\ue882' ^ '\ue8ec'),
                        (char)(23311 ^ 23420),
                        (char)('쿖' ^ '쾣'),
                        (char)(28655 ^ 28557),
                        (char)(29332 ^ 29370),
                        (char)(13460 ^ 13557),
                        (char)(23582 ^ 23677),
                        (char)('颇' ^ '飳'),
                        (char)('频' ^ '飸'),
                        (char)('髻' ^ '骍'),
                        (char)(11776 ^ 11877),
                        (char)('諀' ^ '諮'),
                        (char)('齎' ^ '鼫'),
                        (char)(15379 ^ 15487),
                        (char)('볆' ^ '벯'),
                        (char)('뮬' ^ '믘'),
                        (char)('꤬' ^ 'ꥉ')
                     }
                  )
               )
               ? -1246278883
               : -254154705) {
               case -1246278883: {
                  switch (var1.hasPermission(
                        new String(
                           new char[]{
                              (char)(11908 ^ 12006),
                              (char)('랓' ^ '럡'),
                              (char)('뽲' ^ '뼇'),
                              (char)(21465 ^ 21425),
                              (char)(18429 ^ 18331),
                              (char)(28574 ^ 28651),
                              (char)('꼋' ^ '꽥'),
                              (char)(28498 ^ 28449),
                              (char)(28623 ^ 28602),
                              (char)('\ue610' ^ '\ue672'),
                              (char)('ꚹ' ^ 'ꚗ'),
                              (char)('\ue570' ^ '\ue511'),
                              (char)(22707 ^ 22736),
                              (char)('뇏' ^ '놻'),
                              (char)(24032 ^ 23945),
                              (char)('虵' ^ '蘃'),
                              (char)('퇈' ^ '톭'),
                              (char)('ꢳ' ^ 'ꢝ'),
                              (char)('뼿' ^ '뽚'),
                              (char)('\ue2e9' ^ '\ue285'),
                              (char)('苲' ^ '芛'),
                              (char)(6613 ^ 6561),
                              (char)('\ueec3' ^ '\ueea6')
                           }
                        )
                     )
                     ? -1168163885
                     : -395663220) {
                     case -1168163885:
                        return 352107467 ^ 352107463;
                     case -395663220:
                        break;
                     default:
                        throw null;
                  }
               }
               case -254154705: {
                  switch (var1.isPermissionSet(_str_4e6a17(0, 1410024648)) ? -844049736 : 235339436) {
                     case -844049736:
                        switch (var1.hasPermission(_str_4e6a17(0, 1410024648)) ? 2111559115 : 1564305513) {
                           case 1564305513:
                              break;
                           case 2111559115:
                              return -82659184 + 82659192;
                           default:
                              throw null;
                        }
                     case 235339436:
                        switch (var1.isPermissionSet(_str_4e6a17(1, -901879067)) ? -975120060 : 1476538444) {
                           case -975120060:
                              switch (var1.hasPermission(_str_4e6a17(1, -901879067)) ? -1599291014 : 1149214148) {
                                 case -1599291014:
                                    return -11016074 + 11016078;
                                 case 1149214148:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1476538444:
                              return 1654690239 ^ 1654690239;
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
         case 782429475:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_20(Player var1) {
      switch ((7123 * 7124 & 1) != 0 ? 686910156 : 1861128622) {
         case 686910156:
            throw null;
         case 1861128622:
            return (Integer)var1.getPersistentDataContainer().getOrDefault(_jvm_bridge_30(), PersistentDataType.INTEGER, -183855780 + 183855780);
         default:
            throw null;
      }
   }

   private String _native_api_21(Player var1) {
      switch ((3666 * 3667 & 1) != 0 ? -494796229 : -930382548) {
         case -930382548:
            String var2 = _jvm_bridge_32(var1, _jvm_bridge_31(this.settings));
            if (!var2.isBlank() && var2.indexOf(-1165799088 ^ -1165799051) < 0 && _jvm_bridge_33(this.settings).containsKey(var2)) {
               return var2;
            }
            return _jvm_bridge_34(this.settings);
         case -494796229:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_22(Player var1, Product var2) {
      switch ((594 * 595 & 1) != 0 ? -1429282827 : -1292695264) {
         case -1429282827:
            throw null;
         case -1292695264:
            switch (!_jvm_bridge_35(var2) ? 1324033312 : 1579592453) {
               case 1324033312:
                  return -103335618 + 103335617;
               case 1579592453:
                  UUID var3 = var1.getUniqueId();
                  int var4 = _jvm_bridge_36(this, var1);
                  switch (var4 > 0 ? -1411058878 : 1049129092) {
                     case -1411058878:
                        return Math.max(
                           -51458181 + 51458181, Math.min(var4 - _jvm_bridge_37(this.charges, var3), _jvm_bridge_38(this, var1) - _jvm_bridge_39(this, var1))
                        );
                     case 1049129092:
                        int var5 = _jvm_bridge_40(var2) - _jvm_bridge_42(this.charges, var3, _jvm_bridge_41(var2));
                        int var6 = _jvm_bridge_43(this, var1) - _jvm_bridge_44(this.charges, var3);
                        return Math.max((165485272 ^ -165485272) + ((165485272 & -165485272) << 1), Math.min(var5, var6));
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

   private ShopService.Result _native_api_23(Player var1, Product var2) {
      if ((1924 * 1925 & 1) != 0) {
         throw null;
      } else {
         UUID var3 = var1.getUniqueId();
         if (_jvm_bridge_45(var1) < _jvm_bridge_46(this.settings)) {
            return ShopService.Result.NO_SPACE;
         } else {
            synchronized (this.charges) {
               if (_jvm_bridge_47(var2)) {
                  int var5 = _jvm_bridge_48(this, var1);
                  if (var5 > 0 ? _jvm_bridge_49(this.charges, var3) >= var5 : _jvm_bridge_51(this.charges, var3, _jvm_bridge_50(var2)) >= _jvm_bridge_52(var2)) {
                     return ShopService.Result.LIMIT;
                  }

                  if ((var5 > 0 ? _jvm_bridge_53(this, var1) : _jvm_bridge_54(this.charges, var3)) >= _jvm_bridge_55(this, var1)) {
                     return ShopService.Result.TOTAL;
                  }
               }

               if (!_jvm_bridge_58(
                  this.charges,
                  var3,
                  _jvm_bridge_56(var2),
                  new String(new char[]{(char)('醅' ^ '采'), (char)(21475 ^ 21430), (char)('蟶' ^ '螯')}),
                  _jvm_bridge_57(var2)
               )) {
                  return ShopService.Result.NO_FUNDS;
               }

               if (_jvm_bridge_59(var2)) {
                  _jvm_bridge_61(this.charges, var3, _jvm_bridge_60(var2));
                  var1.getPersistentDataContainer().set(_jvm_bridge_62(), PersistentDataType.INTEGER, _jvm_bridge_63(this, var1) + -197474756 + 197474757);
               }
            }

            try {
               _jvm_bridge_64(this.delivery, var1, var2);
            } catch (RuntimeException var7) {
               _jvm_bridge_66(
                  this.charges,
                  var3,
                  _jvm_bridge_65(var2),
                  new String(
                     new char[]{
                        (char)('뛆' ^ '뚴'),
                        (char)('\uee7e' ^ '\uee1b'),
                        (char)(14577 ^ 14487),
                        (char)('\ud843' ^ '\ud836'),
                        (char)('訏' ^ '詡'),
                        (char)(13033 ^ 12941)
                     }
                  ),
                  0L
               );
               throw var7;
            }

            return ShopService.Result.OK;
         }
      }
   }

   private static int _native_api_24(Player var0) {
      switch ((8967 * 8968 & 1) != 0 ? 1637585492 : 1074885640) {
         case 1074885640:
            int var1 = -119988988 + 119988988;
            ItemStack[] var2 = var0.getInventory().getStorageContents();
            int var3 = var2.length;
            int var4 = (80045791 ^ -80045791) + ((80045791 & -80045791) << 1);

            while (true) {
               switch (var4 < var3 ? 238312186 : -1138896789) {
                  case -1138896789:
                     return var1;
                  case 238312186:
                     ItemStack var5 = var2[var4];
                     label52:
                     switch (var5 != null ? -554150611 : 343802646) {
                        case -554150611:
                           switch (var5.getType().isAir() ? 1937928458 : -2044408276) {
                              case -2044408276:
                                 break label52;
                              case 1937928458:
                                 break;
                              default:
                                 throw null;
                           }
                        case 343802646:
                           var1++;
                           break;
                        default:
                           throw null;
                     }

                     var4++;
                     switch (1097356089) {
                        case 1097356089:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1637585492:
            throw null;
         default:
            throw null;
      }
   }

   private static String _jvm_bridge_25(Settings var0) {
      return var0.defaultStatus();
   }

   private static String _jvm_bridge_26(Settings var0) {
      return var0.statusPlaceholder();
   }

   private static String _jvm_bridge_27(Player var0, String var1) {
      return cachedPlaceholder(var0, var1);
   }

   private static Map _jvm_bridge_28(Settings var0) {
      return var0.totalLimits();
   }

   private static Map<String, Integer> _jvm_bridge_29(Settings var0) {
      return var0.totalLimits();
   }

   private static NamespacedKey _jvm_bridge_30() {
      return _f_246e42();
   }

   private static String _jvm_bridge_31(Settings var0) {
      return var0.statusPlaceholder();
   }

   private static String _jvm_bridge_32(Player var0, String var1) {
      return cachedPlaceholder(var0, var1);
   }

   private static Map _jvm_bridge_33(Settings var0) {
      return var0.totalLimits();
   }

   private static String _jvm_bridge_34(Settings var0) {
      return var0.defaultStatus();
   }

   private static boolean _jvm_bridge_35(Product var0) {
      return var0.limited();
   }

   private static int _jvm_bridge_36(ShopService var0, Player var1) {
      return var0.subscriptionWeekly(var1);
   }

   private static int _jvm_bridge_37(ChargesService var0, UUID var1) {
      return var0.purchasedTotal(var1);
   }

   private static int _jvm_bridge_38(ShopService var0, Player var1) {
      return var0.totalMax(var1);
   }

   private static int _jvm_bridge_39(ShopService var0, Player var1) {
      return var0.wipeCount(var1);
   }

   private static int _jvm_bridge_40(Product var0) {
      return var0.limit();
   }

   private static String _jvm_bridge_41(Product var0) {
      return var0.id();
   }

   private static int _jvm_bridge_42(ChargesService var0, UUID var1, String var2) {
      return var0.purchased(var1, var2);
   }

   private static int _jvm_bridge_43(ShopService var0, Player var1) {
      return var0.totalMax(var1);
   }

   private static int _jvm_bridge_44(ChargesService var0, UUID var1) {
      return var0.purchasedTotal(var1);
   }

   private static int _jvm_bridge_45(Player var0) {
      return freeSlots(var0);
   }

   private static int _jvm_bridge_46(Settings var0) {
      return var0.freeSlots();
   }

   private static boolean _jvm_bridge_47(Product var0) {
      return var0.limited();
   }

   private static int _jvm_bridge_48(ShopService var0, Player var1) {
      return var0.subscriptionWeekly(var1);
   }

   private static int _jvm_bridge_49(ChargesService var0, UUID var1) {
      return var0.purchasedTotal(var1);
   }

   private static String _jvm_bridge_50(Product var0) {
      return var0.id();
   }

   private static int _jvm_bridge_51(ChargesService var0, UUID var1, String var2) {
      return var0.purchased(var1, var2);
   }

   private static int _jvm_bridge_52(Product var0) {
      return var0.limit();
   }

   private static int _jvm_bridge_53(ShopService var0, Player var1) {
      return var0.wipeCount(var1);
   }

   private static int _jvm_bridge_54(ChargesService var0, UUID var1) {
      return var0.purchasedTotal(var1);
   }

   private static int _jvm_bridge_55(ShopService var0, Player var1) {
      return var0.totalMax(var1);
   }

   private static long _jvm_bridge_56(Product var0) {
      return var0.price();
   }

   private static String _jvm_bridge_57(Product var0) {
      return var0.id();
   }

   private static boolean _jvm_bridge_58(ChargesService var0, UUID var1, long var2, String var4, String var5) {
      return var0.spend(var1, var2, var4, var5);
   }

   private static boolean _jvm_bridge_59(Product var0) {
      return var0.limited();
   }

   private static String _jvm_bridge_60(Product var0) {
      return var0.id();
   }

   private static void _jvm_bridge_61(ChargesService var0, UUID var1, String var2) {
      var0.recordPurchase(var1, var2);
   }

   private static NamespacedKey _jvm_bridge_62() {
      return _f_a27805();
   }

   private static int _jvm_bridge_63(ShopService var0, Player var1) {
      return var0.wipeCount(var1);
   }

   private static void _jvm_bridge_64(Delivery var0, Player var1, Product var2) {
      var0.deliver(var1, var2);
   }

   private static long _jvm_bridge_65(Product var0) {
      return var0.price();
   }

   private static void _jvm_bridge_66(ChargesService var0, UUID var1, long var2, String var4, long var5) {
      var0.give(var1, var2, var4, var5);
   }

   public static enum Result {
      OK,
      NO_FUNDS,
      LIMIT,
      TOTAL,
      NO_SPACE;

      private static final ShopService.Result[] $VALUES = $values();
      private static String[] _c_ff36c8 = new String[5];
      private static byte[][] _b_26d135 = new byte[5][];

      private static ShopService.Result[] $values() {
         return _native_api_17();
      }

      static {
         _str_chunk_0();
      }

      private static ShopService.Result[] _f_781326() {
         return $VALUES;
      }

      private static ShopService.Result _f_e3856() {
         return OK;
      }

      private static ShopService.Result _f_67e5dd() {
         return NO_FUNDS;
      }

      private static ShopService.Result _f_c4b546() {
         return LIMIT;
      }

      private static ShopService.Result _f_379351() {
         return TOTAL;
      }

      private static ShopService.Result _f_bb7fd8() {
         return NO_SPACE;
      }

      private static String _str_9afa8f(int var0, int var1) {
         String var2 = _c_ff36c8[var0];
         switch (var2 != null ? -2098472585 : -867526894) {
            case -2098472585:
               return var2;
            case -867526894:
               byte[] var3 = _b_26d135[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -36,
                  -121,
                  -124,
                  64,
                  -68,
                  -59,
                  -60,
                  -123,
                  127,
                  -65,
                  -106,
                  64,
                  104,
                  -127,
                  88,
                  -122,
                  -47,
                  -64,
                  24,
                  -42,
                  104,
                  12,
                  -86,
                  1,
                  -109,
                  -109,
                  99,
                  -60,
                  -66,
                  61,
                  -42,
                  -16
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1028337455 : 1682861768) {
                     case 1028337455:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-585117616) {
                           case -585117616:
                              continue;
                           default:
                              throw null;
                        }
                     case 1682861768:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_ff36c8[var0] = var7;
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
         _b_26d135[0] = new byte[]{100, 124};
         _b_26d135[1] = new byte[]{-81, 15, 49, -14, -44, 76, 106, 34};
         _b_26d135[2] = new byte[]{3, -122, 120, 95, 123};
         _b_26d135[3] = new byte[]{-120, 127, -87, -79, -16};
         _b_26d135[4] = new byte[]{82, 42, -40, 1, 44, 102, -124, -46};
      }

      private static ShopService.Result[] _native_api_15() {
         switch ((5144 * 5145 & 1) != 0 ? 1697684219 : 1140804008) {
            case 1140804008:
               return (ShopService.Result[])_jvm_bridge_18().clone();
            case 1697684219:
               throw null;
            default:
               throw null;
         }
      }

      private static ShopService.Result _native_api_16(String var0) {
         switch ((1487 * 1488 & 1) != 0 ? 766877082 : 835163735) {
            case 766877082:
               throw null;
            case 835163735:
               return Enum.valueOf(ShopService.Result.class, var0);
            default:
               throw null;
         }
      }

      private static ShopService.Result[] _native_api_17() {
         switch ((29 * 30 & 1) != 0 ? 1339576365 : -255216977) {
            case -255216977:
               ShopService.Result[] var10000 = new ShopService.Result[(222483499 ^ -222483494) + ((222483499 & -222483494) << 1)];
               var10000[-170529233 + 170529233] = _jvm_bridge_19();
               var10000[-2858353 + 2858354] = _jvm_bridge_20();
               var10000[(248277285 ^ -248277283) + ((248277285 & -248277283) << 1)] = _jvm_bridge_21();
               var10000[-142096142 + 142096145] = _jvm_bridge_22();
               var10000[-124990243 + 124990247] = _jvm_bridge_23();
               return var10000;
            case 1339576365:
               throw null;
            default:
               throw null;
         }
      }

      private static ShopService.Result[] _jvm_bridge_18() {
         return _f_781326();
      }

      private static ShopService.Result _jvm_bridge_19() {
         return _f_e3856();
      }

      private static ShopService.Result _jvm_bridge_20() {
         return _f_67e5dd();
      }

      private static ShopService.Result _jvm_bridge_21() {
         return _f_c4b546();
      }

      private static ShopService.Result _jvm_bridge_22() {
         return _f_379351();
      }

      private static ShopService.Result _jvm_bridge_23() {
         return _f_bb7fd8();
      }
   }
}
