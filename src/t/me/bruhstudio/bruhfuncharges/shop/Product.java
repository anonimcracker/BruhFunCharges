package t.me.bruhstudio.bruhfuncharges.shop;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public record Product(String id, String title, int slot, long price, int limit, Product.Amount amount, List<Product.Reward> rewards) {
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
   private static String[] _c_d741ac;
   private static byte[][] _b_3ba481;

   public boolean limited() {
      return this._native_api_16();
   }

   @Override
   public final String toString() {
      return this._native_api_17();
   }

   @Override
   public final int hashCode() {
      return this._native_api_18();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_19(var1);
   }

   public String id() {
      return this._native_api_20();
   }

   public String title() {
      return this._native_api_21();
   }

   public int slot() {
      return this._native_api_22();
   }

   public long price() {
      return this._native_api_23();
   }

   public int limit() {
      return this._native_api_24();
   }

   public Product.Amount amount() {
      return this._native_api_25();
   }

   public List<Product.Reward> rewards() {
      return this._native_api_26();
   }

   private static void _sec_c3f8db() {
   }

   static {
      _native_clinit_27();
   }

   private static String _str_7f5edd(int var0, int var1) {
      String var2 = _c_d741ac[var0];
      switch (var2 != null ? -1253255796 : -817801685) {
         case -1253255796:
            return var2;
         case -817801685:
            byte[] var3 = _b_3ba481[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               77,
               42,
               120,
               -38,
               -57,
               -90,
               -31,
               54,
               6,
               28,
               -115,
               65,
               -1,
               -53,
               -114,
               -37,
               5,
               82,
               -78,
               39,
               -37,
               -27,
               -71,
               -17,
               29,
               -84,
               -122,
               2,
               -98,
               -28,
               -43,
               -47
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -896165384 : 846971407) {
                  case -896165384:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (858484432) {
                        case 858484432:
                           continue;
                        default:
                           throw null;
                     }
                  case 846971407:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d741ac[var0] = var7;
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
      _b_3ba481[0] = new byte[]{16, -48, -74, -118, -39, 73, 36, 106, 20, -67, 78, 16, -8, 32};
      _b_3ba481[1] = new byte[]{-8, -58, -110, 24, 106, 78, 95, -12, -77, -27, 118, -115, 86, 47, 100, 9, -2, -71, 77, -27, 108, 29, 85, 33};
      _b_3ba481[2] = new byte[]{94, 35, -62, -90, -105, -67, 77, 72, 72};
      _b_3ba481[3] = new byte[]{-46, -16, 19, 80, 23, 113, -119};
      _b_3ba481[4] = new byte[]{-109, -48, 110, -10, 13};
      _b_3ba481[5] = new byte[]{100, -22, -80, -112, -18, 103};
   }

   private boolean _native_api_16() {
      switch ((6725 * 6726 & 1) != 0 ? 341606451 : 1895596013) {
         case 341606451:
            throw null;
         case 1895596013:
            return ((switch (this.limit > 0 ? -1830166187 : -516541824) {
               case -1830166187 -> {
                  yield (131233817 ^ -131233816) + ((131233817 & -131233816) << 1);
                  switch (1871997244) {
                     case 1871997244:
                     default:
                        throw null;
                  }
               }
               case -516541824 -> -66628749 + 66628749;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private String _native_api_17() {
      switch ((7568 * 7569 & 1) != 0 ? -1804352239 : 2029002447) {
         case -1804352239:
            throw null;
         case 2029002447:
            return _jvm_bridge_28(this);
         default:
            throw null;
      }
   }

   private int _native_api_18() {
      switch ((7432 * 7433 & 1) != 0 ? 654049420 : 1401111499) {
         case 654049420:
            throw null;
         case 1401111499:
            return _jvm_bridge_29(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_19(Object var1) {
      switch ((2287 * 2288 & 1) != 0 ? -1284090977 : -828001429) {
         case -1284090977:
            throw null;
         case -828001429:
            return _jvm_bridge_30(this, var1);
         default:
            throw null;
      }
   }

   private String _native_api_20() {
      switch ((6964 * 6965 & 1) != 0 ? -135452460 : -228000895) {
         case -228000895:
            return this.id;
         case -135452460:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_21() {
      switch ((5093 * 5094 & 1) != 0 ? 221057328 : -1305897954) {
         case -1305897954:
            return this.title;
         case 221057328:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_22() {
      switch ((4392 * 4393 & 1) != 0 ? -88273446 : -1354300183) {
         case -1354300183:
            return this.slot;
         case -88273446:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_23() {
      switch ((9669 * 9670 & 1) != 0 ? 855893789 : 1769198309) {
         case 855893789:
            throw null;
         case 1769198309:
            return this.price;
         default:
            throw null;
      }
   }

   private int _native_api_24() {
      switch ((3314 * 3315 & 1) != 0 ? -1085357052 : 796656998) {
         case -1085357052:
            throw null;
         case 796656998:
            return this.limit;
         default:
            throw null;
      }
   }

   private Product.Amount _native_api_25() {
      switch ((7512 * 7513 & 1) != 0 ? -1047389419 : 1794929466) {
         case -1047389419:
            throw null;
         case 1794929466:
            return this.amount;
         default:
            throw null;
      }
   }

   private List<Product.Reward> _native_api_26() {
      switch ((7912 * 7913 & 1) != 0 ? -57695981 : -2100879945) {
         case -2100879945:
            return this.rewards;
         case -57695981:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_27() {
      _c_d741ac = new String[6];
      _b_3ba481 = new byte[6][];
      _str_chunk_0();
      _sec_c3f8db();
   }

   private static String _jvm_bridge_28(Product var0) {
      return ("Product[id=" + (var0).id() + ", title=" + (var0).title() + ", slot=" + (var0).slot() + ", price=" + (var0).price() + ", limit=" + (var0).limit() + ", amount=" + (var0).amount() + ", rewards=" + (var0).rewards() + "]");
   }

   private static int _jvm_bridge_29(Product var0) {
      return java.util.Objects.hash((var0).id(), (var0).title(), (var0).slot(), (var0).price(), (var0).limit(), (var0).amount(), (var0).rewards());
   }

   private static boolean _jvm_bridge_30(Product var0, Object var1) {
      return ((var1) instanceof Product _o && java.util.Objects.equals((var0).id(), _o.id()) && java.util.Objects.equals((var0).title(), _o.title()) && java.util.Objects.equals((var0).slot(), _o.slot()) && java.util.Objects.equals((var0).price(), _o.price()) && java.util.Objects.equals((var0).limit(), _o.limit()) && java.util.Objects.equals((var0).amount(), _o.amount()) && java.util.Objects.equals((var0).rewards(), _o.rewards()));
   }

   public static record Amount(int min, int max, String unit) {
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
      private static String[] _c_942fa5;
      private static byte[][] _b_a74b11;

      public boolean ranged() {
         return this._native_api_12();
      }

      @Override
      public final String toString() {
         return this._native_api_13();
      }

      @Override
      public final int hashCode() {
         return this._native_api_14();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_15(var1);
      }

      public int min() {
         return this._native_api_16();
      }

      public int max() {
         return this._native_api_17();
      }

      public String unit() {
         return this._native_api_18();
      }

      private static void _sec_20ad9e() {
      }

      static {
         _native_clinit_19();
      }

      private static String _str_caf16(int var0, int var1) {
         String var2 = _c_942fa5[var0];
         switch (var2 != null ? -379800045 : -1021204288) {
            case -1021204288:
               byte[] var3 = _b_a74b11[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -54,
                  23,
                  63,
                  -27,
                  91,
                  85,
                  14,
                  121,
                  -47,
                  113,
                  -9,
                  -77,
                  48,
                  78,
                  -101,
                  90,
                  -50,
                  -55,
                  107,
                  -72,
                  -105,
                  -91,
                  36,
                  100,
                  -73,
                  -29,
                  -111,
                  -22,
                  1,
                  73,
                  -72,
                  -25
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 367520975 : -43834521) {
                     case -43834521:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_942fa5[var0] = var7;
                        return var7;
                     case 367520975:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1504985325) {
                           case -1504985325:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case -379800045:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_a74b11[0] = new byte[]{-99, -56, -60, -53, 79, -97, -2, 91, -55, -11, 1, -100, 61, -128};
         _b_a74b11[1] = new byte[]{120, -14, -26, 89, -15, -76, -125, -59, 99, -127, 63, 1, -98, -93, 66, -10, 50, 43, -89, 4, 39, 84, -5, -44};
         _b_a74b11[2] = new byte[]{-72, -46, -72, -25, 106, -126, -97, 121, -2};
         _b_a74b11[3] = new byte[]{-88, 16, 101, 17, 118, 95, 87};
         _b_a74b11[4] = new byte[]{-110, 23, 26, -73, 23};
         _b_a74b11[5] = new byte[]{97, -115, -59, -47, -16, -50};
      }

      private boolean _native_api_12() {
         switch ((2643 * 2644 & 1) != 0 ? -890303895 : -902502064) {
            case -902502064:
               return ((switch (this.min != this.max ? 1837660222 : 1252201565) {
                  case 1252201565 -> (175891299 ^ -175891299) + ((175891299 & -175891299) << 1);
                  case 1837660222 -> {
                     yield -162286397 + 162286398;
                     switch (1755473707) {
                        case 1755473707:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               }) != 0);
            case -890303895:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_13() {
         switch ((4041 * 4042 & 1) != 0 ? 1259156429 : 862476759) {
            case 862476759:
               return _jvm_bridge_20(this);
            case 1259156429:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((9295 * 9296 & 1) != 0 ? 512095888 : 739036057) {
            case 512095888:
               throw null;
            case 739036057:
               return _jvm_bridge_21(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_15(Object var1) {
         switch ((1462 * 1463 & 1) != 0 ? -483061239 : -1005402468) {
            case -1005402468:
               return _jvm_bridge_22(this, var1);
            case -483061239:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_16() {
         switch ((5290 * 5291 & 1) != 0 ? 1668173038 : 1360348765) {
            case 1360348765:
               return this.min;
            case 1668173038:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_17() {
         switch ((458 * 459 & 1) != 0 ? -832602200 : 941106728) {
            case -832602200:
               throw null;
            case 941106728:
               return this.max;
            default:
               throw null;
         }
      }

      private String _native_api_18() {
         switch ((8238 * 8239 & 1) != 0 ? -1850611494 : 1956845098) {
            case -1850611494:
               throw null;
            case 1956845098:
               return this.unit;
            default:
               throw null;
         }
      }

      private static void _native_clinit_19() {
         _c_942fa5 = new String[6];
         _b_a74b11 = new byte[6][];
         _str_chunk_0();
         _sec_20ad9e();
      }

      private static String _jvm_bridge_20(Product.Amount var0) {
         return ("Product.Amount[min=" + (var0).min() + ", max=" + (var0).max() + ", unit=" + (var0).unit() + "]");
      }

      private static int _jvm_bridge_21(Product.Amount var0) {
         return java.util.Objects.hash((var0).min(), (var0).max(), (var0).unit());
      }

      private static boolean _jvm_bridge_22(Product.Amount var0, Object var1) {
         return ((var1) instanceof Product.Amount _o && java.util.Objects.equals((var0).min(), _o.min()) && java.util.Objects.equals((var0).max(), _o.max()) && java.util.Objects.equals((var0).unit(), _o.unit()));
      }
   }

   public static record EnchantRoll(int min, int max, int chance) {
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
      private static String[] _c_585a03;
      private static byte[][] _b_b485fd;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public int min() {
         return this._native_api_14();
      }

      public int max() {
         return this._native_api_15();
      }

      public int chance() {
         return this._native_api_16();
      }

      private static void _sec_2b588b() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_e1a747(int var0, int var1) {
         String var2 = _c_585a03[var0];
         switch (var2 != null ? -2071725189 : -1469813451) {
            case -2071725189:
               return var2;
            case -1469813451:
               byte[] var3 = _b_b485fd[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  107, 98, 1, 49, 123, -84, 88, 29, -66, -76, 82, 57, -18, -25, 41, 115, -89, 26, 90, 42, -121, 88, 66, 93, -3, 61, -76, 112, -68, -58, 47, -38
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1713416015 : 2115433915) {
                     case -1713416015:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1899954873) {
                           case 1899954873:
                              continue;
                           default:
                              throw null;
                        }
                     case 2115433915:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_585a03[var0] = var7;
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
         _b_b485fd[0] = new byte[]{82, -125, -94, 36, 1, 88, -16, 4, -56, 14, -4, 45, -115, 23};
         _b_b485fd[1] = new byte[]{26, 74, -122, -74, 18, -128, -117, -102, -49, -119, -60, -80, -125, -57, -82, -28, -104, 53, -56, -83, -12, 100, -61, -42};
         _b_b485fd[2] = new byte[]{42, -41, -39, 8, 121, 11, -106, 38, -94};
         _b_b485fd[3] = new byte[]{120, -53, 7, -2, 39, 8, 93};
         _b_b485fd[4] = new byte[]{-36, 34, 120, 88, -40};
         _b_b485fd[5] = new byte[]{-92, 42, -92, 62, -76, -27};
      }

      private String _native_api_11() {
         switch ((8839 * 8840 & 1) != 0 ? 288713504 : 1110339816) {
            case 288713504:
               throw null;
            case 1110339816:
               return _jvm_bridge_18(this);
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((6477 * 6478 & 1) != 0 ? 814243666 : 599835898) {
            case 599835898:
               return _jvm_bridge_19(this);
            case 814243666:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((3386 * 3387 & 1) != 0 ? -1758419585 : 1634000696) {
            case -1758419585:
               throw null;
            case 1634000696:
               return _jvm_bridge_20(this, var1);
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((533 * 534 & 1) != 0 ? 638302242 : -1091868503) {
            case -1091868503:
               return this.min;
            case 638302242:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_15() {
         switch ((3683 * 3684 & 1) != 0 ? 1354100468 : 1938374518) {
            case 1354100468:
               throw null;
            case 1938374518:
               return this.max;
            default:
               throw null;
         }
      }

      private int _native_api_16() {
         switch ((9735 * 9736 & 1) != 0 ? 1472585742 : -638773018) {
            case -638773018:
               return this.chance;
            case 1472585742:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_585a03 = new String[6];
         _b_b485fd = new byte[6][];
         _str_chunk_0();
         _sec_2b588b();
      }

      private static String _jvm_bridge_18(Product.EnchantRoll var0) {
         return ("Product.EnchantRoll[min=" + (var0).min() + ", max=" + (var0).max() + ", chance=" + (var0).chance() + "]");
      }

      private static int _jvm_bridge_19(Product.EnchantRoll var0) {
         return java.util.Objects.hash((var0).min(), (var0).max(), (var0).chance());
      }

      private static boolean _jvm_bridge_20(Product.EnchantRoll var0, Object var1) {
         return ((var1) instanceof Product.EnchantRoll _o && java.util.Objects.equals((var0).min(), _o.min()) && java.util.Objects.equals((var0).max(), _o.max()) && java.util.Objects.equals((var0).chance(), _o.chance()));
      }
   }

   public static record Gear(List<String> materials, Map<String, Product.EnchantRoll> enchants) {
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
      private static String[] _c_59dada;
      private static byte[][] _b_10532f;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public List<String> materials() {
         return this._native_api_13();
      }

      public Map<String, Product.EnchantRoll> enchants() {
         return this._native_api_14();
      }

      private static void _sec_e7729f() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_fd8ef4(int var0, int var1) {
         String var2 = _c_59dada[var0];
         switch (var2 != null ? 502274909 : 1864610464) {
            case 502274909:
               return var2;
            case 1864610464:
               byte[] var3 = _b_10532f[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  120,
                  -28,
                  -61,
                  43,
                  -24,
                  -67,
                  35,
                  -104,
                  38,
                  116,
                  96,
                  -110,
                  -71,
                  -58,
                  69,
                  92,
                  70,
                  -120,
                  95,
                  -36,
                  71,
                  34,
                  102,
                  -53,
                  23,
                  41,
                  101,
                  -116,
                  0,
                  84,
                  -74,
                  -56
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 89918698 : -855525778) {
                     case -855525778:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_59dada[var0] = var7;
                        return var7;
                     case 89918698:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1753573353) {
                           case 1753573353:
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
         _b_10532f[0] = new byte[]{62, -5, 12, 5, -19, -73, -25, -70, 47, 48, -94, -67, -91, -56};
         _b_10532f[1] = new byte[]{14, -79, 23, -105, -122, -20, -93, 36, 80, 52, -91, 32, -45, -101, -111, -16, 126, -38, -98, 96, 51, 99, -76, 123};
         _b_10532f[2] = new byte[]{120, -9, 118, 41, -85, -68, -128, -104, 123};
         _b_10532f[3] = new byte[]{35, -118, -88, -33, -4, -34, 75};
         _b_10532f[4] = new byte[]{8, -33, -42, 121, -116};
         _b_10532f[5] = new byte[]{-107, -128, 9, 31, 5, -40};
      }

      private String _native_api_10() {
         switch ((6536 * 6537 & 1) != 0 ? -1247908995 : -998823940) {
            case -1247908995:
               throw null;
            case -998823940:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((6812 * 6813 & 1) != 0 ? 837294118 : -159383907) {
            case -159383907:
               return _jvm_bridge_17(this);
            case 837294118:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((8025 * 8026 & 1) != 0 ? -910308601 : 1550942418) {
            case -910308601:
               throw null;
            case 1550942418:
               return _jvm_bridge_18(this, var1);
            default:
               throw null;
         }
      }

      private List<String> _native_api_13() {
         switch ((8345 * 8346 & 1) != 0 ? -524636789 : 152499885) {
            case -524636789:
               throw null;
            case 152499885:
               return this.materials;
            default:
               throw null;
         }
      }

      private Map<String, Product.EnchantRoll> _native_api_14() {
         switch ((6458 * 6459 & 1) != 0 ? -1540445817 : -289374718) {
            case -1540445817:
               throw null;
            case -289374718:
               return this.enchants;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_59dada = new String[6];
         _b_10532f = new byte[6][];
         _str_chunk_0();
         _sec_e7729f();
      }

      private static String _jvm_bridge_16(Product.Gear var0) {
         return ("Product.Gear[materials=" + (var0).materials() + ", enchants=" + (var0).enchants() + "]");
      }

      private static int _jvm_bridge_17(Product.Gear var0) {
         return java.util.Objects.hash((var0).materials(), (var0).enchants());
      }

      private static boolean _jvm_bridge_18(Product.Gear var0, Object var1) {
         return ((var1) instanceof Product.Gear _o && java.util.Objects.equals((var0).materials(), _o.materials()) && java.util.Objects.equals((var0).enchants(), _o.enchants()));
      }
   }

   public static record Reward(int weight, List<String> commands, Product.Gear gear) {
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
      private static String[] _c_d4e216;
      private static byte[][] _b_cbe8e9;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public int weight() {
         return this._native_api_14();
      }

      public List<String> commands() {
         return this._native_api_15();
      }

      public Product.Gear gear() {
         return this._native_api_16();
      }

      private static void _sec_21f2a0() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_127d09(int var0, int var1) {
         String var2 = _c_d4e216[var0];
         switch (var2 != null ? 1747411661 : 317551697) {
            case 317551697:
               byte[] var3 = _b_cbe8e9[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  57,
                  -68,
                  70,
                  -120,
                  -19,
                  23,
                  -87,
                  98,
                  -78,
                  106,
                  -113,
                  10,
                  -113,
                  75,
                  -6,
                  -112,
                  -55,
                  -58,
                  -15,
                  -79,
                  -56,
                  4,
                  89,
                  -52,
                  -49,
                  61,
                  91,
                  78,
                  38,
                  -116,
                  0,
                  50
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 295781000 : 1552264275) {
                     case 295781000:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-806525388) {
                           case -806525388:
                              continue;
                           default:
                              throw null;
                        }
                     case 1552264275:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_d4e216[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1747411661:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_cbe8e9[0] = new byte[]{88, -66, -39, -7, -49, 0, 61, 31, -100, 51, 29, 122, -76, 88};
         _b_cbe8e9[1] = new byte[]{-36, -84, -13, 107, 16, 3, 72, -127, 87, 111, 43, -25, 118, 83, 79, 99, 98, -47, 81, 82, 47, 0, -22, 35};
         _b_cbe8e9[2] = new byte[]{110, 72, -83, -43, -7, -15, 84, 61, -72};
         _b_cbe8e9[3] = new byte[]{121, -10, 112, 35, -30, 80, -100};
         _b_cbe8e9[4] = new byte[]{63, 6, 15, -123, -1};
         _b_cbe8e9[5] = new byte[]{-59, -107, -47, -29, 17, 63};
      }

      private String _native_api_11() {
         switch ((3782 * 3783 & 1) != 0 ? -12770173 : -1510727112) {
            case -1510727112:
               return _jvm_bridge_18(this);
            case -12770173:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((7662 * 7663 & 1) != 0 ? -656350425 : -1453230016) {
            case -1453230016:
               return _jvm_bridge_19(this);
            case -656350425:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((1990 * 1991 & 1) != 0 ? -1097025709 : -1602650169) {
            case -1602650169:
               return _jvm_bridge_20(this, var1);
            case -1097025709:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((4036 * 4037 & 1) != 0 ? 1770899541 : 510418115) {
            case 510418115:
               return this.weight;
            case 1770899541:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_15() {
         switch ((9 * 10 & 1) != 0 ? 1267971032 : -532723974) {
            case -532723974:
               return this.commands;
            case 1267971032:
               throw null;
            default:
               throw null;
         }
      }

      private Product.Gear _native_api_16() {
         switch ((1003 * 1004 & 1) != 0 ? -459455658 : -961478068) {
            case -961478068:
               return this.gear;
            case -459455658:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_d4e216 = new String[6];
         _b_cbe8e9 = new byte[6][];
         _str_chunk_0();
         _sec_21f2a0();
      }

      private static String _jvm_bridge_18(Product.Reward var0) {
         return ("Product.Reward[weight=" + (var0).weight() + ", commands=" + (var0).commands() + ", gear=" + (var0).gear() + "]");
      }

      private static int _jvm_bridge_19(Product.Reward var0) {
         return java.util.Objects.hash((var0).weight(), (var0).commands(), (var0).gear());
      }

      private static boolean _jvm_bridge_20(Product.Reward var0, Object var1) {
         return ((var1) instanceof Product.Reward _o && java.util.Objects.equals((var0).weight(), _o.weight()) && java.util.Objects.equals((var0).commands(), _o.commands()) && java.util.Objects.equals((var0).gear(), _o.gear()));
      }
   }
}
