package t.me.bruhstudio.bruhfuncharges.gui;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.shop.Product;
import t.me.bruhstudio.bruhfuncharges.shop.ShopView;

final class ProductResolver {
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
   private static String[] _c_4ee8d2;
   private static byte[][] _b_8adc23;

   private ProductResolver() {
   }

   static MenuResolver of(ChargesPlugin var0, Player var1, Product var2) {
      return _native_api_10(var0, var1, var2);
   }

   private static Supplier _lambda_bridge_3(ChargesPlugin var0, Player var1, Product var2) {
      switch ((6158 * 6159 & 1) != 0 ? -1276977372 : 420296849) {
         case -1276977372:
            throw null;
         case 420296849:
            return _jvm_bridge_12(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static void _sec_75d4be() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_3d967c(int var0, int var1) {
      String var2 = _c_4ee8d2[var0];
      switch (var2 != null ? -1493236782 : -2011577506) {
         case -2011577506:
            byte[] var3 = _b_8adc23[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               2,
               -91,
               -67,
               -125,
               101,
               -4,
               -26,
               28,
               104,
               105,
               74,
               3,
               122,
               -124,
               -79,
               15,
               -89,
               114,
               -10,
               37,
               67,
               44,
               11,
               -37,
               -20,
               -61,
               -11,
               97,
               122,
               111,
               -109,
               8
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 232123213 : -726584589) {
                  case -726584589:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4ee8d2[var0] = var7;
                     return var7;
                  case 232123213:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1048736645) {
                        case 1048736645:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1493236782:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_8adc23[0] = new byte[]{-36, -38, -83, -47, -8, -106, -3, 66, -7, 77, 87, 80, -2, -22};
      _b_8adc23[1] = new byte[]{-100, 75, -120, 67, -29, 22, -121, -36, -10, -110, 110, -51, -8, 98, -124, -33, 119, -101, -42, -27, -33, -42, 56, 23};
      _b_8adc23[2] = new byte[]{-22, -43, -42, -3, -50, -98, -101, 96, -35};
      _b_8adc23[3] = new byte[]{-79, 94, 9, 11, -103, 10, 81};
      _b_8adc23[4] = new byte[]{-96, 14, 117, -83, -45};
      _b_8adc23[5] = new byte[]{66, 125, -86, -53, 37, 37};
   }

   private static MenuResolver _native_api_10(ChargesPlugin var0, Player var1, Product var2) {
      switch ((2073 * 2074 & 1) != 0 ? 2021854872 : 1660739831) {
         case 1660739831:
            return _jvm_bridge_17(
               _jvm_bridge_15(
                  new MenuResolver(),
                  new String(
                     new char[]{
                        (char)(4096 ^ 5137),
                        (char)('\ue9a1' ^ '\ued9a'),
                        (char)(30389 ^ 29323),
                        (char)(11454 ^ 10372),
                        (char)('裌' ^ '質'),
                        (char)(17896 ^ 16861),
                        (char)(26459 ^ 25446),
                        (char)(16955 ^ 18032)
                     }
                  ),
                  _jvm_bridge_14(var0, var1, var2)
               ),
               new String(new char[]{(char)(5946 ^ 4888), (char)('눮' ^ '또'), (char)('퇎' ^ '헼'), (char)(12061 ^ 11053), (char)('\ua87f' ^ '갿')}),
               _jvm_bridge_16(var2)
            );
         case 2021854872:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_11(ChargesPlugin var0, Player var1, Product var2) {
      switch ((4719 * 4720 & 1) != 0 ? 1442704144 : -570993853) {
         case -570993853:
            return String.join(new String(new char[]{(char)(18028 ^ 18022)}), _jvm_bridge_19(_jvm_bridge_18(var0), var1, var2));
         case 1442704144:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_12(ChargesPlugin var0, Player var1, Product var2) {
      return () -> _native_api_11(var0, var1, var2);
   }

   private static void _native_clinit_13() {
      _c_4ee8d2 = new String[6];
      _b_8adc23 = new byte[6][];
      _str_chunk_0();
      _sec_75d4be();
   }

   private static Supplier _jvm_bridge_14(ChargesPlugin var0, Player var1, Product var2) {
      return _lambda_bridge_3(var0, var1, var2);
   }

   private static MenuResolver _jvm_bridge_15(MenuResolver var0, String var1, Supplier var2) {
      return var0.put(var1, var2);
   }

   private static String _jvm_bridge_16(Product var0) {
      return var0.title();
   }

   private static MenuResolver _jvm_bridge_17(MenuResolver var0, String var1, String var2) {
      return var0.put(var1, var2);
   }

   private static ShopView _jvm_bridge_18(ChargesPlugin var0) {
      return var0.view();
   }

   private static List _jvm_bridge_19(ShopView var0, Player var1, Product var2) {
      return var0.priceBlock(var1, var2);
   }
}
