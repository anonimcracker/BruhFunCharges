package t.me.bruhstudio.bruhfuncharges;

import java.nio.charset.StandardCharsets;
import t.me.bruhstudio.bruhfuncharges.settings.SettingsAccess;
import t.me.bruhstudio.bruhfuncharges.settings.SettingsMenus;

public final class SettingsReloadBinding {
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
   private static boolean refreshing;
   private static String[] _c_c46935;
   private static byte[][] _b_2d7058;

   private SettingsReloadBinding() {
   }

   public static void install(ChargesPlugin var0) {
      _native_api_12(var0);
   }

   private static void refresh(ChargesPlugin var0) {
      _native_api_13(var0);
   }

   private static Runnable _lambda_bridge_4(ChargesPlugin var0) {
      return _jvm_bridge_15(var0);
   }

   private static void _sec_860e8e() {
   }

   static {
      _native_clinit_16();
   }

   private static boolean _f_63ee1c() {
      return refreshing;
   }

   private static String _str_a74f06(int var0, int var1) {
      String var2 = _c_c46935[var0];
      switch (var2 != null ? -473815879 : 1561369754) {
         case -473815879:
            return var2;
         case 1561369754:
            byte[] var3 = _b_2d7058[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               99, -117, -54, 20, 42, 5, 94, 84, 126, 61, 87, 117, -58, 99, 115, -41, -51, 105, 11, 37, 12, 19, 62, 120, 48, -97, -128, -43, -20, 34, -35, 9
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2061500856 : -1267306485) {
                  case -2061500856:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2040995514) {
                        case 2040995514:
                           continue;
                        default:
                           throw null;
                     }
                  case -1267306485:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_c46935[var0] = var7;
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
      _b_2d7058[0] = new byte[]{52, -73, -15, 52, 62, 44, 110, 120, 102, 90, 97, 84, -53, 78};
      _b_2d7058[1] = new byte[]{-109, 4, -43, -90, -62, -114, 21, -26, -114, -89, 89, -55, 42, -28, 108, 117, 115, -31, 1, -105, -2, -120, 39, -58};
      _b_2d7058[2] = new byte[]{2, -52, -117, 24, 8, 80, 9, 90, 66};
      _b_2d7058[3] = new byte[]{63, 6, 84, -18, 57, -123, -61};
      _b_2d7058[4] = new byte[]{-8, -105, 43, 72, -91};
      _b_2d7058[5] = new byte[]{53, 3, -9, 46, 124, -116};
   }

   private static void _native_api_12(ChargesPlugin var0) {
      switch ((9095 * 9096 & 1) != 0 ? 583604644 : 615340186) {
         case 583604644:
            throw null;
         case 615340186:
            switch (_jvm_bridge_17(var0) ? -1275459871 : -1610143234) {
               case -1275459871:
                  _jvm_bridge_19(_jvm_bridge_18(var0));
               case -1610143234:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void _native_api_13(ChargesPlugin var0) {
      if ((9214 * 9215 & 1) != 0) {
         throw null;
      } else {
         if (!_jvm_bridge_20()) {
            refreshing = (((16359797 ^ -16359796) + ((16359797 & -16359796) << 1)) != 0);
            boolean var5 = false /* VF: Semaphore variable */;

            try {
               var5 = true;
               _jvm_bridge_21();
               _jvm_bridge_22(var0);
               var5 = false;
            } catch (Exception var6) {
               throw new IllegalStateException(
                  new String(
                     new char[]{
                        (char)(23648 ^ 22621),
                        (char)(14559 ^ 15594),
                        (char)(11954 ^ 11922),
                        (char)('ꯑ' ^ '꿮'),
                        (char)(14338 ^ 15415),
                        (char)(24803 ^ 25763),
                        (char)(28993 ^ 30068),
                        (char)('襼' ^ '赋'),
                        (char)(19390 ^ 20366),
                        (char)(16912 ^ 17955),
                        (char)(5753 ^ 4665),
                        (char)('짝' ^ '춞'),
                        (char)(7128 ^ 8174),
                        (char)('냞' ^ '듫'),
                        (char)('\ue010' ^ '\ue42d'),
                        (char)(14730 ^ 15809),
                        (char)('\ue4b4' ^ '\ue494'),
                        (char)('鰼' ^ '頁'),
                        (char)('\ud87c' ^ '\udc4c'),
                        (char)(5387 ^ 4426),
                        (char)(18449 ^ 19539),
                        (char)('詞' ^ '踞'),
                        (char)(24358 ^ 23320),
                        (char)('\udddb' ^ '\ud9e2'),
                        (char)('遄' ^ '鑾'),
                        (char)('퉈' ^ '홰'),
                        (char)(22659 ^ 22691),
                        (char)(17464 ^ 17498),
                        (char)('높' ^ '뇠'),
                        (char)('裮' ^ '袛'),
                        (char)(8984 ^ 9072),
                        (char)(23805 ^ 23707),
                        (char)(7450 ^ 7535),
                        (char)(31364 ^ 31466),
                        (char)(30264 ^ 30299),
                        (char)(6972 ^ 6996),
                        (char)(24138 ^ 24107),
                        (char)(21182 ^ 21196),
                        (char)(11819 ^ 11852),
                        (char)('펣' ^ '폆'),
                        (char)(26634 ^ 26745)
                     }
                  ),
                  var6
               );
            } finally {
               if (var5) {
                  refreshing = (((206676997 ^ -206676997) + ((206676997 & -206676997) << 1)) != 0);
               }
            }

            refreshing = (((11900811 ^ -11900811) + ((11900811 & -11900811) << 1)) != 0);
         }
      }
   }

   private static void _native_api_14(ChargesPlugin var0) {
      switch ((2619 * 2620 & 1) != 0 ? -307146446 : 1688084505) {
         case -307146446:
            throw null;
         case 1688084505:
            _jvm_bridge_23(var0);
            return;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_15(ChargesPlugin var0) {
      return () -> _native_api_14(var0);
   }

   private static void _native_clinit_16() {
      _c_c46935 = new String[6];
      _b_2d7058 = new byte[6][];
      _str_chunk_0();
      _sec_860e8e();
   }

   private static boolean _jvm_bridge_17(ChargesPlugin var0) {
      return var0.isEnabled();
   }

   private static Runnable _jvm_bridge_18(ChargesPlugin var0) {
      return _lambda_bridge_4(var0);
   }

   private static void _jvm_bridge_19(Runnable var0) {
      SettingsAccess.onReload(var0);
   }

   private static boolean _jvm_bridge_20() {
      return _f_63ee1c();
   }

   private static void _jvm_bridge_21() {
      SettingsMenus.refresh();
   }

   private static void _jvm_bridge_22(ChargesPlugin var0) {
      var0.reloadAll();
   }

   private static void _jvm_bridge_23(ChargesPlugin var0) {
      refresh(var0);
   }
}
