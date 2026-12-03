package t.me.bruhstudio.bruhfuncharges.gui;

import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.PlaceholderSyntax;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

final class MenuResolver implements PlaceholderResolver<Menu> {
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
   private final Map<String, Supplier<String>> values = new LinkedHashMap<>();
   private static String[] _c_14c7a7;
   private static byte[][] _b_8c8c53;

   MenuResolver put(String var1, String var2) {
      return this._native_api_13(var1, var2);
   }

   MenuResolver put(String var1, Supplier<String> var2) {
      return this._native_api_14(var1, var2);
   }

   MenuResolver merge(MenuResolver var1) {
      return this._native_api_15(var1);
   }

   public boolean has(String var1, PlaceholderSyntax var2) {
      return this._native_api_16(var1, var2);
   }

   @Nullable
   public String resolve(String var1, String var2, @Nullable Menu var3, PlaceholderSyntax var4) {
      return this._native_api_17(var1, var2, var3, var4);
   }

   private static Supplier _lambda_bridge_8(String var0) {
      return _jvm_bridge_20(var0);
   }

   private static void _sec_9fc6a6() {
   }

   static {
      _native_clinit_21();
   }

   private static String _str_825b3c(int var0, int var1) {
      String var2 = _c_14c7a7[var0];
      switch (var2 != null ? 1310150732 : -1033264800) {
         case -1033264800:
            byte[] var3 = _b_8c8c53[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               120,
               25,
               57,
               -99,
               -27,
               -52,
               38,
               32,
               -78,
               -104,
               93,
               -107,
               52,
               -98,
               -79,
               19,
               -4,
               34,
               57,
               -92,
               -15,
               66,
               57,
               29,
               -82,
               -114,
               -71,
               -125,
               48,
               53,
               -43,
               -44
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1146043734 : -1833423170) {
                  case -1833423170:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_14c7a7[var0] = var7;
                     return var7;
                  case -1146043734:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-722662466) {
                        case -722662466:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1310150732:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_8c8c53[0] = new byte[]{-87, -23, -43, -93, 119, 41, -63, 18, 44, 51, -68, -86, -65, 127};
      _b_8c8c53[1] = new byte[]{-16, -47, -13, 49, 117, 0, -72, -116, 58, 69, -122, 55, -96, 94, 123, -81, 58, -19, -26, 8, 123, -98, -11, -67};
      _b_8c8c53[2] = new byte[]{-7, 61, -81, -113, 39, -6, -90, 48, 110};
      _b_8c8c53[3] = new byte[]{89, 73, 112, 121, -117, -111, 108};
      _b_8c8c53[4] = new byte[]{-8, -77, 13, -33, 113};
      _b_8c8c53[5] = new byte[]{-45, -111, -46, -71, 78, 69};
   }

   private MenuResolver _native_api_13(String var1, String var2) {
      switch ((1961 * 1962 & 1) != 0 ? -246603969 : -1331009842) {
         case -1331009842:
            this.values.put(var1, _jvm_bridge_22(var2));
            return this;
         case -246603969:
            throw null;
         default:
            throw null;
      }
   }

   private MenuResolver _native_api_14(String var1, Supplier<String> var2) {
      switch ((6086 * 6087 & 1) != 0 ? -2036514343 : -1294983523) {
         case -2036514343:
            throw null;
         case -1294983523:
            this.values.put(var1, var2);
            return this;
         default:
            throw null;
      }
   }

   private MenuResolver _native_api_15(MenuResolver var1) {
      switch ((393 * 394 & 1) != 0 ? -238704414 : 1565788918) {
         case -238704414:
            throw null;
         case 1565788918:
            this.values.putAll(var1.values);
            return this;
         default:
            throw null;
      }
   }

   private boolean _native_api_16(String var1, PlaceholderSyntax var2) {
      switch ((3130 * 3131 & 1) != 0 ? 1164134837 : 1143459826) {
         case 1143459826:
            return ((switch (var2 == PlaceholderSyntax.BRACKET ? 1634371444 : -642475583) {
               case 1634371444 -> {
                  switch (this.values.containsKey(var1) ? -1755660503 : -1617972685) {
                     case -1755660503:
                        yield -33548986 + 33548987;
                        switch (-955611043) {
                           case -955611043:
                           default:
                              throw null;
                        }
                     case -1617972685:
                        break;
                     default:
                        throw null;
                  }
               }
               case -642475583 -> -194220129 + 194220129;
               default -> throw null;
            }) != 0);
         case 1164134837:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17(String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      switch ((5649 * 5650 & 1) != 0 ? 1076984455 : 756152015) {
         case 756152015:
            Supplier var5 = switch (var4 == PlaceholderSyntax.BRACKET ? -154986437 : 1536848872) {
               case -154986437 -> {
                  yield this.values.get(var1);
                  switch (-1639543544) {
                     case -1639543544:
                     default:
                        throw null;
                  }
               }
               case 1536848872 -> null;
               default -> throw null;
            };

            return switch (var5 == null ? 161019268 : 1611577686) {
               case 161019268 -> {
                  yield null;
                  switch (1383916622) {
                     case 1383916622:
                     default:
                        throw null;
                  }
               }
               case 1611577686 -> (String)var5.get();
               default -> throw null;
            };
         case 1076984455:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_18(String var1, String var2, Object var3, PlaceholderSyntax var4) {
      switch ((9111 * 9112 & 1) != 0 ? 497074060 : -440875828) {
         case -440875828:
            return _jvm_bridge_23(this, var1, var2, (Menu)var3, var4);
         case 497074060:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_19(String var0) {
      switch ((2852 * 2853 & 1) != 0 ? 116477754 : 1131271131) {
         case 116477754:
            throw null;
         case 1131271131:
            return var0;
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_20(String var0) {
      return () -> _native_api_19(var0);
   }

   private static void _native_clinit_21() {
      _c_14c7a7 = new String[6];
      _b_8c8c53 = new byte[6][];
      _str_chunk_0();
      _sec_9fc6a6();
   }

   private static Supplier _jvm_bridge_22(String var0) {
      return _lambda_bridge_8(var0);
   }

   private static String _jvm_bridge_23(MenuResolver var0, String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      return var0.resolve(var1, var2, var3, var4);
   }
}
