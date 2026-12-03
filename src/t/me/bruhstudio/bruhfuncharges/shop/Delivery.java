package t.me.bruhstudio.bruhfuncharges.shop;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.java.JavaPlugin;

public final class Delivery {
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
   private static final Pattern RANDOM = Pattern.compile(_str_fd234b(1, -1302830357));
   private final JavaPlugin plugin;
   private static String[] _c_a6e4cd = new String[8];
   private static byte[][] _b_58fe9c = new byte[8][];

   public Delivery(JavaPlugin var1) {
      this.plugin = var1;
   }

   public void deliver(Player var1, Product var2) {
      this._native_api_12(var1, var2);
   }

   private static Product.Reward pick(List<Product.Reward> var0, ThreadLocalRandom var1) {
      return _native_api_13(var0, var1);
   }

   private ItemStack gear(Product.Gear var1, ThreadLocalRandom var2) {
      return this._native_api_14(var1, var2);
   }

   private void give(Player var1, ItemStack var2) {
      this._native_api_15(var1, var2);
   }

   static {
      _str_chunk_0();
      _sec_6f4cf();
   }

   private static void _sec_6f4cf() {
   }

   private static Pattern _f_cbc8b() {
      return RANDOM;
   }

   private static String _str_fd234b(int var0, int var1) {
      String var2 = _c_a6e4cd[var0];
      switch (var2 != null ? 46442612 : -57170310) {
         case -57170310:
            byte[] var3 = _b_58fe9c[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               121, -19, -64, 127, 59, 23, -106, -32, -115, 61, -85, -68, 84, 120, 1, 17, 120, -9, 14, 91, 38, 22, 58, 89, 80, -26, -21, -15, 55, 16, 116, -26
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2088184450 : 1834563530) {
                  case -2088184450:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-594407223) {
                        case -594407223:
                           continue;
                        default:
                           throw null;
                     }
                  case 1834563530:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a6e4cd[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 46442612:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_58fe9c[0] = new byte[]{
         93,
         76,
         96,
         -26,
         31,
         -77,
         54,
         123,
         -87,
         -109,
         11,
         37,
         113,
         -27,
         -96,
         -65,
         92,
         86,
         -81,
         -4,
         2,
         -65,
         106,
         -92,
         35,
         42,
         43,
         12,
         67,
         -35,
         -113,
         -22,
         93,
         67,
         -112,
         0,
         -89,
         100,
         -106,
         -30,
         0,
         76,
         -73,
         -86,
         -128
      };
      _b_58fe9c[1] = new byte[]{-50, -12, -22, -84, -66, 17, -12, 122, 58, 59, -40, 39, -110, 50, 5, -57, -72, -68, 43};
      _b_58fe9c[2] = new byte[]{42, 103, -90, 10, 43, -120, -5, -103, -111, -20, -64, -56, 93, -29};
      _b_58fe9c[3] = new byte[]{2, -23, 125, -32, 88, 23, 127, 127, -10, 44, 7, 45, 51, 116, -68, -98, 77, -12, -90, -60, 95, 6, -127, -54};
      _b_58fe9c[4] = new byte[]{120, -6, 1, 94, 121, 18, 65, -61, -47};
      _b_58fe9c[5] = new byte[]{-33, -63, -34, 33, -46, 54, -117};
      _b_58fe9c[6] = new byte[]{-67, 30, -121, -121, -21};
      _b_58fe9c[7] = new byte[]{-39, 114, 95, 104, -101, -119};
   }

   private void _native_api_12(Player var1, Product var2) {
      switch ((709 * 710 & 1) != 0 ? 1879575946 : 1983258585) {
         case 1879575946:
            throw null;
         case 1983258585:
            ThreadLocalRandom var3 = ThreadLocalRandom.current();

            int var4 = switch (_jvm_bridge_16(var2) == null ? -549553806 : -843896088) {
               case -843896088 -> var3.nextInt(
               _jvm_bridge_18(_jvm_bridge_17(var2)), _jvm_bridge_20(_jvm_bridge_19(var2)) + (207267244 ^ -207267243) + ((207267244 & -207267243) << 1)
            );
               case -549553806 -> {
                  yield -2117099326 ^ -2117099325;
                  switch (-1612671027) {
                     case -1612671027:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            Product.Reward var5 = _jvm_bridge_22(_jvm_bridge_21(var2), var3);
            switch (_jvm_bridge_23(var5) != null ? -1754427423 : 1392750471) {
               case -1754427423:
                  _jvm_bridge_26(this, var1, _jvm_bridge_25(this, _jvm_bridge_24(var5), var3));
                  switch (-689482227) {
                     case -689482227:
                        return;
                     default:
                        throw null;
                  }
               case 1392750471:
                  Iterator var6 = _jvm_bridge_27(var5).iterator();

                  label75:
                  while (true) {
                     switch (var6.hasNext() ? 384853250 : 441557214) {
                        case 384853250:
                           String var7 = (String)var6.next();
                           String var8 = var7.replace(
                                 new String(
                                    new char[]{
                                       (char)(28079 ^ 28042),
                                       (char)(25758 ^ 25838),
                                       (char)(12694 ^ 12794),
                                       (char)(21851 ^ 21818),
                                       (char)('鿆' ^ '龿'),
                                       (char)('\udd93' ^ '\uddf6'),
                                       (char)(28539 ^ 28425),
                                       (char)(28525 ^ 28488)
                                    }
                                 ),
                                 var1.getName()
                              )
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)(8977 ^ 9066),
                                       (char)('\uec92' ^ '\uecf3'),
                                       (char)('ꊙ' ^ 'ꋴ'),
                                       (char)('\ue267' ^ '\ue208'),
                                       (char)(18942 ^ 18827),
                                       (char)('먴' ^ '멚'),
                                       (char)('냺' ^ '낎'),
                                       (char)('ꦹ' ^ '꧄')
                                    }
                                 ),
                                 String.valueOf(var4)
                              );
                           Matcher var9 = _jvm_bridge_28().matcher(var8);
                           StringBuilder var10 = new StringBuilder();

                           while (true) {
                              switch (var9.find() ? -117557331 : -438601693) {
                                 case -438601693:
                                    var9.appendTail(var10);
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), var10.toString());
                                    switch (1171388463) {
                                       case 1171388463:
                                          continue label75;
                                       default:
                                          throw null;
                                    }
                                 case -117557331:
                                    int var11 = Integer.parseInt(var9.group(-930963167 ^ -930963168));
                                    int var12 = Integer.parseInt(var9.group(-812929868 ^ -812929866));
                                    var9.appendReplacement(var10, String.valueOf(var3.nextInt(var11, var12 + -256780568 + 256780569)));
                                    switch (-1880175665) {
                                       case -1880175665:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                        case 441557214:
                           return;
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
   }

   private static Product.Reward _native_api_13(List<Product.Reward> var0, ThreadLocalRandom var1) {
      switch ((2639 * 2640 & 1) != 0 ? -661946981 : -134960765) {
         case -661946981:
            throw null;
         case -134960765:
            int var2 = 1503909705 ^ 1503909705;
            Iterator var3 = var0.iterator();

            while (true) {
               switch (var3.hasNext() ? 1447850276 : 927755882) {
                  case 927755882:
                     int var6 = var1.nextInt(var2);
                     Iterator var7 = var0.iterator();

                     while (true) {
                        switch (var7.hasNext() ? 678363670 : 1787231282) {
                           case 678363670:
                              Product.Reward var5 = (Product.Reward)var7.next();
                              var6 -= _jvm_bridge_30(var5);
                              switch (var6 < 0 ? 2122662465 : 1776361943) {
                                 case 1776361943:
                                    switch (-665713232) {
                                       case -665713232:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 2122662465:
                                    return var5;
                                 default:
                                    throw null;
                              }
                           case 1787231282:
                              return (Product.Reward)var0.get(var0.size() - (482247699 ^ 482247698));
                           default:
                              throw null;
                        }
                     }
                  case 1447850276:
                     Product.Reward var4 = (Product.Reward)var3.next();
                     var2 += _jvm_bridge_29(var4);
                     switch (-573421950) {
                        case -573421950:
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

   private ItemStack _native_api_14(Product.Gear var1, ThreadLocalRandom var2) {
      switch ((6100 * 6101 & 1) != 0 ? -1729532049 : -550037988) {
         case -1729532049:
            throw null;
         case -550037988:
            String var3 = (String)_jvm_bridge_31(var1).get(var2.nextInt(_jvm_bridge_32(var1).size()));
            Material var4 = Material.matchMaterial(var3);
            switch (var4 == null ? 350002424 : 1376121265) {
               case 350002424:
                  throw new IllegalStateException(
                     new String(
                           new char[]{
                              (char)(27993 ^ 26980),
                              (char)(19092 ^ 20129),
                              (char)(13551 ^ 12503),
                              (char)('莒' ^ '螥'),
                              (char)(32226 ^ 31184),
                              (char)('耭' ^ '萘'),
                              (char)('\ue8bb' ^ '\uecfa'),
                              (char)(29771 ^ 28681),
                              (char)('訦' ^ '踛'),
                              (char)(32033 ^ 31082),
                              (char)(23233 ^ 24312),
                              (char)(28875 ^ 28907),
                              (char)(14340 ^ 15416),
                              (char)(14387 ^ 15363),
                              (char)('쩥' ^ '츧'),
                              (char)(9249 ^ 8212),
                              (char)(19487 ^ 18527),
                              (char)(6023 ^ 5055),
                              (char)('覤' ^ '趔'),
                              (char)('饞' ^ '鵥'),
                              (char)(12296 ^ 12328),
                              (char)(10616 ^ 11594),
                              (char)('ꕽ' ^ 'ꕝ'),
                              (char)('ꑂ' ^ 'ꐑ'),
                              (char)(25504 ^ 25544),
                              (char)(21075 ^ 21052),
                              (char)(32070 ^ 32054),
                              (char)(10324 ^ 10362),
                              (char)('頟' ^ '顦'),
                              (char)('\uefa9' ^ '\uefc4'),
                              (char)(11233 ^ 11149),
                              (char)('迓' ^ '迩'),
                              (char)(27018 ^ 27050)
                           }
                        )
                        + var3
                  );
               case 1376121265:
                  ItemStack var5 = new ItemStack(var4);
                  Iterator var6 = _jvm_bridge_33(var1).entrySet().iterator();

                  while (true) {
                     switch (var6.hasNext() ? 1212230055 : -1774261831) {
                        case -1774261831:
                           return var5;
                        case 1212230055:
                           Entry var7 = (Entry)var6.next();
                           Product.EnchantRoll var8 = (Product.EnchantRoll)var7.getValue();
                           switch (var2.nextInt((221764334 ^ -221764234) + ((221764334 & -221764234) << 1)) < _jvm_bridge_34(var8) ? 639667862 : 1109502936) {
                              case 639667862:
                                 Enchantment var9 = (Enchantment)Registry.ENCHANTMENT.get(NamespacedKey.minecraft((String)var7.getKey()));
                                 label48:
                                 switch (var9 == null ? -689120758 : 580502444) {
                                    case -689120758:
                                       Logger var10000 = this.plugin.getLogger();
                                       String var10 = (String)var7.getKey();
                                       var10000.warning(_str_fd234b(0, 745544948) + var10);
                                       switch (-405845661) {
                                          case -405845661:
                                             break label48;
                                          default:
                                             throw null;
                                       }
                                    case 580502444:
                                       var5.addUnsafeEnchantment(var9, var2.nextInt(_jvm_bridge_35(var8), _jvm_bridge_36(var8) + (-1294089910 ^ -1294089909)));
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 1109502936:
                                 switch (1114815073) {
                                    case 1114815073:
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
   }

   private void _native_api_15(Player var1, ItemStack var2) {
      switch ((1833 * 1834 & 1) != 0 ? -1050160256 : -33360266) {
         case -1050160256:
            throw null;
         case -33360266:
            PlayerInventory var10000 = var1.getInventory();
            ItemStack[] var10001 = new ItemStack[(185403900 ^ -185403899) + ((185403900 & -185403899) << 1)];
            var10001[(261254911 ^ -261254911) + ((261254911 & -261254911) << 1)] = var2;
            Iterator var3 = var10000.addItem(var10001).values().iterator();

            while (true) {
               switch (var3.hasNext() ? -731262594 : -1783219837) {
                  case -1783219837:
                     return;
                  case -731262594:
                     ItemStack var4 = (ItemStack)var3.next();
                     var1.getWorld().dropItemNaturally(var1.getLocation(), var4);
                     switch (1760996009) {
                        case 1760996009:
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

   private static Product.Amount _jvm_bridge_16(Product var0) {
      return var0.amount();
   }

   private static Product.Amount _jvm_bridge_17(Product var0) {
      return var0.amount();
   }

   private static int _jvm_bridge_18(Product.Amount var0) {
      return var0.min();
   }

   private static Product.Amount _jvm_bridge_19(Product var0) {
      return var0.amount();
   }

   private static int _jvm_bridge_20(Product.Amount var0) {
      return var0.max();
   }

   private static List _jvm_bridge_21(Product var0) {
      return var0.rewards();
   }

   private static Product.Reward _jvm_bridge_22(List var0, ThreadLocalRandom var1) {
      return pick(var0, var1);
   }

   private static Product.Gear _jvm_bridge_23(Product.Reward var0) {
      return var0.gear();
   }

   private static Product.Gear _jvm_bridge_24(Product.Reward var0) {
      return var0.gear();
   }

   private static ItemStack _jvm_bridge_25(Delivery var0, Product.Gear var1, ThreadLocalRandom var2) {
      return var0.gear(var1, var2);
   }

   private static void _jvm_bridge_26(Delivery var0, Player var1, ItemStack var2) {
      var0.give(var1, var2);
   }

   private static List _jvm_bridge_27(Product.Reward var0) {
      return var0.commands();
   }

   private static Pattern _jvm_bridge_28() {
      return _f_cbc8b();
   }

   private static int _jvm_bridge_29(Product.Reward var0) {
      return var0.weight();
   }

   private static int _jvm_bridge_30(Product.Reward var0) {
      return var0.weight();
   }

   private static List _jvm_bridge_31(Product.Gear var0) {
      return var0.materials();
   }

   private static List _jvm_bridge_32(Product.Gear var0) {
      return var0.materials();
   }

   private static Map _jvm_bridge_33(Product.Gear var0) {
      return var0.enchants();
   }

   private static int _jvm_bridge_34(Product.EnchantRoll var0) {
      return var0.chance();
   }

   private static int _jvm_bridge_35(Product.EnchantRoll var0) {
      return var0.min();
   }

   private static int _jvm_bridge_36(Product.EnchantRoll var0) {
      return var0.max();
   }
}
