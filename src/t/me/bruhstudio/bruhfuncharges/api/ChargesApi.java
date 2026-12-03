package t.me.bruhstudio.bruhfuncharges.api;

import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.Nullable;

public interface ChargesApi {
   @Nullable
   static ChargesApi get() {
      return (ChargesApi)Bukkit.getServicesManager().load(ChargesApi.class);
   }

   long balance(UUID var1);

   boolean canAfford(UUID var1, long var2);

   void give(UUID var1, long var2, String var4);

   void give(UUID var1, long var2, String var4, long var5);

   boolean take(UUID var1, long var2, String var4);

   void set(UUID var1, long var2);

   List<ChargeEntry> history(UUID var1, int var2);

   List<ChargeBurn> upcomingBurns(UUID var1, int var2);

   @Nullable
   ChargeBurn nextExpiry(UUID var1);

   int purchased(UUID var1, String var2);

   int purchasedTotal(UUID var1);

   void resetPurchases(@Nullable UUID var1);
}
