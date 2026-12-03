package t.me.bruhstudio.bruhfuncharges.gui;

import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.PlaceholderSyntax;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

final class LiveResolver implements PlaceholderResolver<Menu> {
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
   private final Supplier<MenuResolver> source;
   private static String[] _c_ea9cc5;
   private static byte[][] _b_a6d44e;

   LiveResolver(Supplier<MenuResolver> var1) {
      this.source = var1;
   }

   public boolean has(String var1, PlaceholderSyntax var2) {
      return this._native_api_9(var1, var2);
   }

   @Nullable
   public String resolve(String var1, String var2, @Nullable Menu var3, PlaceholderSyntax var4) {
      return this._native_api_10(var1, var2, var3, var4);
   }

   private static void _sec_790c48() {
   }

   static {
      _native_clinit_12();
   }

   private static String _str_780ab8(int var0, int var1) {
      String var2 = _c_ea9cc5[var0];
      switch (var2 != null ? -1460802324 : 3170487) {
         case -1460802324:
            return var2;
         case 3170487:
            byte[] var3 = _b_a6d44e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -41, 127, 62, 23, -113, -93, -68, 101, -3, 113, 83, -9, -63, 104, 56, 4, -117, 1, -43, 62, -101, 20, -81, 116, -68, 62, 0, 114, 66, -47, -12, 98
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1057920210 : -1869414064) {
                  case -1869414064:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ea9cc5[var0] = var7;
                     return var7;
                  case 1057920210:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1272489730) {
                        case -1272489730:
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
      _b_a6d44e[0] = new byte[]{11, 103, 43, 27, 16, -82, -94, 101, 110, 50, 75, -6, 71, 97};
      _b_a6d44e[1] = new byte[]{110, 46, 12, -119, 46, -10, -38, -5, 68, 53, 112, 103, 100, 49, 10, -118, 124, 87, -14, -96, 32, 81, -101, -26};
      _b_a6d44e[2] = new byte[]{76, 20, 81, 55, 87, -38, -59, 71, 59};
      _b_a6d44e[3] = new byte[]{-38, 21, -113, -63, -51, -60, 14};
      _b_a6d44e[4] = new byte[]{106, 48, -19, 103, 38};
      _b_a6d44e[5] = new byte[]{-33, -94, 45, 1, -121, 127};
   }

   private boolean _native_api_9(String var1, PlaceholderSyntax var2) {
      switch ((1561 * 1562 & 1) != 0 ? 1488692869 : 184378218) {
         case 184378218:
            return _jvm_bridge_13(this.source.get(), var1, var2);
         case 1488692869:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_10(String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      switch ((451 * 452 & 1) != 0 ? -445963443 : -1983219367) {
         case -1983219367:
            return _jvm_bridge_14(this.source.get(), var1, var2, var3, var4);
         case -445963443:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_11(String var1, String var2, Object var3, PlaceholderSyntax var4) {
      switch ((730 * 731 & 1) != 0 ? 1958982081 : -4299920) {
         case -4299920:
            return _jvm_bridge_15(this, var1, var2, (Menu)var3, var4);
         case 1958982081:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_12() {
      _c_ea9cc5 = new String[6];
      _b_a6d44e = new byte[6][];
      _str_chunk_0();
      _sec_790c48();
   }

   private static boolean _jvm_bridge_13(MenuResolver var0, String var1, PlaceholderSyntax var2) {
      return var0.has(var1, var2);
   }

   private static String _jvm_bridge_14(MenuResolver var0, String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      return var0.resolve(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_15(LiveResolver var0, String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      return var0.resolve(var1, var2, var3, var4);
   }
}
