package t.me.bruhstudio.bruhfuncharges.db;

import java.nio.charset.StandardCharsets;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

final class ChargesServiceSql {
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
   private final ChargesService owner;
   private static String[] _c_12d355;
   private static byte[][] _b_297346;

   ChargesServiceSql(ChargesService var1) {
      this.owner = var1;
   }

   <T> T query(String var1, ChargesService.Reader<T> var2, T var3, Object... var4) {
      return this._native_api_11(var1, var2, (T)var3, var4);
   }

   void update(String var1, Object... var2) {
      this._native_api_12(var1, var2);
   }

   static void bind(PreparedStatement var0, Object[] var1) throws SQLException {
      _native_api_13(var0, var1);
   }

   static IllegalStateException fail(SQLException var0) {
      return _native_api_14(var0);
   }

   private static void _sec_bfafca() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_bb513b(int var0, int var1) {
      String var2 = _c_12d355[var0];
      switch (var2 != null ? -101866472 : -1757577712) {
         case -1757577712:
            byte[] var3 = _b_297346[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -91,
               49,
               -3,
               -75,
               74,
               -120,
               -97,
               -60,
               -30,
               95,
               73,
               56,
               90,
               -78,
               -128,
               -62,
               -12,
               110,
               -15,
               -19,
               75,
               0,
               -104,
               -112,
               55,
               -51,
               -116,
               58,
               37,
               104,
               -23,
               3
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -705615800 : 1836292446) {
                  case -705615800:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (826931437) {
                        case 826931437:
                           continue;
                        default:
                           throw null;
                     }
                  case 1836292446:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_12d355[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -101866472:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_297346[0] = new byte[]{93, 78, 66, -123, -15, -30, 43, -8, 85, 123, -5, 9, -8, -36};
      _b_297346[1] = new byte[]{48, -99, 105, 23, -57, 32, 95, 102, 119, -26, -52, -108, -45, 22, 20, 112, 47, -59, 112, 79, -36, -72, 10, 62};
      _b_297346[2] = new byte[]{40, -125, 53, -87, -124, 40, 65, -38, 50};
      _b_297346[3] = new byte[]{4, -56, -24, 95, -92, 124, -119};
      _b_297346[4] = new byte[]{-43, 108, -107, -7, 46};
      _b_297346[5] = new byte[]{47, -58, 75, -97, -64, 126};
   }

   private <T> T _native_api_11(String var1, ChargesService.Reader<T> var2, T var3, Object[] var4) {
      if ((1549 * 1550 & 1) != 0) {
         throw null;
      } else {
         try {
            Object var7;
            try (PreparedStatement var5 = this.owner.db.prepareStatement(var1)) {
               _jvm_bridge_16(var5, var4);

               try (ResultSet var6 = var5.executeQuery()) {
                  var7 = var6.next() ? var2.read(var6) : var3;
               }
            }

            return (T)var7;
         } catch (SQLException var13) {
            throw _jvm_bridge_17(var13);
         }
      }
   }

   private void _native_api_12(String var1, Object[] var2) {
      if ((387 * 388 & 1) != 0) {
         throw null;
      } else {
         try {
            try (PreparedStatement var3 = this.owner.db.prepareStatement(var1)) {
               _jvm_bridge_18(var3, var2);
               var3.executeUpdate();
            }
         } catch (SQLException var8) {
            throw _jvm_bridge_19(var8);
         }
      }
   }

   private static void _native_api_13(PreparedStatement var0, Object[] var1) {
      switch ((2851 * 2852 & 1) != 0 ? 1524911337 : -1818963683) {
         case -1818963683:
            int var2 = (188983463 ^ -188983463) + ((188983463 & -188983463) << 1);

            while (true) {
               switch (var2 < var1.length ? -1589392432 : 1419076395) {
                  case -1589392432:
                     var0.setObject(var2 + -158229225 + 158229226, var1[var2]);
                     var2++;
                     switch (-789708248) {
                        case -789708248:
                           continue;
                        default:
                           throw null;
                     }
                  case 1419076395:
                     return;
                  default:
                     throw null;
               }
            }
         case 1524911337:
            throw null;
         default:
            throw null;
      }
   }

   private static IllegalStateException _native_api_14(SQLException var0) {
      switch ((7051 * 7052 & 1) != 0 ? 1961225773 : 1945484102) {
         case 1945484102:
            String var1 = var0.getMessage();
            return new IllegalStateException(
               new String(
                     new char[]{
                        (char)(10097 ^ 9039),
                        (char)(14729 ^ 15809),
                        (char)('얳' ^ '솋'),
                        (char)(9066 ^ 10075),
                        (char)(32193 ^ 31227),
                        (char)('쯟' ^ '쿯'),
                        (char)(31303 ^ 31335),
                        (char)('\ue36b' ^ '\ue75a'),
                        (char)(27495 ^ 28503),
                        (char)(16208 ^ 15207),
                        (char)('譚' ^ '輑'),
                        (char)(29520 ^ 29552),
                        (char)('针' ^ '郏'),
                        (char)(16808 ^ 17816),
                        (char)('쀺' ^ '쑺'),
                        (char)('ꔏ' ^ 'ꄻ'),
                        (char)('\ueba7' ^ '\uef91'),
                        (char)('\ue988' ^ '\uedbd'),
                        (char)('켆' ^ '쬿'),
                        (char)(31134 ^ 31140),
                        (char)('鯖' ^ '鯶')
                     }
                  )
                  + var1,
               var0
            );
         case 1961225773:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_12d355 = new String[6];
      _b_297346 = new byte[6][];
      _str_chunk_0();
      _sec_bfafca();
   }

   private static void _jvm_bridge_16(PreparedStatement var0, Object[] var1) {
      bind(var0, var1);
   }

   private static IllegalStateException _jvm_bridge_17(SQLException var0) {
      return fail(var0);
   }

   private static void _jvm_bridge_18(PreparedStatement var0, Object[] var1) {
      bind(var0, var1);
   }

   private static IllegalStateException _jvm_bridge_19(SQLException var0) {
      return fail(var0);
   }
}
