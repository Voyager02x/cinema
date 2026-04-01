<template>
  <div class="welcome-page">
    <div class="content-card">
      <div class="floating-title">
        <h1>欢迎回来</h1>
        <div class="time-display">
          <span class="date">{{ currentDate }}</span>
          <span class="time">{{ currentTime }}</span>
        </div>
        <div class="decorative-line"></div>
      </div>

      <div class="feature-grid">
        <div class="feature-item">
          <div class="icon-box">
            <div class="wave-animation"></div>
            <i class="fas fa-rocket"></i>
          </div>
        </div>
        <div class="feature-item">
          <div class="icon-box">
            <div class="wave-animation"></div>
            <i class="fas fa-palette"></i>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount } from 'vue'

const currentTime = ref('')
const currentDate = ref('')

const updateTime = () => {
  const now = new Date()
  currentTime.value = now.toLocaleTimeString('zh-CN', { hour12: false })
  currentDate.value = now.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    weekday: 'long'
  })
}

let timer
onMounted(() => {
  updateTime()
  timer = setInterval(updateTime, 1000)
})

onBeforeUnmount(() => {
  clearInterval(timer)
})
</script>

<style lang="scss" scoped>
.welcome-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 2rem;
}

.content-card {
  background: rgba(255, 255, 255, 0.95);
  border-radius: 1.5rem;
  padding: 3rem;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  max-width: 800px;
  width: 90%;
  animation: cardEntrance 0.8s ease-out;
}

.floating-title {
  text-align: center;
  margin-bottom: 2.5rem;
  h1 {
    font-size: 2.5rem;
    color: #2c3e50;
    margin-bottom: 1rem;
    font-weight: 300;
    animation: float 3s ease-in-out infinite;
  }
}

.decorative-line {
  width: 60px;
  height: 3px;
  background: #8a7fff;
  margin: 0 auto;
  border-radius: 2px;
}

.feature-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
  gap: 2rem;
}

.feature-item {
  text-align: center;
  padding: 1.5rem;
  h3 {
    color: #4a5568;
    font-weight: 400;
    margin-top: 1rem;
  }
}

.icon-box {
  width: 80px;
  height: 80px;
  background: #f8f9fa;
  border-radius: 50%;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  transition: transform 0.3s ease;

  i {
    font-size: 1.8rem;
    color: #8a7fff;
    position: relative;
    z-index: 1;
  }

  &:hover {
    transform: translateY(-5px);
  }
}

.wave-animation {
  position: absolute;
  width: 100%;
  height: 100%;
  background: rgba(138, 127, 255, 0.1);
  border-radius: 50%;
  animation: wave 2s infinite linear;
}

@keyframes cardEntrance {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes float {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-8px); }
}

@keyframes wave {
  0% { transform: scale(1); opacity: 1; }
  100% { transform: scale(1.8); opacity: 0; }
}

@media (max-width: 768px) {
  .content-card {
    padding: 2rem;
  }

  h1 {
    font-size: 2rem !important;
  }
}

.floating-title {
  position: relative;

  .time-display {
    margin: 1rem 0;
    display: flex;
    flex-direction: column;
    gap: 0.5rem;

    .date {
      font-size: 1.1rem;
      color: #718096;
      letter-spacing: 0.05em;
    }

    .time {
      font-size: 2rem;
      font-weight: 300;
      color: #2c3e50;
      letter-spacing: 0.05em;
      font-family: 'Courier New', monospace;
    }
  }
}

</style>