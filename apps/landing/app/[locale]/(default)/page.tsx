import { Button } from '@heroui/react';
import { getTranslations } from 'next-intl/server';

const Home = async () => {
  const t = await getTranslations();

  return (
    <main>
      <Button>
        {t('button.explore_properties')}
      </Button>
    </main>
  );
};

export default Home;
