package rachid.gestion_locations_immeubles;

import rachid.gestion_locations_immeubles.JpaUtils.JPAUtil;

public class Main {

    public static void main(String[] args) {
        JPAUtil jpaUtil = new JPAUtil();
        jpaUtil.getEntityManagerFactory().createEntityManager();
    }
}
